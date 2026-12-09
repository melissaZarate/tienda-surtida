
package com.tiendasurtida.service.impl;

import com.tiendasurtida.dto.CajaDTO;
import com.tiendasurtida.dto.CajaResumenDTO;
import com.tiendasurtida.entity.Caja;
import com.tiendasurtida.entity.Venta;
import com.tiendasurtida.entity.Compra;

import com.tiendasurtida.repository.CajaRepository;
import com.tiendasurtida.repository.CompraRepository;
import com.tiendasurtida.repository.VentaRepository;
import com.tiendasurtida.service.CajaService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;

@Service
public class CajaServiceImpl implements CajaService {

    private final CajaRepository cajaRepository;
    private final VentaRepository ventaRepository;
    private final CompraRepository compraRepository;

  //constructor


    public CajaServiceImpl(CajaRepository cajaRepository, VentaRepository ventaRepository, CompraRepository compraRepository) {
        this.cajaRepository = cajaRepository;
        this.ventaRepository = ventaRepository;
        this.compraRepository = compraRepository;
    }

    @Override
    public Caja abrirCaja(CajaDTO cajaDTO) {

        cajaRepository.findByEstadoIgnoreCase("ABIERTA").ifPresent(c -> {throw new RuntimeException("Ya existe una caja abierta");});//validamos
        Caja caja = new Caja();
        caja.setFechaApertura(LocalDateTime.now());
        caja.setMontoInicial(cajaDTO.getMontoInicial());
        caja.setTotalIngresos(BigDecimal.ZERO);
        caja.setTotalEgresos(BigDecimal.ZERO);

        caja.setEstado("ABIERTA");

        return cajaRepository.save(caja);
    }

    @Override
    public Caja cerrarCaja() {

        Caja caja = cajaRepository.findByEstadoIgnoreCase("ABIERTA")
                .orElseThrow(() -> new RuntimeException("No existe una caja abierta"));

        BigDecimal ingresos = caja.getMontoInicial().add(ventaRepository.findByCaja(caja).stream()
                        .map(Venta::getTotalVenta)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));

        BigDecimal egresos = compraRepository.findByCaja(caja).stream()
                .map(Compra::getTotalCompra)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        caja.setFechaCierre(LocalDateTime.now());
        caja.setTotalIngresos(ingresos);
        caja.setTotalEgresos(egresos);
        caja.setEstado("CERRADA");

        return cajaRepository.save(caja);
    }

    @Override
    public Caja obtenerCajaAbierta() {

        Caja caja = cajaRepository.findByEstadoIgnoreCase("ABIERTA").orElse(null);

        if (caja == null) {
            return null;
        }
       //monto inicial se suma al total de ventas
        BigDecimal ingresos = caja.getMontoInicial().add(ventaRepository.findByCaja(caja).stream()
                        .map(Venta::getTotalVenta)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));

        BigDecimal egresos = compraRepository.findByCaja(caja).stream()
                .map(Compra::getTotalCompra)
                .reduce(BigDecimal.ZERO, BigDecimal::add);


      //ahora son independientes
        caja.setTotalIngresos(ingresos);
        caja.setTotalEgresos(egresos);


        return caja;
    }

    @Override
    public List<Caja> listarCajas() {
        return cajaRepository.findAllByOrderByFechaAperturaDesc(); //cajas nuevas aparecenprimero
    }

    @Override
    public CajaResumenDTO obtenerResumenDiario() {

        // Definir el rango del día
        LocalDateTime inicioDia = LocalDate.now().atStartOfDay();
        LocalDateTime finDia = inicioDia.plusDays(1).minusNanos(1);

        //movimientos del dia
        //  Sumar todas las ventas del día
        BigDecimal ventasHoy = ventaRepository.obtenerVentasEntreFechas(inicioDia, finDia);
        // Sumar todas las compras del día
        BigDecimal comprasHoy = compraRepository.obtenerComprasEntreFechas(inicioDia, finDia);

        // Movimientos acumulados hasta la fecha
        BigDecimal ventasAcumuladas = ventaRepository.obtenerTotalVentasAcumuladas();

        BigDecimal comprasAcumuladas = compraRepository.obtenerTotalComprasAcumuladas();

        // Resultado preliminar: no se guarda en la base de datos
        BigDecimal resultadoPreliminar = ventasAcumuladas.subtract(comprasAcumuladas);

        return new CajaResumenDTO(ventasHoy, comprasHoy, ventasAcumuladas,
                comprasAcumuladas,
                resultadoPreliminar
        );


    }
}
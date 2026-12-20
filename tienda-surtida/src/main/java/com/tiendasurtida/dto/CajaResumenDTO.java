
package com.tiendasurtida.dto;

import java.math.BigDecimal;

public class CajaResumenDTO {

  //  private BigDecimal acumuladoAnterior;
    private BigDecimal ventasHoy;
    private BigDecimal comprasHoy;
   // private BigDecimal saldoPreliminar;
    private BigDecimal ventasAcumuladas;
    private BigDecimal comprasAcumuladas;
    private BigDecimal resultadoPreliminar;


    public CajaResumenDTO() {
    }
 //nuevo constructor  ahora  caja representara informacion obtenida


    public CajaResumenDTO(BigDecimal ventasHoy, BigDecimal comprasHoy, BigDecimal ventasAcumuladas, BigDecimal comprasAcumuladas, BigDecimal resultadoPreliminar) {
        this.ventasHoy = ventasHoy;
        this.comprasHoy = comprasHoy;
        this.ventasAcumuladas = ventasAcumuladas;
        this.comprasAcumuladas = comprasAcumuladas;
        this.resultadoPreliminar = resultadoPreliminar;
    }
    //getter y setters

    public BigDecimal getVentasHoy() {
        return ventasHoy;
    }

    public void setVentasHoy(BigDecimal ventasHoy) {
        this.ventasHoy = ventasHoy;
    }

    public BigDecimal getComprasHoy() {
        return comprasHoy;
    }

    public void setComprasHoy(BigDecimal comprasHoy) {
        this.comprasHoy = comprasHoy;
    }

    public BigDecimal getVentasAcumuladas() {
        return ventasAcumuladas;
    }

    public void setVentasAcumuladas(BigDecimal ventasAcumuladas) {
        this.ventasAcumuladas = ventasAcumuladas;
    }

    public BigDecimal getComprasAcumuladas() {
        return comprasAcumuladas;
    }

    public void setComprasAcumuladas(BigDecimal comprasAcumuladas) {
        this.comprasAcumuladas = comprasAcumuladas;
    }

    public BigDecimal getResultadoPreliminar() {
        return resultadoPreliminar;
    }

    public void setResultadoPreliminar(BigDecimal resultadoPreliminar) {
        this.resultadoPreliminar = resultadoPreliminar;
    }
}

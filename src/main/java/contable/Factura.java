package contable;

import java.math.BigDecimal;

public class Factura {
    public final BigDecimal subtotal;

    public final BigDecimal descuento;

    public final BigDecimal baseImponible;

    public final BigDecimal iva;

    public final BigDecimal total;

    public Factura(BigDecimal paramBigDecimal1, BigDecimal paramBigDecimal2, BigDecimal paramBigDecimal3, BigDecimal paramBigDecimal4) {
        this.subtotal = paramBigDecimal1;
        this.descuento = paramBigDecimal2;
        this.baseImponible = paramBigDecimal3;
        this.iva = paramBigDecimal4;
        this.total = paramBigDecimal3.add(paramBigDecimal4);
    }
}

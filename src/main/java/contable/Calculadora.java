package contable;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Calculadora {
    public Factura calcular(BigDecimal paramBigDecimal, int paramInt) {
        if (paramBigDecimal.signum() <= 0 || paramInt <= 0)
            throw new IllegalArgumentException("Ingrese valores positivos.");
        BigDecimal bigDecimal1 = paramBigDecimal.multiply(BigDecimal.valueOf(paramInt)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal bigDecimal2 = (bigDecimal1.compareTo(new BigDecimal("500")) >= 0) ? new BigDecimal("0.10") : ((bigDecimal1.compareTo(new BigDecimal("100")) >= 0) ? new BigDecimal("0.05") : BigDecimal.ZERO);
        BigDecimal bigDecimal3 = bigDecimal1.multiply(bigDecimal2).setScale(2, RoundingMode.HALF_UP);
        BigDecimal bigDecimal4 = bigDecimal1.subtract(bigDecimal3);
        BigDecimal bigDecimal5 = bigDecimal4.multiply(new BigDecimal("0.15")).setScale(2, RoundingMode.HALF_UP);
        return new Factura(bigDecimal1, bigDecimal3, bigDecimal4, bigDecimal5);
    }
}

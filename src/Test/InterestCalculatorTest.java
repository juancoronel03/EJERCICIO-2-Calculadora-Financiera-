package Test;
import Model.*;
import static org.junit.Assert.*;

import java.beans.Transient;

import org.junit.Test;

public class InterestCalculatorTest {
    InteresCalculator calc = new InterestCalculator();

    @Test
    public void testCompoundSimple() {
        assertEquals(1100, calc.calculateCompound(1000, 0.1, 1), 0.001);
    }

    @Test
    public void testCompoundValoresGrandes() {
        double result = calc.calculateCompound(1_000_000, 0.2, 10);
        assertTrue(result > 0);
    }

     @Test(expected = IllegalArgumentException.class)
    public void testCompoundPrincipalNegativo() {
        calc.calculateCompound(-1, 0.1, 1);
    }

     @Test(expected = IllegalArgumentException.class)
    public void testCompoundRateNegativo() {
        calc.calculateCompound(1000, -0.1, 1);
    }

     @Test(expected = IllegalArgumentException.class)
    public void testCompoundYearsNegativo() {
        calc.calculateCompound(1000, 0.1, -1);
    }

    @Test
    public void testMonthlyPaymentAproximado() {
        double cuota = calc.monthlyPayment(10000, 0.12, 12);
        assertEquals(888.0, cuota, 15); 
    }

    @Test (expected = IllegalArgumentException.class)
    public void testMonthlyPaymentInvalido() {
        calc.monthlyPayment(0, 0.1, 12);
    }
    @Test
    public void testMasMesesCuotaMenor() {
        double cuota12 = calc.monthlyPayment(10000, 0.12, 12);
        double cuota36 = calc.monthlyPayment(10000, 0.12, 36);

        assertTrue(cuota36 < cuota12);
    }





    
}

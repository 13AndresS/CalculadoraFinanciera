import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class InterestCalculatorTest {

    // ============================
    // PRUEBAS DE calculateCompound()
    // ============================

    @Test
    void calcularInteresCompuestoSimple() {
        InterestCalculator calc = new InterestCalculator();
        double resultado = calc.calculateCompound(1000, 0.1, 1);
        assertEquals(1100.0, resultado, 0.0001);
    }

    @Test
    void calcularInteresCompuestoValoresGrandes() {
        InterestCalculator calc = new InterestCalculator();
        double resultado = calc.calculateCompound(50000, 0.07, 10);
        assertEquals(98357.86, resultado, 1.0);
    }

    @Test
    void noDebePermitirPrincipalNegativo() {
        InterestCalculator calc = new InterestCalculator();
        try {
            calc.calculateCompound(-1000, 0.1, 5);
            fail("Debe lanzar excepción");
        } catch (IllegalArgumentException e) {}
    }

    @Test
    void noDebePermitirRateNegativo() {
        InterestCalculator calc = new InterestCalculator();
        try {
            calc.calculateCompound(1000, -0.1, 5);
            fail("Debe lanzar excepción");
        } catch (IllegalArgumentException e) {}
    }

    @Test
    void noDebePermitirYearsNegativo() {
        InterestCalculator calc = new InterestCalculator();
        try {
            calc.calculateCompound(1000, 0.1, -2);
            fail("Debe lanzar excepción");
        } catch (IllegalArgumentException e) {}
    }

    // ============================
    // PRUEBAS DE monthlyPayment()
    // ============================
    
    @Test
    void calcularPagoMensualCorrecto() {
        InterestCalculator calc = new InterestCalculator();
        double resultado = calc.monthlyPayment(10000, 0.12, 12);
        assertEquals(888.49, resultado, 0.5);
    }

    @Test
    void cuotasMenoresEnPlazosMasLargos() {
        InterestCalculator calc = new InterestCalculator();
        double pago12Meses = calc.monthlyPayment(10000, 0.12, 12);
        double pago24Meses = calc.monthlyPayment(10000, 0.12, 24);
        assertTrue(pago24Meses < pago12Meses);
    }

    @Test
    void excepcionCuandoValoresInvalidos() {
        InterestCalculator calc = new InterestCalculator();
        try {
            calc.monthlyPayment(0, 0.1, 12);
            fail("Debe lanzar excepción");
        } catch (IllegalArgumentException e) {}
    }

    @Test
    void excepcionCuandoMesesNegativos() {
        InterestCalculator calc = new InterestCalculator();
        try {
            calc.monthlyPayment(10000, 0.1, -5);
            fail("Debe lanzar excepción");
        } catch (IllegalArgumentException e) {}
    }
}

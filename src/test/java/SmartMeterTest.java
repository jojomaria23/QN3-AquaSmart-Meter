import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SmartMeterTest {

    @Test
    void loadingTokenReopensClosedValve() {
        SmartMeter meter = new SmartMeter("MTR-001", 100); // UGX 100 credit
        // 3 litres costs 150, more than the 100 credit -> closes the valve
        meter.recordConsumption(3);
        assertFalse(meter.isValveOpen(), "Valve should be closed after credit is exhausted");

        meter.loadToken(500);
        assertTrue(meter.isValveOpen(), "Valve should re-open once a fresh token is loaded");
    }

    @Test
    void consumptionBeyondAvailableCreditClosesValve() {
        SmartMeter meter = new SmartMeter("MTR-002", 80); // enough for 1.6 litres
        boolean dispensed = meter.recordConsumption(5); // costs 250, exceeds 80 credit

        assertFalse(dispensed, "Request should be blocked when credit is insufficient");
        assertFalse(meter.isValveOpen(), "Valve should close when credit is exhausted");
        assertEquals(0, meter.getCreditBalance(), "Balance should be clamped to 0");
    }
}

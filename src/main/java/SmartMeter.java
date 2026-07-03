/**
 * SmartMeter — models a single AquaSmart prepaid water meter.
 * UGX 50 is charged per litre consumed.
 */
public class SmartMeter {

    private static final double COST_PER_LITRE = 50.0;

    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        this.valveOpen = true;
    }

    /**
     * Adds credit from a purchased token. Re-opens the valve if it had
     * been closed. Returns the new balance.
     */
    public double loadToken(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Token amount must be positive");
        }
        creditBalance += amount;
        if (!valveOpen) {
            valveOpen = true;
        }
        return creditBalance;
    }

    /**
     * Records water consumption. Deducts cost from the credit balance.
     * If the credit reaches or falls below zero, the balance is clamped
     * to 0 and the valve is closed. Returns true if water was dispensed,
     * false if the request was blocked due to insufficient credit.
     */
    public boolean recordConsumption(double litres) {
        if (litres <= 0) {
            return false;
        }
        if (!valveOpen) {
            return false; // valve already closed, nothing can be dispensed
        }

        double cost = litres * COST_PER_LITRE;
        double remaining = creditBalance - cost;

        if (remaining <= 0) {
            creditBalance = 0;
            valveOpen = false;
            return false;
        }

        creditBalance = remaining;
        return true;
    }

    public String getMeterId() {
        return meterId;
    }

    public double getCreditBalance() {
        return creditBalance;
    }

    public boolean isValveOpen() {
        return valveOpen;
    }
}

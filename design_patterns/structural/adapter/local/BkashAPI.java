package design_patterns.structural.adapter.local;

//(3rd party library - WE CANNOT CHANGE IT)
public class BkashAPI {

    // Fake database simulation
    private Map<String, Double> accounts = new HashMap<>();

    public BkashAPI() {
        accounts.put("0170000000", 5000.0); // Example user with balance
    }

    public boolean authenticate(String phone, String pin) {
        // Assume fixed PIN: "12345"
        return pin.equals("12345") && accounts.containsKey(phone);
    }

    public boolean hasSufficientBalance(String phone, double amount) {
        return accounts.get(phone) >= amount;
    }

    public BkashResponse pay(String phone, double amount) {
        if (!accounts.containsKey(phone)) {
            return new BkashResponse(false, null, "Account does not exist");
        }
        if (accounts.get(phone) < amount) {
            return new BkashResponse(false, null, "Insufficient balance");
        }

        // Deduct amount
        accounts.put(phone, accounts.get(phone) - amount);

        // Generate transaction ID
        return new BkashResponse(true, "BK" + System.currentTimeMillis(), null);
    }
}

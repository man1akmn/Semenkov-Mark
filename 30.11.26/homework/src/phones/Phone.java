package phones;

public abstract class Phone {
    private final String model;
    private int battery;

    protected Phone(String model, int battery) {
        this.model = model;
        this.battery = Math.max(0, Math.min(battery, 100));
    }

    public int getBattery() {
        return battery;
    }

    public void charge(int amount) {
        if (amount > 0) {
            battery += Math.min(amount, 100 - battery);
        }
    }

    protected boolean spendEnergy(int amount) {
        if (amount <= 0 || amount > battery) {
            return false;
        }

        battery -= amount;
        return true;
    }

    public void printInfo() {
        System.out.printf("%s — %s. Заряд: %d%%%n", model, describeFeatures(), battery);
    }

    public abstract String describeFeatures();
}

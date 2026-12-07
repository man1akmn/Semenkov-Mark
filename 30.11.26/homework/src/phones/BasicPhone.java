package phones;

public class BasicPhone extends Phone implements CallCapable, PhotoCapable {
    private static final int CALL_COST = 8;
    private static final int PHOTO_COST = 5;

    public BasicPhone(String model, int battery) {
        super(model, battery);
    }

    @Override
    public String describeFeatures() {
        return "обычная модель, звонок расходует " + CALL_COST
                + "%, снимок — " + PHOTO_COST + "%";
    }

    @Override
    public boolean call() {
        return spendEnergy(CALL_COST);
    }

    @Override
    public boolean takePhoto() {
        return spendEnergy(PHOTO_COST);
    }
}

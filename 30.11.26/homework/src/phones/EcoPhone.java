package phones;

public class EcoPhone extends Phone implements CallCapable, PhotoCapable {
    private static final int CALL_COST = 4;
    private static final int PHOTO_COST = 3;

    public EcoPhone(String model, int battery) {
        super(model, battery);
    }

    @Override
    public String describeFeatures() {
        return "экономичная модель, звонок расходует " + CALL_COST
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

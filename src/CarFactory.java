public class CarFactory {

    public Car createCar(EngineType type) {
        return new Car(createEngine(type));
    }

    public void replaceEngine(Car car, EngineType type) {
        car.setEngine(createEngine(type));
    }

    private Engine createEngine(EngineType type) {
        switch (type) {
            case GASOLINE:
                return new Gasoline();
            case ELECTRIC:
                return new Electric();
            case HYBRID:
                return new MixedHybrid();
            default:
                return null;
        }
    }
}

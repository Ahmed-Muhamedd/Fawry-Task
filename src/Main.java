
void main() {
    CarFactory factory = new CarFactory();
    Car car = factory.createCar(EngineType.HYBRID);
    car.start();
    car.accelerate();
    car.accelerate();
    car.accelerate();
    car.accelerate();
    car.brake();
    car.brake();
    car.brake();
    car.brake();
    car.stop();

    factory.replaceEngine(car, EngineType.GASOLINE);
    car.start();
    car.accelerate();
    car.accelerate();
    car.stop();

    Car gasCar = factory.createCar(EngineType.GASOLINE);
    gasCar.start();
    gasCar.accelerate(); // 20
}

public class Car {
    private final int MaxSpeed = 200;
    private final int MinKm = 20;
    private Engine Engine;
    private int Speed;

    public Car(Engine Engine) {
        this.Engine = Engine;
    }

    public void start() {
        if (this.Speed > 0) return;
        this.Speed = 0;
        Engine.AdviseSpeed(this.Speed);
        System.out.println("Car Started");
    }

    public void stop() {
        if (this.Speed != 0) {
            System.out.println("Engine Speed should be 0 before stopping");
            return;
        } else
            System.out.println("Car stopped");

    }

    public void accelerate() {
        if ((Speed + MinKm) <= 200) {
            Speed += 20;
            Engine.AdviseSpeed(Speed);
            System.out.println("Car speed " + Speed);
        }
    }

    public void brake() {
        if ((Speed - MinKm) >= 0) {
            Speed -= 20;
            Engine.AdviseSpeed(Speed);
            System.out.println("Break");
        }

    }

    public void setEngine(Engine Engine) {
        this.Engine = Engine;
        this.Engine.AdviseSpeed(Speed);
        System.out.println("Engine Changed");

    }


}

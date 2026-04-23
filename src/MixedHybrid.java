public class MixedHybrid implements Engine {
    private final Gasoline gasEngine = new Gasoline();
    private final Electric electricEngine = new Electric();
    private int currentSpeed;

    @Override
    public void Increase() {
        if (currentSpeed < 50) {
            electricEngine.Increase();
            System.out.println("Car on electric");

        } else {
            gasEngine.Increase();
            System.out.println("Car on gas");

        }

    }

    @Override
    public void Decrease() {
        if (currentSpeed < 50)
            electricEngine.Decrease();
        else
            gasEngine.Decrease();

    }

    @Override
    public int GetSpeed() {
        if (currentSpeed < 50)
            return electricEngine.GetSpeed();
        else
            return gasEngine.GetSpeed();
    }

    @Override
    public void AdviseSpeed(int Speed) {
        this.currentSpeed = Speed;

        if (Speed < 50) {
            gasEngine.AdviseSpeed(0);
            electricEngine.AdviseSpeed(Speed);
        } else {
            electricEngine.AdviseSpeed(0);
            gasEngine.AdviseSpeed(Speed);
        }
    }
}

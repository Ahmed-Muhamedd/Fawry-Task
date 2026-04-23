public class BaseEngine implements Engine {
    protected int Speed;

    @Override
    public int GetSpeed() {
        return Speed;
    }

    @Override
    public void Increase() {
        Speed++;
    }

    @Override
    public void Decrease() {
        if (Speed > 0) {
            Speed--;
        }
    }

    @Override
    public void AdviseSpeed(int Speed) {
        this.Speed = Speed;
    }
}

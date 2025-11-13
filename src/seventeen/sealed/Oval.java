package seventeen.sealed;

public sealed class Oval implements Shape permits Circle{
    @Override
    public void draw() {

    }

    @Override
    public double getAreas() {

        return 0;
    }
}

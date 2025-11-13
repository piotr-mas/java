package seventeen.sealed;

public sealed class MultiCorners implements Shape permits Triangle, Rectangle, Multiangle {
    @Override
    public void draw() {

    }

    @Override
    public double getAreas() {

        return 0;
    }

}

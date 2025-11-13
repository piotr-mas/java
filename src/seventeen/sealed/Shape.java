package seventeen.sealed;

public sealed interface Shape permits Oval, MultiCorners {
    void draw();
    double getAreas();
}

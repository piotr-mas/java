package seventeen.sealed;

public class DrawShape {
    private final Shape drawShape;

    public DrawShape(Shape shape) {
        this.drawShape = shape;
    }

    public void draw() {
        drawShape.draw();
    }
}

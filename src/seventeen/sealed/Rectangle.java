package seventeen.sealed;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public final class Rectangle extends MultiCorners{

    private double width;
    private double height;

    @Override
    public double getAreas() {
        return width * height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing rectangle");
    }
}

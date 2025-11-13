package seventeen.sealed;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public final class Circle extends Oval {
    private double radius;

    @Override
    public double getAreas() {
        return Math.PI * radius *radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

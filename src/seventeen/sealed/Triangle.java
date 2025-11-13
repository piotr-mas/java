package seventeen.sealed;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public final class Triangle extends MultiCorners {
    private double angle1;
    private double angle2;
    @Override
    public void draw() {
        double MAX_ANGLE = 180;
        double angle3 = MAX_ANGLE - angle1 - angle2;
        System.out.print("Triangle.draw angle with angle1=\n");
    }
}

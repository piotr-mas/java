package solid;

/**
 * Single Responsibility Principle
 * Instead of service for all shapes to calculate the area, one class for one responsibility
 */
public class CalculateSquareArea {
    public double calculateArea(double width){
        return width*2;
    }
}

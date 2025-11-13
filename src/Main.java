import other.TestSizeOfPrimitives;
import seventeen.records.Address;
import seventeen.records.DateOfBirth;
import seventeen.records.Name;
import seventeen.records.Person;
import seventeen.sealed.Circle;
import seventeen.sealed.DrawShape;
import seventeen.sealed.Rectangle;
import seventeen.sealed.Shape;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");

        /*Shape circle = new Circle(11.2);
        System.out.println("Area of Circle is: " + circle.getAreas());

        Shape rectangle = new Rectangle(12, 15);
        System.out.println("Area of Rectangle is: " + rectangle.getAreas());

        DrawShape drawCircle = new DrawShape(circle);
        drawCircle.draw();
        DrawShape drawRectangle = new DrawShape(rectangle);
        drawRectangle.draw();

        Person person = new Person(new Name("Piotr", "Masior"), new DateOfBirth(29, 3, 1976), new Address("18", "Bracka", "Chrzanów"));
        System.out.println(person);*/
        TestSizeOfPrimitives testSizeOfPrimitives = new TestSizeOfPrimitives();
        /* testSizeOfPrimitives.test();*/
        var intList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 3,5,7,3,7);
        var output = testSizeOfPrimitives.countOccurrence(intList);
        output.forEach((k,v) -> {
            System.out.println("Key: "+k+ " and his occurrence: "+v);
        });
        var stringList = Arrays.asList("One", "Two", "Three", "One", "Two", "One");
        output = testSizeOfPrimitives.countOccurrence(stringList);
        output.forEach((k,v) -> {
            System.out.println("Key: "+k+ " and his occurrence: "+v);
        });

        output.remove("Two");
        output.forEach((k,v) -> {
            System.out.println("Key: "+k+ " and his occurrence: "+v);
        });
    }
}
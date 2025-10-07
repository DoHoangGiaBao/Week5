package Exercise710;

import java.util.ArrayList;

public class MainProgram {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Rectangle(10, 5, new Point(0, 0)));
        shapes.add(new Square(4, new Point(1, 2)));
        shapes.add(new Circle(2.3, new Point(2.5, 0.4)));

        System.out.println("Number of created shapes: " + Shape.getCount());

        for (Shape shape : shapes) {
            System.out.println(shape.getShapeDetail());
        }

        for (Shape shape : shapes) {
            System.out.println(shape.getCenterPoint());
        }
    }
}
package Exercise710;

public class Circle extends Shape{
    private double radius;

    public Circle(double radius, Point centerPoint) {
        super(centerPoint);
        this.radius = radius;
    }

    @Override
    public String getShapeDetail() {
        return String.format("Shape[Circle[radius=%.2f,centrePoint=%s]]",
                this.radius, centerPoint);
    }
}

package Exercise710;

public class Rectangle extends Shape{
    private double width;
    private double height;

    public Rectangle(double width, double height, Point centerPoint) {
        super(centerPoint);
        this.width = width;
        this.height = height;
    }

    @Override
    public String getShapeDetail() {
        return String.format("Shape[Rectangle[width=%.2f,height=%.2f,centrePoint=%s]]",
                this.width, this.height, centerPoint);
    }
}

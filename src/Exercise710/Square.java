package Exercise710;

public class Square extends Shape{
    private double side;

    public Square(double side, Point centerPoint) {
        super(centerPoint);
        this.side = side;
    }

    @Override
    public String getShapeDetail() {
        return String.format("Shape[Square[side=%.2f,centrePoint=%s]]",
                this.side, centerPoint);
    }
}

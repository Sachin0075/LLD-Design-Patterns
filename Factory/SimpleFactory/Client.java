
public class Client {
    public static void main(String[] args) {

        Shape Circle=ShapeFactory.createShape(ShapeType.CIRCLE);
        Shape Rectangle=ShapeFactory.createShape(ShapeType.RECTANGLE);

        Circle.draw();
        Rectangle.draw();
    }
    
}

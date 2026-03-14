
public class Client {
    public static void main(String[] args) {

        Shape obj1=ShapeFactory.createShape(ShapeType.CIRCLE);
        Shape obj2=ShapeFactory.createShape(ShapeType.RECTANGLE);

        obj1.draw();
        obj2.draw();
    }
    
}

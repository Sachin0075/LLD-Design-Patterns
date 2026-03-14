
public class Client {
public static void main(String[] args) {
    Coffee coffee;
    coffee = new Espresso();
    System.out.println("First is empty "+ coffee.getDescription());
    System.out.println("First cost is "+coffee.getCost());
    coffee=new MilkDecorator(coffee);
    System.out.println("after first decorator "+ coffee.getDescription());
    System.out.println("and first decorator cost is " + coffee.getCost());
    coffee=new SugarDecorator(coffee);
    System.out.println("after second decorator "+ coffee.getDescription());
    System.out.println("and second decorator cost is " + coffee.getCost());
}    
}

class SugarDecorator extends CoffeeDecorator{
    
    SugarDecorator(Coffee coffee)
    {
        super(coffee);

    }
    @Override
    public String getDescription()
    {
        return coffee.getDescription()+" SUGAR ";
    }
    @Override
    public double getCost()
    {
        return coffee.getCost() + 2.0;
    }
    
}

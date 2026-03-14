class MilkDecorator extends CoffeeDecorator {
    
    MilkDecorator(Coffee coffee)
    {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription()+" MILK ";
    }
    @Override
    public double getCost()
    {
        return coffee.getCost() + 5.0;
    }

}

public class TravelContext {
    ITravelStrategy TravelStrategy;
    public TravelContext(ITravelStrategy TravelStrategy)
    {
        this.TravelStrategy=TravelStrategy;
    }
    public void go()
    {
        TravelStrategy.travel();
    }
}
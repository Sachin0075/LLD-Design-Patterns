
import java.util.ArrayList;
import java.util.List;

public class NewsChannel implements IObservable{
    List<IObserver> Users=new ArrayList<>();
    @Override
    public void addObserver(IObserver observer) {
        Users.add(observer);
    }
    @Override
    public void removeObserver(IObserver observer) {
        Users.remove(observer);
    }

    @Override
    public void notify(String message)
    {
        for(IObserver user:Users)
        {
            user.update(message);
        }
    }
     
}

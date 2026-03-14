
public class Client {
    public static void main(String[] args) {
        NewsChannel SunTV = new NewsChannel();
        User user1=new User("Sachin");
        User user2=new User("Abhilash");
    
        SunTV.addObserver(user1);
        SunTV.addObserver(user2);
        SunTV.notify("Breaking News: Sachin got married!");
    
    }
}

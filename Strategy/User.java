public class User
{
    public static void main(String[] args) {
        TravelContext User1Travel1=new TravelContext(new RunStrategy());
        User1Travel1.go();
        TravelContext User2Travel2=new TravelContext(new WalkStrategy())z;
        User2Travel2.go();
    }
}
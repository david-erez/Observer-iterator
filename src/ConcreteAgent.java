import java.util.ArrayList;
import java.util.List;

public class ConcreteAgent  implements  Agent{
    private List<Auctioneer> autioners;
    private int bid;

    public ConcreteAgent() {
        this.autioners =new ArrayList<>();
    }

    @Override
    public void subscribe(Auctioneer a) {
        autioners.add(a);
    }

    @Override
    public void unsubscibe(Auctioneer a) {
        autioners.remove(a);
    }

    @Override
    public void notifyObservers() {
        for (Auctioneer a : autioners){
            a.update(this);
        }
    }
    public  void bidUp(int bid){
        this.bid =bid ;
        notifyObservers();
    }
    public int getBid(){
        return bid;
    }
}

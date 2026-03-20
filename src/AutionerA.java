import java.sql.SQLOutput;

public class AutionerA implements  Auctioneer{
    @Override
    public void update(Agent agent) {
        final int MAX_LIMIT =100;
    if(agent instanceof ConcreteAgent){
        ConcreteAgent a = ( ConcreteAgent) agent;
        if (a.getBid() <= MAX_LIMIT){
            System.out.println("el a acepata la puja"+a.getBid());
        }else{
            System.out.println("el a rechaza la puja");
        }
    }
    }
}

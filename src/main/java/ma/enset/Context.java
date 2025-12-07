package ma.enset;

public class Context {

private Strategy strategy= new DefaultStrategyImpl();

    public void effectuerOperation(){
        System.out.println("********************");
        strategy.operation();
        System.out.println("********************");
    }
    public void setStrategy(Strategy strategy){
        this.strategy = strategy;
    }
/*   public void effectuerOperation(int type){
        if(type == 1){
            System.out.println("********************");
            System.out.println("---------strategy 1-----------");
            System.out.println("====================");
        }
        else if(type == 2){   System.out.println("********************");
            System.out.println("---------strategy 2-----------");
            System.out.println("====================");}
        else {   System.out.println("********************");
            System.out.println("---------strategy 3-----------");
            System.out.println("====================");}
*/


    }


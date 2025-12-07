package ma.enset;

public class StrategyImpl1 implements Strategy{
    @Override
    public void operation() {
        System.out.println("--------------------");
        System.out.println("---------strategy 1-----------");
        System.out.println("--------------------");
    }
}

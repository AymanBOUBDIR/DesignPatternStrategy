package ma.enset;

public class DefaultStrategyImpl implements Strategy{
    @Override
    public void operation() {
        System.out.println("---------Default strategy-----------");
    }
}

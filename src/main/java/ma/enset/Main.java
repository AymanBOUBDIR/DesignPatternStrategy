package ma.enset;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
     Context context = new Context();
/*     context.effectuerOperation(1);
        context.effectuerOperation(2);
        context.effectuerOperation(7);*/
/*        context.effectuerOperation();
        context.setStrategy(new StrategyImpl1());
        context.effectuerOperation();
        context.setStrategy(new StrategyImpl2());
        context.effectuerOperation();
        context.setStrategy(new StrategyImpl3());
        context.effectuerOperation();*/
        Scanner scanner = new Scanner(System.in);
        Map<String, Strategy> strategyMap = new HashMap<>();
        Strategy strategy;
        while (true) {
            System.out.println("Quelle stratégie ?");
            String str = scanner.nextLine();
            strategy = strategyMap.get(str);
            if (strategy == null) {
                System.out.println("Création d'un nouvel objet de StrategyImpl" + str);
                strategy = (Strategy) Class.forName("ma.enset.StrategyImpl" + str).getConstructor().newInstance();
                strategyMap.put(str, strategy);
            }
            context.setStrategy(strategy);
            context.effectuerOperation();
        }

    }
}
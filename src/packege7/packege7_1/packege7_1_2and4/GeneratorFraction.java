package packege7.packege7_1.packege7_1_2and4;

import java.util.HashMap;
import java.util.Map;

public class GeneratorFraction {
    private static GeneratorFraction instace;
    private Map<String,Fraction> array = new HashMap<>();


    private GeneratorFraction(){    }

    public static GeneratorFraction createGeneratorFraction(){
        if (instace == null){
            instace = new GeneratorFraction();
        }
        return instace;
    }

    public Fraction generateFraction(int x, int y){
        String key = Integer.toString(x) + " " + y;

        if (array.containsKey(key)){
            return array.get(key);
        }

        Fraction f = new Fraction(x,y);

        array.put(key,f);

        return f;
    }
}

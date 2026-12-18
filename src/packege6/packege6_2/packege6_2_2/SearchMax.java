package packege6.packege6_2.packege6_2_2;

import packege6.packege6_1.packege6_1_1.Korobka;

import java.util.List;

public class SearchMax {
    public static double searchMax(Korobka<? extends Number>[] array) {
        double max = array[0].getField().doubleValue();
        for (Korobka<? extends Number> t:array){
            if (t.getField().doubleValue() > max){
                max = t.getField().doubleValue();
            }
        }
        return max;
    }

    public static double searchMax(List<Korobka<? extends Number>> array) {
        if (array.isEmpty()){
            throw new IllegalArgumentException("pysto");
        }
        double max = array.get(0).getField().doubleValue();
        for (Korobka<? extends Number> t:array){
            if (t.getField().doubleValue() > max){
                max = t.getField().doubleValue();
            }
        }
        return max;
    }

}

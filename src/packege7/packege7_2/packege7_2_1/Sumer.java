package packege7.packege7_2.packege7_2_1;

import packege2.packege2_3.packege2_3_1.Sum;

import javax.print.attribute.standard.NumberUp;

public class Sumer implements Sum {

    @Override
    public double sum(Object... array) {
        double rez = 0;

        for (Object o:array){
            if (o instanceof Number){
                rez += ((Number) o).doubleValue();
            }
            else if (o instanceof String){
                rez += ((String) o).length();
            }
        }
        return rez;
    }
}

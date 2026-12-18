package packege6.packege6_2.packege6_2_4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PutList {
    public static void putList(ArrayList<? super Number> array){
        Random r = new Random();
        for (int i = 0; i < array.size(); i++){
            array.set(i, r.nextInt(100));
        }
    }
}

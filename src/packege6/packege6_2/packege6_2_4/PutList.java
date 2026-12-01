package packege6.packege6_2.packege6_2_4;

import java.util.ArrayList;
import java.util.List;

public class PutList {
    public static void putList(ArrayList<? super Number> array){
        for (int i = 0; i < array.size(); i++){
            array.set(i, 0);
        }
    }
}

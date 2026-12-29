package packege7.packege7_3.packege7_3_2;

import java.util.ArrayList;
import java.util.List;

public class Combination {
    private List<Hit> array = new ArrayList<>();

    public void addHit(Hit hit){
        if (hit == null){
            throw new NullPointerException();
        }
        array.add(hit);
    }

    public void removeHit(Hit hit){
        array.remove(hit);
    }

    public void hits(Karatist k){
        for (Hit h:array){
            h.hits(k);
        }
    }
}

package packege7.packege7_3.packege7_3_3;

import packege7.packege7_3.packege7_3_2.Hit;
import packege7.packege7_3.packege7_3_2.Karatist;

import java.util.ArrayList;
import java.util.List;

public class Combination {
    private List<Combo> array = new ArrayList<>();

    public void addHit(Combo hit){
        if (hit == null){
            throw new NullPointerException();
        }
        array.add(hit);
    }

    public void removeHit(Combo hit){
        array.remove(hit);
    }

    public void hits() {
        for (Combo h : array) {
            h.ydar();
        }
    }
}


//Karatist k1= new Karatist("1");
//Karatist k2 = new Karatist("2");
//
//Combo c1 = new Combo(k1, Karatist::hitRyka);
//Combo c2 = new Combo(k2, Karatist::hitFoot);
//Combo c3 = new Combo(k1, Karatist::hitRyka);
//
//
//Combination cm = new Combination();
//
//        cm.addHit(c1);
//        cm.addHit(c2);
//        cm.addHit(c3);
//
//        cm.hits();
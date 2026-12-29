package packege7.packege7_3.packege7_3_3;

import packege7.packege7_3.packege7_3_2.Hit;
import packege7.packege7_3.packege7_3_2.Karatist;

public class Combo {
    private Karatist k;
    private Hit h;

    public Combo(Karatist k, Hit h){
        this.h = h;
        this.k = k;
    }

    public void ydar(){
        h.hits(k);
    }
}

package packege6.packege6_2.packege6_2_3;

import packege5.packege5_2.packege5_2_2.Point3D;
import packege6.packege6_1.packege6_1_1.Korobka;

public class PutPoint {
    public static <T> void putPoint(Korobka<? super Point3D> korobka){
        korobka.setField(new Point3D(1,2,3));
    }
}

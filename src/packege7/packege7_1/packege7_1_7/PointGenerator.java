package packege7.packege7_1.packege7_1_7;

import packege5.packege5_2.packege5_2_2.Point;
import packege5.packege5_2.packege5_2_2.Point3D;

public abstract class PointGenerator {
    public static Point generatePoint(int x, int y){
        return new Point(x,y);
    }

    public static Point3D generatePoint(int x, int y, int z){
        return new Point3D(x,y,z);
    }
}

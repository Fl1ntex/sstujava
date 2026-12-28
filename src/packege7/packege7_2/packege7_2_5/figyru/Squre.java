package packege7.packege7_2.packege7_2_5.figyru;

import packege5.packege5_2.packege5_2_2.Point;
import packege5.packege5_2.packege5_2_2.Point3D;
import packege7.packege7_2.packege7_2_5.Pozition;

public class Squre implements Figure {
    private int storona;

    private Point p;

    public Squre(int storona, Point p){
        if (storona <= 0){
            throw new IllegalArgumentException("not < 0");
        }
        this.storona = storona;
        if (p instanceof Point3D point3D) {
            this.p = point3D.clone();
        } else {
            this.p = new Point(p);
        }
    }

    public int getStorona() {
        return storona;
    }

    public void setStorona(int storona) {
        this.storona = storona;
    }

    public Point getP() {
        if (p instanceof Point3D point3D) {
            return point3D.clone();
        } else {
            return new Point(p);
        }
    }

    public void setP(Point p) {
        if (p instanceof Point3D point3D) {
            this.p = point3D.clone();
        } else {
            this.p = new Point(p);
        }
    }

    @Override
    public double area(){
        return storona * storona;
    }

    @Override
    public void sdbig(Object s, int n) {
        if (s instanceof String){
            String newS = (String) s;
            switch (newS){
                case "x":
                    p.sdvigX(n);
                    break;
                case "y":
                    p.sdvigY(n);
                    break;
                case "z":
                    if (p instanceof Point3D) {
                        ((Point3D) p).sdvigZ(n);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    break;
            }
        }
        else if (s instanceof Pozition){
            Pozition newS = (Pozition) s;
            switch (newS){
                case X:
                    p.sdvigX(n);
                    break;
                case Y:
                    p.sdvigY(n);
                    break;
                case Z:
                    if (p instanceof Point3D) {
                        ((Point3D) p).sdvigZ(n);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    break;
            }
        }
    }
}

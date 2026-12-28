package packege7.packege7_2.packege7_2_5.figyru;

import packege5.packege5_2.packege5_2_2.Point;
import packege5.packege5_2.packege5_2_2.Point3D;
import packege7.packege7_2.packege7_2_5.Pozition;

public class Try implements Figure {
    private int h;
    private int osn;

    private Point p;

    public Try(int h, int osn, Point p) {
        if (h <= 0 || osn <= 0){
            throw new IllegalArgumentException("not < 0");
        }
        this.h = h;
        this.osn = osn;
        if (p instanceof Point3D point3D) {
            this.p = point3D.clone();
        } else {
            this.p = new Point(p);
        }
    }

    public int getH() {
        return h;
    }

    public void setH(int h) {
        this.h = h;
    }

    public int getOsn() {
        return osn;
    }

    public void setOsn(int osn) {
        this.osn = osn;
    }

    public Point getP() {
        if (p instanceof Point3D point3D) {
            return point3D.clone();
        }
        return new Point(p);
    }

    public void setP(Point p) {
        if (p instanceof Point3D point3D) {
            this.p = point3D.clone();
        } else {
            this.p = new Point(p);
        }
    }

    @Override
    public double area() {
        return h * osn / 2.0;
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

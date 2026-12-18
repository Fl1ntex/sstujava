package packege2.packege2_1.packege2_1_5;

public final class Point3D extends Point {
    private int z;

    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public Point3D(Point3D point3D){
        super(point3D.getX(), point3D.getY());
        z = point3D.z;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    @Override
    public String toString() {
        return "Point3D{"
                + super.getX() + ", "+ super.getY() + ", " + z +
                '}';
    }

    @Override
    public double getDistance(Point p) {
        return Math.sqrt(Math.pow(super.getX() - p.getX(), 2) + Math.pow(super.getY() - p.getY(), 2) + Math.pow(z - ((Point3D) p).z, 2));
    }

    @Override
    public Point3D clone(){
        return new Point3D(this);
    }
}

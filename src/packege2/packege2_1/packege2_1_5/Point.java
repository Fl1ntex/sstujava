package packege2.packege2_1.packege2_1_5;

public sealed class Point implements Cloneable permits Point3D {
    private int x;
    private int y;

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }
    public Point(Point p){
        isNull(p);
        this.x = p.getX();
        this.y = p.getY();
    }

    public void setX(int x){
        this.x = x;
    }
    public void setY(int y){
        this.y = y;
    }

    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }

    @Override
    public String toString(){
        return "{" + x + ":" + y + "}";
    }
    private void isNull(Object val){
        if (val == null) {
            throw new NullPointerException();
        }
    }

    public double getDistance(Point p) {
        return Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2));
    }

    public Point clone(){
        return new Point(this);
    }
}
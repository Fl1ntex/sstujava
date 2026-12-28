package packege7.packege7_2.packege7_2_7;

import packege1.packege1_4.packege1_4_1.Point;
import packege5.packege5_1.packege5_1_3.Line;

public class ObertkaLine {
    private Line l;
    private boolean isYes = false;
    private double len;

    public ObertkaLine(Line l){
        this.l = l;
    }

    public double getLenght(){
        if (!isYes){
            len = l.getLenght();
            isYes = true;
        }
        return len;
    }

    public void setPointStart(Point p){
        l.setPointStart(p);
        isYes = false;
    }

    public void setPointEnd(Point p){
        l.setPointEnd(p);
        isYes = false;
    }
}

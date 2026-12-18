package packege6.packege6_1.packege6_1_5;

import packege2.packege2_1.packege2_1_5.*;
import packege2.packege2_3.packege2_3_5.GetFullLenght;


public class Line <T extends Point> implements GetFullLenght {
    private T start;
    private T end;

    public Line(T p1, T p2){
        start = (T) p1.clone();
        end = (T) p2.clone();
    }

    public void setPointStart(T pointStart){
        start = (T) pointStart.clone();
    }

    public void setPointEnd(T  pointEnd){
        end = (T) pointEnd.clone();
    }

    public T getStart() {
        return (T) start.clone();
    }

    public T getEnd() {
        return (T) end.clone();
    }


    public double getLenght(){
        return start.getDistance(end);
    }


    private void isNull(Object val){
        if (val == null){
            throw new NullPointerException();
        }
    }

    @Override
    public int hashCode(){
        return start.hashCode() + end.hashCode();
    }

    @Override
    public boolean equals(Object o){
        if (o == this) return true;
        if (o == null) return false;
        if (o.getClass() != getClass()) return false;
        Line l = (Line) o;

        if ((start.equals(l.getStart()) && end.equals(l.getEnd())) ||
                (start.equals(l.getEnd()) && end.equals(l.getStart()))){
            return true;
        }

        return false;
    }

    @Override
    public String toString() {
        return "Line{" +
                "start=" + start +
                ", end=" + end +
                '}';
    }
}


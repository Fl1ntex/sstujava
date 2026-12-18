package packege6.packege6_2.packege6_2_1;

import packege2.packege2_1.packege2_1_5.Point;
import packege6.packege6_1.packege6_1_5.Line;

public class SdvigLine {
    public static <T extends Point> void sdvig(Line<T> line) {
        T point = line.getStart();

        if (point.getX() >= 0) {
            point.setX(point.getX() + 10);
        }
        else{
            point.setX(point.getX() - 10);
        }


        line.setPointStart(point);
    }
}

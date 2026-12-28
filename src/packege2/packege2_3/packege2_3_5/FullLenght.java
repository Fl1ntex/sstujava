package packege2.packege2_3.packege2_3_5;

public class FullLenght {
    public static double getFullLenght(Object... array) {
        double res = 0;

        for (Object i:array) {
            if (i == null){
                throw new NullPointerException();
            }

            if (i instanceof String){
                res += ((String) i).length();
            }
            else if (i instanceof GetFullLenght){
                res += ((GetFullLenght) i).getLenght();
            }
        }
        return res;
    }
}


//Line l1 = new Line(new Point(0, 0), new Point(3, 0), new Point(3, 4));
//
//
//packege1.packege1_6.packege1_6_6.Line l2 = new packege1.packege1_6.packege1_6_6.Line(new Point(0, 0), new Point(0, 5));
//
//double res = FullLenght.getFullLenght(l1, l2);
//
//        System.out.println(res);
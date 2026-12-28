package packege7.packege7_2.packege7_2_2;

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



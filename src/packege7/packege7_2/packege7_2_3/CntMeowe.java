package packege7.packege7_2.packege7_2_3;

public class CntMeowe implements Meoweable {
    private Meoweable cat;
    private int cnt = 0;

    public CntMeowe(Meoweable cat) {
        this.cat = cat;
    }

    @Override
    public void meow() {
        cat.meow();
        cnt++;
    }

    @Override
    public void golos(int n) {
        cat.golos(n);
        cnt += n;
    }

    public int getCount() {
        return cnt;
    }
}
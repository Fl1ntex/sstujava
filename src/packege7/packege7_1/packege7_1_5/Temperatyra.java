package packege7.packege7_1.packege7_1_5;

public enum Temperatyra {
    COLD("Холодно", -50, 9),
    NORMAL("Нормально", 10, 25),
    HOT("Жарко", 26, 60);

    private String name;
    private int min;
    private int max;

    Temperatyra(String name, int min, int max) {
        this.name = name;
        this.min = min;
        this.max = max;
    }

    public String getName() {
        return name;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }
}

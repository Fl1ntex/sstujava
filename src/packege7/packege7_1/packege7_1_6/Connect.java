package packege7.packege7_1.packege7_1_6;

public class Connect {
    private DataBase dataBase;
    private boolean free = false;

    Connect(DataBase db) {
        if (db == null){
            throw new NullPointerException();
        }
        dataBase = db;
    }

    boolean isFree() {
        return free;
    }

    void open() {
        free = false;
    }

    public void close() {
        free = true;
    }

    public String getValueInd(int ind) {
        if (free) {
            throw new IllegalStateException();
        }
        return dataBase.getValueInd(ind);
    }

    public void addValue(String value) {
        if (free) {
            throw new IllegalStateException();
        }
        dataBase.addValue(value);
    }
}
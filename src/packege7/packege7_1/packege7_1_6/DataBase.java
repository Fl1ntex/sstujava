package packege7.packege7_1.packege7_1_6;

import java.util.ArrayList;
import java.util.List;

public class DataBase {
    private List<String> array = new ArrayList<>(List.of("DA", "DAW", "gs", "dar", "dwgr", "djif", "Dwad", "Dwa", "nmgr", "dakw"));

    private List<Connect> connection = new ArrayList<>();
    private int maxConnecting;

    public DataBase(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException();
        }
        maxConnecting = n;
    }

    public Connect getConnection() {
        for (Connect connect:connection) {
            if (connect.isFree()) {
                connect.open();
                return connect;
            }
        }

        if (connection.size() >= maxConnecting) {
            return null;
        }

        Connect connect = new Connect(this);
        connection.add(connect);
        return connect;
    }

    String getValueInd(int ind) {
        if (ind < 0 || ind >= array.size()) {
            return null;
        }
        return array.get(ind);
    }

    void addValue(String value) {
        array.add(value);
    }
}
package packege6.packege6_1.packege6_1_2;

public class Storage <T>{
    private final T value;

    public Storage(T value){
        this.value = value;
    }

    public T getValue(T defaultValue){
        if (value == null){
            return defaultValue;
        }
        return value;
    }
}

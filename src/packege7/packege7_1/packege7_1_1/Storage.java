package packege7.packege7_1.packege7_1_1;

public class Storage<T>{
    private final T value;
    private static Storage storage;

    private Storage(T value){
        this.value = value;
    }

    public T getValue(T defaultValue){
        if (value == null){
            return defaultValue;
        }
        return value;
    }


    public static Storage createStorageNull(){
        if (storage == null){
            storage = new Storage(null);
        }
        return storage;
    }

    public static <T> Storage<T> createStorageNotNull(T value) {
        if (value == null) {
            throw new IllegalArgumentException();
        }
        return new Storage<>(value);
    }

}




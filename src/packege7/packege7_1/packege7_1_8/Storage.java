package packege7.packege7_1.packege7_1_8;

import java.util.function.Supplier;

public class Storage<T>{
    private Lymbda<T> value;
    private Supplier<T> supplier;

    public Storage(Lymbda<T> value){
        this.value = value;
    }

    public T getValue(T defaultValue){
        T returnValue = value.func();

        if (returnValue == null){
            return defaultValue;
        }
        return returnValue;
    }
}

//Storage<Integer> val = new Storage<>(() -> 1 + 3);
//        System.out.println(val.getValue(10));
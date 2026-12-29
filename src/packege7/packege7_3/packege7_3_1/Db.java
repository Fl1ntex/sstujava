package packege7.packege7_3.packege7_3_1;

import java.util.*;
import java.util.function.Function;

public class Db {
    private final List<String> data;

    private final Map<Class<?>, Function<String, ?>> converters = new HashMap<>();

    public Db(List<String> data) {
        this.data = data;
    }

    public <T> void register(Class<T> type, Function<String, T> converter) {
        converters.put(type, converter);
    }

    public <T> T get(int index, Class<T> type) {
        String value = data.get(index);

        Function<String, ?> converter = converters.get(type);

        if (converter == null) {
            throw new IllegalArgumentException("neizvestnue type");
        }

        return type.cast(converter.apply(value));
    }
}
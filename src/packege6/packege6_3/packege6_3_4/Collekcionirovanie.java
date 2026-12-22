package packege6.packege6_3.packege6_3_4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Collekcionirovanie {
    public static <T, P> P method(
            Collection<T> list,
            CreateCollection<P> createCollection,
            AddCollection<P, T> addCollection) {

        P res = createCollection.create();

        for (T t:list){
            addCollection.method(res, t);
        }

        return res;
    }
}
//
//ArrayList<Integer>  array = new ArrayList<>();
//        array.add(1);
//        array.add(-3);
//        array.add(7);
//
//ArrayList<ArrayList<Integer>> arr =  Collekcionirovanie.method(array, () -> {
//            ArrayList<ArrayList<Integer>> result = new ArrayList<>();
//            result.add(new ArrayList<>());
//            result.add(new ArrayList<>());
//            return result;
//        },
//        (x, y) -> {
//            if (y > 0) {
//                x.get(0).add(y);
//            } else {
//                x.get(1).add(y);
//            }
//        });
//
//        System.out.println(arr.get(0));
//        System.out.println(arr.get(1));



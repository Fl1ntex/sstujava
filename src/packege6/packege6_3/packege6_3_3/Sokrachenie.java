package packege6.packege6_3.packege6_3_3;

import java.util.ArrayList;

public class Sokrachenie {
    public static <T> T method(ArrayList<T> arrayList, Sorkeable<T> sorkeable) {
        T result = arrayList.get(0);

        for (int i = 1; i < arrayList.size(); i++) {
            result = sorkeable.method(result, arrayList.get(i));
        }

        return result;
    }
}

//ArrayList<String> arrayList = new ArrayList<>(List.of("qwerty", "asdfg", "zx"));
//String res = Sokrachenie.method(arrayList, (a, b) -> a + b);
//        System.out.println(res);

//ArrayList<Integer> arrayList = new ArrayList<>(List.of(1,-3,-4,5));
//Integer res = Sokrachenie.method(arrayList, (a, b) -> a + b);
//        System.out.println(res);


//ArrayList<ArrayList<Integer>> arrayList = new ArrayList<>();
//
//        arrayList.add(new ArrayList<>(List.of(1,2,3,4)));
//        arrayList.add(new ArrayList<>(List.of(-1,-2,-3,-4)));
//        arrayList.add(new ArrayList<>(List.of(4,3,2,1)));
//
//ArrayList<Integer> res = Sokrachenie.method(arrayList, (a, b) ->{
//    ArrayList<Integer> array = new ArrayList<>();
//    array.add(0);
//    for (ArrayList<Integer> x:arrayList){
//        array.set(0,array.get(0) + x.size());
//    }
//    return array;
//});
//
//        System.out.println(res);
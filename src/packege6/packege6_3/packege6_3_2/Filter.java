package packege6.packege6_3.packege6_3_2;

import java.util.ArrayList;

public class Filter {
    public static <T> ArrayList<T> method(ArrayList<T> arrayList,
                                          Filterable<T> filterable){
        ArrayList<T> lst = new ArrayList<>();

        for (T t:arrayList){
            if (filterable.test(t)){
                lst.add(t);
            }
        }
        return lst;
    }
}

//ArrayList<String> arrayList = new ArrayList<>(List.of("qwerty", "DAвWD", "1"));
//ArrayList<String> strings = Filter.method(arrayList, x -> x.length() > 4);
//        System.out.println(strings);

//ArrayList<Integer> arrayList = new ArrayList<>(List.of(1,-3,-4,5));
//ArrayList<Integer> list = Filter.method(arrayList, x -> x > 0);
//        System.out.println(list);





//int[] arr1 = {1,2,3,4};
//int[] arr2 = {-1,-2,-3,-4};
//int[] arr3 = {4,3,2,1};
//
//ArrayList<int[]> arrayList = new ArrayList<>(List.of(arr1,arr2,arr3));
//
//ArrayList<int[]> list = Filter.method(arrayList,x ->
//{
//    for (int i:x){
//        if (i < 0){
//            return false;
//        }
//    }
//    return true;
//});
//        for (int[] arr : list) {
//        System.out.println(Arrays.toString(arr));
//        }
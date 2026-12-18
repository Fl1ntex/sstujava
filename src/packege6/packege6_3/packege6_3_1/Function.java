package packege6.packege6_3.packege6_3_1;

import java.util.ArrayList;

public class Function {
    public static  <T, P> ArrayList<P> function(ArrayList<T> arrayList, Applyable<T,P> applyable){
        ArrayList<P> newList = new ArrayList<>(arrayList.size());
        for (T t:arrayList){
            newList.add(applyable.apply(t));
        }
        return newList;
    }
}


//        ArrayList<String> arrayList = new ArrayList<>(List.of("qwerty", "DAWD", "1"));
//        ArrayList<Integer> lst = Function.function(arrayList,x -> x.length());
//        System.out.println(lst);

//        ArrayList<Integer> arrayList = new ArrayList<>(List.of(1,-3,-4,5));
//        ArrayList<Integer> list = Function.function(arrayList, Math::abs);
//        System.out.println(list);

//        int[] arr1 = {1,2,3,4};
//        int[] arr2 = {-1,-2,-3,-4};
//        int[] arr3 = {4,3,2,1};
//
//        ArrayList<int[]> arrayList = new ArrayList<>(List.of(arr1,arr2,arr3));
//
//        ArrayList<Integer> lst = Function.function(arrayList,x -> {
//            int max = x[0];
//            for (int i:x){
//                if (max < i){
//                    max = i;
//                }
//            }
//            return max;
//        });
//
//        System.out.println(lst);
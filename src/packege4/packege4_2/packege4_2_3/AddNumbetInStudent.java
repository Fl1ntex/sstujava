package packege4.packege4_2.packege4_2_3;

import packege4.packege4_1.packege4_1_1.IncorrectAssessment;
import packege4.packege4_1.packege4_1_1.NotHaveRule;
import packege4.packege4_1.packege4_1_1.Rule;
import packege4.packege4_1.packege4_1_1.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AddNumbetInStudent {
    public static boolean addNumber(Student[] array){
        Random r = new Random();
        List<Object> arr = new ArrayList<>(array.length);
        for (int i = 0; i < array.length; i++){
            int val = r.nextInt(1,11);
            if (array[i].isAddEstimation(val)){
                arr.add(val);
            }
            else {
                System.out.println("ne dobavili");
                return false;
            }
        }
        for (int i = 0; i < array.length; i++){
            array[i].add(arr.get(i));
        }
        return true;
    }
}


//Rule r = new Rule() {
//    @Override
//    public boolean rule(Object obj) {
//        return (int)obj >= 2 && (int)obj <= 5 ;
//    }
//};
//
//Student<Integer>[] array = new Student[]{
//        new Student<Integer>("Dawdaw", r),
//        new Student<Integer>("Dawdaw", r),
//        new Student<Integer>("Dawdaw", r),
//        new Student<Integer>("Dawdaw", r),
//};
//        for (int i = 0; i < 4; i++){
//array[i].add(5);
//        }
//
//                AddNumbetInStudent.addNumber(array);
//
//        for (int i = 0; i < 4; i++){
//        System.out.println(array[i]);
//        }
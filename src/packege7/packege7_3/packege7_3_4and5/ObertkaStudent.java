package packege7.packege7_3.packege7_3_4and5;

import packege6.packege6_1.packege6_1_4.Student;

import java.util.ArrayList;
import java.util.List;

public class ObertkaStudent<T> {
    private Student<T> student;
    private List<Boolean> array = new ArrayList<>();
    private List<String> nameHistory = new ArrayList<>();
    private List<StudentSave<T>> saves = new ArrayList<>();

    public ObertkaStudent(Student<T> s){
        this.student = s;
    }

    public void add(T value){
        student.add(value);
        array.add(false);
    }

    public void setName(String name){
        nameHistory.add(student.getName());
        student.setName(name);
        array.add(true);
    }

    public void otkat(){
        if (array.isEmpty()){
            return;
        }

        if (array.getLast()){
            student.setName(nameHistory.getLast());
            nameHistory.remove(nameHistory.size() - 1);
        }
        else{
            student.removeLast();
        }

        array.remove(array.size() - 1);
    }

    public void save(){
        saves.add(new StudentSave<>(
                student.getName(),
                student.getArray()
        ));
    }

    public void getLastSave(){
        if (saves.isEmpty()){
            return;
        }

        StudentSave<T> save = saves.removeLast();
        student = new Student<>(save.getName(), student.getRule());
        for (T value:save.getArray()){
            student.add(value);
        }

        array.clear();
        nameHistory.clear();
    }

    @Override
    public String toString() {
        return "ObertkaStudent{" +
                "student=" + student +
                '}';
    }
}


//Rule r = new Rule() {
//    @Override
//    public boolean rule(Object obj) {
//        return ((int)obj >= 2) && ((int)obj <= 5);
//    }
//
//    @Override
//    public double avg(Student obj) {
//        double rez = 0;
//        for (Object i:obj.getArray()){
//            rez += (double)i;
//        }
//        return rez;
//    }
//};
//
//ObertkaStudent<Integer> s = new ObertkaStudent<>(new Student<Integer>("name",r));
//        s.add(4);
//        s.add(3);
//        s.setName("dwadaw");
//        s.add(4);
//        System.out.println(s);
//        s.otkat();
//        s.otkat();
//        System.out.println(s);





package packege7.packege7_3.packege7_3_4and5;

import java.util.List;

public class StudentSave<T> {
    private String name;
    private List<T> array;

    public StudentSave(String name, List<T> array){
        this.name = name;
        this.array = List.copyOf(array);
    }

    public String getName(){
        return name;
    }

    public List<T> getArray(){
        return array;
    }
}
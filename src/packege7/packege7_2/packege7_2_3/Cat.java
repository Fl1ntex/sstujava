package packege7.packege7_2.packege7_2_3;

public class Cat implements Meoweable{
    private String name;

    public Cat(String name){
        this.name = name;
    }

    @Override
    public void meow() {
        System.out.println(name + " meow");
    }

    @Override
    public void golos(int n){
        while (n-- > 0){
            System.out.println(name + " muy");
        }
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                '}';
    }
}

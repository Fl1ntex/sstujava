package packege7.packege7_2.packege7_2_4;

import packege7.packege7_2.packege7_2_3.Meoweable;

public class CatDog implements Gavable, Meoweable {
    private String name;

    public CatDog(String name){
        this.name = name;
    }

    @Override
    public void meow() {
        System.out.println("meow");
    }

    @Override
    public void gav() {
        System.out.println("gav");
    }

    @Override
    public void golos(int n) {
        for(int i = 0; i < n; i++){
            System.out.println("meow");
            System.out.println("gav");
        }
    }
}

//CatDog catDog = new CatDog("Dwada");
//Meoweable m = catDog;
//Gavable g = catDog;
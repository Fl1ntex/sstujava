package packege7.packege7_3.packege7_3_2;

public class Karatist {
    private final String name;

    public Karatist(String name){
        this.name = name;
    }

    public void hitFoot(){
        System.out.println(name + " bac");
    }

    public void hitRyka(){
        System.out.println(name + " kiy");
    }

    public void hitJump(){
        System.out.println(name + " vgyx");
    }

}


//Karatist k = new Karatist("daw");
//
//Hit h = new Hit() {
//    @Override
//    public void hits(Karatist k) {
//        k.hitRyka();
//        k.hitFoot();
//        k.hitRyka();
//        k.hitJump();
//    }
//};
//
//        h.hits(k);
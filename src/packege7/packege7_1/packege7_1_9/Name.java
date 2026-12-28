package packege7.packege7_1.packege7_1_9;

public class Name {
    private String name;
    private String surname;
    private String patronymic;

    private Name(String name, String surname, String patronymic){
        this.name = name;
        this.surname = surname;
        this.patronymic = patronymic;
    }

    public static class Bulder{
        private String name;
        private String surname;
        private String patronymic;

        public Bulder setName(String name){
            this.name = name;
            return this;
        }

        public Bulder setSurname(String surname){
            this.surname = surname;
            return this;
        }

        public Bulder setPatronymic(String patronymic){
            this.patronymic = patronymic;
            return this;
        }

        public Name build(){
            return new Name(name,surname,patronymic);
        }
    }


    @Override
    public String toString() {
        return "Name{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", patronymic='" + patronymic + '\'' +
                '}';
    }
}


//Name n = new Name.Bulder()
//        .setName("dwad")
//        .setSurname("dwad").build();
//
//        System.out.println(n);
public class Person {
    String fio;
    int age;
    String nation;
    String gender;
    String profession;
    boolean holostoi;

//    public Person(){
//    }
    public Person(String fio, int age){
        this.fio = fio;
        this.age = age;
    }

    public Person(String fio, int age, String nation, String gender,  String profession, boolean holostoi){
        this.fio = fio;
        this.age = age;
        this.nation = nation;
        this.gender = gender;
        this.profession = profession;
        this.holostoi = holostoi;
    }

    public String run(){
       return this.fio + " может бегать";
    }

    public String speak(){
        return this.fio + " может разговаривать";
    }

    public int getBirthDate(){
        return 2026-this.age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "fio='" + fio + '\'' +
                ", age=" + age +
                ", nation='" + nation + '\'' +
                ", gender='" + gender + '\'' +
                ", profession='" + profession + '\'' +
                ", holostoi=" + holostoi +
                '}';
    }
}

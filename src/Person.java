public class Person {
    String fio;
    int age;
    String nation;
    String gender;
    String profession;
    boolean holostoi;

    public String run(){
       return this.fio + " может бегать";
    }

    public String speak(){
        return this.fio + " может разговаривать";
    }

    public int getBirthDate(){
        return 2026-this.age;
    }
}

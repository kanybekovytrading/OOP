import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Person person1 = new Person();
        person1.fio = "Ularbekov Shaamidin";
        person1.age = 16;
        person1.gender = "Male";
        person1.nation = "Kyrgyz";
        person1.profession = "Java developer";
        person1.holostoi = true;

        System.out.println("FIO:" + person1.fio);
        System.out.println("Age:" + person1.age);
        System.out.println("Gender:" + person1.gender);
        System.out.println("Nation:" + person1.nation);
        System.out.println("Prof:" + person1.profession);
        System.out.println("Holostoi:" + person1.holostoi);

        System.out.println(person1.run());
        System.out.println(person1.speak());
        System.out.println(person1.getBirthDate());


        Person person2 = new Person();
        person2.fio = "Nurbekova Akylai";
        System.out.println(person2.run());
        System.out.println(person2.speak());
//        System.out.println("FIO:" + person2.fio);
//        System.out.println("Age:" + person2.age);
//        System.out.println("Gender:" + person2.gender);
//        System.out.println("Nation:" + person2.nation);
//        System.out.println("Prof:" + person2.profession);
//        System.out.println("Holostoi:" + person2.holostoi);

    }

}
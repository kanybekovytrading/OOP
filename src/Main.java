import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Course course = new Course();
       while (true){
           getMenu();
           int choice = scanner.nextInt();
           switch (choice){
               case 1:
                   System.out.println("Курстун атын бер");
                   String coruseName = scanner.next();
                   System.out.println("инструктордун атын бер");
                   String instName = scanner.next();
                   course = new Course(coruseName, instName);
                   System.out.println("курс кошулду");
                   break;
               case 2:
                   System.out.println("студенттин аты");
                   String stName = scanner.next();
                   System.out.println("студенттин жашы");
                   int age = scanner.nextInt();
                   if(age <=16){
                       System.out.println("Жашы 16 томон экен!");
                       break;
                   }
                   Student student = new Student(stName, age);
                   course.addNewStudent(student);
                   System.out.println("Студент кошулду");
                   break;
               case 3:
                   System.out.println(Arrays.toString(course.getStudents()));
                   break;
           }
       }

    }

    public static void getMenu(){
        System.out.println("""
                1. Добавить курс
                2. Добавить студента на курс
                3. получить всех студентов курса
                """);
    }

}
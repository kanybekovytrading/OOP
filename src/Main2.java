import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount bankAccount = null;
        while (true){
            getMenu();
            int choice = scanner.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Введите фио:");
                    String fio = scanner.next();
                    bankAccount = new BankAccount(fio, 0);
                    System.out.println("Ваш счет успешно создан!");
                    break;

                case 2:
                    if(bankAccount == null){
                        System.out.println("Сперва откройте счет!!!");
                        break;
                    }
                    System.out.println("Введите сумму пополнения:");
                    double summ = scanner.nextDouble();
                    System.out.println(bankAccount.deposit(summ));
                    break;

            }
        }
    }
    public static void getMenu(){
        System.out.println("""
                Банковская система!
                1. Открыть счет
                2. Внести деньги
                3. Снять деньги
                4. Посмотреть баланс
                5. Выйти из системы
                """);
    }
}

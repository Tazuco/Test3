import java.util.Scanner;

public class Main {

    public static int yearDays(int year) {
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            return 366;
        }
        return 365;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int cnt = 0;
        while (true)
        {
            System.out.print("Введите год в формате 'yyyy': ");
            int year = scanner.nextInt();
            System.out.print("Введите количество дней: ");
            int day = scanner.nextInt();
            int trueDays = yearDays(year);
            if (trueDays == day) {
                cnt++;
                continue;
            }
            System.out.println("Неправильно! В этом году " + trueDays + " дней!");
            break;
            }
        System.out.println("Набрано очков: " + cnt);
    }
}
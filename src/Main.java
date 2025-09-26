import java.util.Arrays;

public class Main {
    public static void main(String[] args)
    {
        System.out.println("Hello, World!");
        /// Tesk1
        System.out.println("Tesk1");
        int[] workers = {22000, 18000, 35000, 27400, 43800};
        int monthlyPayments = 0;
        for (int i = 0; i < workers.length; i++) {
            monthlyPayments += workers[i];
            }
            System.out.println("Сумма трат за месяц составила " + monthlyPayments + " Рублей");
        /// Tesk2
        System.out.println("Tesk2");
        int min = workers[0];
        int max = workers[0];
        for (int i = 1; i < workers.length ; i++) {
            if (workers[i] < min) {
                min = workers[i];
            }
            if (workers[i] > max) {
                max = workers[i];
            }
        }
        System.out.println("Минимальная сумма трат за неделю составила " + min + " рублей. " +
                "Максимальная сумма трат за неделю составила " + max + " рублей. ");
        ///teck3
        System.out.println("teck3");
        int sum = 0;
        for (int i = 0; i < workers.length; i++) {
            sum += workers[i];
        }
        double average = (double) sum / workers.length;
        System.out.println("Средняя сумма трат за месяц составила " + average + " рублей.");
        ///teck4
        System.out.println("teck4");
        char[] reverseFullName = { 'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        for (int i = 0; i < reverseFullName.length / 2; i++) {
            char temp = reverseFullName[i];
            reverseFullName[i] = reverseFullName[reverseFullName.length - 1 - i];
            reverseFullName[reverseFullName.length - 1 - i] = temp;
        }
        String result = new String(reverseFullName);
        System.out.println(result);
    }

}
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        int desiredSum = 2_459_000;
        int sum = 0;
        int amount = 15_000;
        double procent = 1D / 100;
        int month = 0;
        while (sum < desiredSum) {
            sum += amount;
            sum = (int) (sum * (1 + procent));
            month++;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + sum + " рублей");
        }
        System.out.println("Задача 2");
        int nomber = 0;
        while (nomber < 10) {
            nomber++;
            System.out.print(nomber + "");
        }
        System.out.println();
        for (; nomber >= 1; nomber--) {
            System.out.print(nomber + "");
        }
        System.out.println();
        System.out.println("Задача 3");
        int populytion = 12_000_000;
        int fertilytyPerThousend = 17;
        int mortalytyPerThousend = 8;
        int currentYear = 2024;
        for (int year = currentYear; year < currentYear + 10; year++) {
            populytion += populytion * fertilytyPerThousend / 1000 - populytion * mortalytyPerThousend / 1000;
            System.out.println("Год " + year + ", численность населения составляет " + populytion);
        }
        System.out.println("Задача 4");
        procent = 7D / 100;
        desiredSum = 12_000_000;
        sum = amount;
        month = 0;
        while (sum < desiredSum) {
            sum = (int) (sum * (1 + procent));
            month++;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + sum + " рублей");
        }
        System.out.println("Задача 5");
        sum = amount;
        month = 0;
        while (sum < desiredSum) {
            sum = (int) (sum * (1 + procent));
            month++;
            if (month % 6 == 0) {
                System.out.println("Месяц " + month + ", сумма накоплений равна " + sum + " рублей");
            }
        }
        System.out.println("Задача 6");
        sum = amount;
        month = 0;
        int months = 12 * 9;
        while (month < months) {
            sum = (int) (sum * (1 + procent));
            month++;
            if (month % 6 == 0) {
                System.out.println("Месяц " + month + ", сумма накоплений равна " + sum + " рублей");
            }
        }
        System.out.println("Задача 7");
        int firstFriday = 3;
        for (int day = firstFriday; day <= 31; day+=7   ){
            System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
        }
        System.out.println("Задача 8");
        int period = 79;
        int startSeeting = 0;
        int start = currentYear-200;
        int end = currentYear+100;
        for  (int year = startSeeting; year < end; year += period) {
            if (year > start) {
                System.out.println(year);
           }
        }
    }
}
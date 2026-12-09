public class Main {
    public static void main(String[] args) {
        int[] purchases = {1200, 800, 2500, 600, 1900};
        int totalSum = 0;
        for (int i = 0; i < purchases.length; i++) {
            totalSum += purchases[i];
        }
        double cashbackPercent = 0.0;
        if (totalSum > 5000) {
            cashbackPercent = 10.0;
        } else if (totalSum > 2000) {
            cashbackPercent = 5.0;
        } else {
            cashbackPercent = 0.0;
        }
        double bonusAmount = totalSum * (cashbackPercent / 100.0);
        System.out.println("Общая сумма покупок: " + totalSum + " руб.");
        System.out.println("Процент кэшбека: " + cashbackPercent + "%");
        System.out.println("Сумма начисленных бонусов: " + bonusAmount + " руб.");
        System.out.println("Модуль успешно инициализирован в Git!");
    }
}

import ru.netology.stats.StatsService;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        StatsService service = new StatsService();
        int[] arr = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        int result = service.getAmount(arr);
        System.out.println("сумма всех продаж                         " + result);

        double mAverage = service.monthlyAverage(arr);
        System.out.println("средня сумма за месяц                      " + mAverage);

        int maxS = service.maxSales(arr);
        System.out.println("В этом месяце были максимальные продажи     " + maxS);

        int minS = service.minSales(arr);
        System.out.println("В этом месяце были минимальные продажи      " + minS);

        int down = service.downAverage(arr);
        System.out.println("Количество месяцев продаж ниже среднего     " + down);

        int up = service.upAverage(arr);
        System.out.println("Количество месяцев продаж выше среднего     " + up);
    }
}

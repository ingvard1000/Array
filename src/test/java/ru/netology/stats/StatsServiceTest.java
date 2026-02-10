package ru.netology.stats;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {

    @Test
    void getAmountIncome() {
        StatsService service = new StatsService();
        int[] arr = {-5, 15, 40, 0, 17};
        int expected = 67;
        int actual = service.getAmount(arr);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void getMonthlyAverage() {
        StatsService service = new StatsService();
        int[] arr = {-5, 15, 40, 0, 17};
        double expected = 13.4;
        double actual = service.monthlyAverage(arr);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void getMaxSales() {
        StatsService service = new StatsService();
        int[] arr = {-5, 15, 40, 0, 17};
        int expected = 3;
        int actual = service.maxSales(arr);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void getMinSales() {
        StatsService service = new StatsService();
        int[] arr = {-5, 15, 40, 0, 17};
        int expected = 1;
        int actual = service.minSales(arr);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void getDownAverage() {
        StatsService service = new StatsService();
        int[] arr = {-5, 15, 40, 0, 17};
        int expected = 2;
        int actual = service.downAverage(arr);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void getUpAvarage() {
        StatsService service = new StatsService();
        int[] arr = {-5, 15, 40, 0, 17};
        int expected = 3;
        int actual = service.upAverage(arr);
        Assertions.assertEquals(expected, actual);

    }


}

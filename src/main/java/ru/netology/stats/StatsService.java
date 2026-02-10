package ru.netology.stats;

public class StatsService {


    public int getAmount(int[] cash) {
        int amount = 0;
        for (int i = 0; i < cash.length; i++) {
            amount = amount + cash[i];
        }
        return amount;
    }

    public double monthlyAverage(int[] cash) {
        double average = 0;
        int cost = 0;
        for (int i = 0; i < cash.length; i++) {
            average = average + cash[i];
        }
        average = average / cash.length;
        return average;
    }

    public int maxSales(int[] cash) {
        int max = cash[0];        //максимальное значение
        int iMax = 0;       //значение месяца с максимальной прибылью
        for (int i = 0; i < cash.length; i++) {
            if (cash[i] >= max) {
                max = cash[i];
                iMax = i + 1;
            }
        }
        return iMax;
    }

    public int minSales(int[] cash) {
        int min = cash[0];
        int iMin = 0;
        for (int i = 0; i < cash.length; i++) {
            if (min >= cash[i]) {
                min = cash[i];
                iMin = i + 1;
            }
        }
        return iMin;
    }

    public int downAverage(int[] cash) {
        double average = 0;
        int cost = 0;                       //счетчик месяцев, ниже средних продаж
        for (int i = 0; i < cash.length; i++) {
            average = average + cash[i];
        }
        average = average / cash.length;
        for (int i = 0; i < cash.length; i++) {
            if (cash[i] < average) {
                cost = cost + 1;
            }
        }
        return cost;
    }

    public int upAverage(int[] cash) {
        double average = 0;
        int cost = 0;                       //счетчик месяцев, выше средних продаж
        for (int i = 0; i < cash.length; i++) {
            average = average + cash[i];
        }
        average = average / cash.length;
        for (int i = 0; i < cash.length; i++) {
            if (cash[i] > average) {
                cost = cost + 1;
            }
        }
        return cost;
    }


}



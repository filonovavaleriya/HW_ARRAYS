package ru.netology.stats;


public class StatsService {

    public long totalSales (long[] sales) {
        long total = 0; // сумму всех продаж
        for (long sale : sales) {
            total += sale;
        }
        return total;
    }

    public double averageSales(long[] sales) {
            validateSales(sales); // среднюю сумму продаж в месяц
            return (double) totalSales(sales) / sales.length;
    }

    private void validateSales(long[] sales) {
    }

    public int maxMonthSales(long[] sales) {
        int maxMonth = 0; // номер месяца с максимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // значит, в рассматриваемом i-м месяце продаж больше
                maxMonth = i; // запомним его как максимальный
            }
        }

        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int minMonthSales(long[] sales) {
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }

        return minMonth + 1;
    }

    public int belowAverageSales(long[] sales) {
        int counter = 0; // количество месяцев, в которых продажи были ниже среднего
        double average = averageSales(sales);
        for (long sale : sales) {
            if (sale < average) {
                counter++;
            }
        }
        return counter;
    }

    public int aboveAverageSales(long[] sales) {
        int counter = 0; // количество месяцев, в которых продажи были выше среднего
        double average = averageSales(sales);
        for (long sale : sales) {
            if (sale > average) {
                counter++;
            }
        }
        return counter;
    }


}

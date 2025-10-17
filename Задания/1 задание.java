import java.util.Random;
import java.util.Arrays;

public class CarPark {
    public static void main(String[] args) {
        Random random = new Random();
        int[] years = new int[50];
        
        // Заполняем массив случайными годами
        for (int i = 0; i < years.length; i++) {
            years[i] = random.nextInt(26) + 2000; // 2000-2025
        }
        
        System.out.println("Все годы выпуска:");
        System.out.println(Arrays.toString(years));
        
        System.out.println("\nМашины, выпущенные после 2015 года:");
        int[] carsAfter2015 = Arrays.stream(years)
                                   .filter(year -> year > 2015)
                                   .toArray();
        System.out.println(Arrays.toString(carsAfter2015));
        
        // Считаем средний возраст авто
        int currentYear = 2024;
        double averageAge = Arrays.stream(years)
                                 .mapToDouble(year -> currentYear - year)
                                 .average()
                                 .orElse(0);
        
        System.out.printf("\nСредний возраст авто: %.2f лет\n", averageAge);
    }
}
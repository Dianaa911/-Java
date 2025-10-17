import java.util.*;

public class CarModels {
    public static void main(String[] args) {
        // Создаем список с названиями моделей машин (с дубликатами)
        List<String> carModels = Arrays.asList(
            "Toyota Camry", "BMW X5", "Toyota Camry", "Tesla Model S", 
            "Honda Civic", "BMW X5", "Tesla Model 3", "Audi A4",
            "Mercedes C-Class", "Tesla Model Y", "Honda Civic", "Ford Focus"
        );

        System.out.println("Исходный список с дубликатами:");
        System.out.println(carModels);

        // Удаляем дубликаты и сортируем в обратном алфавитном порядке
        Set<String> uniqueSet = new HashSet<>(carModels);
        List<String> uniqueModels = new ArrayList<>(uniqueSet);
        uniqueModels.sort(Collections.reverseOrder());

        System.out.println("\nУникальные модели в обратном алфавитном порядке:");
        System.out.println(uniqueModels);

        // Заменяем модели с "Tesla" на "ELECTRO_CAR"
        List<String> processedModels = new ArrayList<>();
        for (String model : uniqueModels) {
            if (model.contains("Tesla")) {
                processedModels.add("ELECTRO_CAR");
            } else {
                processedModels.add(model);
            }
        }

        System.out.println("\nПосле замены Tesla на ELECTRO_CAR:");
        System.out.println(processedModels);

        // Сохраняем в Set
        Set<String> carSet = new HashSet<>(processedModels);
        System.out.println("\nРезультат в Set:");
        System.out.println(carSet);
    }
}
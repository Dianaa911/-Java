import java.util.*;

// Используем record для автоматической реализации equals, hashCode, toString
record CarRecord(String VIN, String model, String manufacturer, int year, int mileage, double price) 
    implements Comparable<CarRecord> {
    
    // 4. Реализация Comparable для сортировки по году выпуска (от новых к старым)
    @Override
    public int compareTo(CarRecord other) {
        return Integer.compare(other.year, this.year);
    }
}

public class CarRecordDemo {
    public static void main(String[] args) {
        // Создаем машины используя record
        CarRecord car1 = new CarRecord("VIN001", "Camry", "Toyota", 2020, 50000, 25000.0);
        CarRecord car2 = new CarRecord("VIN002", "X5", "BMW", 2022, 15000, 65000.0);
        CarRecord car3 = new CarRecord("VIN001", "Corolla", "Toyota", 2019, 60000, 20000.0); // Дубликат VIN

        Set<CarRecord> carSet = new HashSet<>();
        System.out.println("=== ДОБАВЛЕНИЕ МАШИН В HashSet (record) ===");
        System.out.println("car1 добавлен: " + carSet.add(car1));
        System.out.println("car2 добавлен: " + carSet.add(car2));
        System.out.println("car3 добавлен: " + carSet.add(car3)); // false - дубликат VIN

        System.out.println("\nМашины в HashSet:");
        carSet.forEach(System.out::println);

        // Сортировка
        List<CarRecord> sortedCars = new ArrayList<>(carSet);
        Collections.sort(sortedCars);
        System.out.println("\nОтсортировано по году (новые -> старые):");
        sortedCars.forEach(System.out::println);
    }
}
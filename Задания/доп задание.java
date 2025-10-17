import java.util.*;
import java.util.stream.Collectors;

// Enum для типов автомобилей
enum CarType {
    SEDAN, SUV, ELECTRIC, HATCHBACK, COUPE, TRUCK, VAN, SPORT
}

class Car {
    private String VIN;
    private String model;
    private String manufacturer;
    private int year;
    private int mileage;
    private double price;
    private CarType type;

    public Car(String VIN, String model, String manufacturer, int year, int mileage, double price, CarType type) {
        this.VIN = VIN;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
        this.type = type;
    }

    // Геттеры
    public String getVIN() { return VIN; }
    public String getModel() { return model; }
    public String getManufacturer() { return manufacturer; }
    public int getYear() { return year; }
    public int getMileage() { return mileage; }
    public double getPrice() { return price; }
    public CarType getType() { return type; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Car car = (Car) obj;
        return Objects.equals(VIN, car.VIN);
    }

    @Override
    public int hashCode() {
        return Objects.hash(VIN);
    }

    @Override
    public String toString() {
        return String.format("%s %s (%d) - %s, %,d км, %,.2f руб., VIN: %s",
                manufacturer, model, year, type, mileage, price, VIN);
    }
}

class CarDealership {
    private Set<Car> cars;

    public CarDealership() {
        this.cars = new HashSet<>();
        // Добавляем тестовые данные
        initializeTestData();
    }

    private void initializeTestData() {
        addCar(new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000.0, CarType.SEDAN));
        addCar(new Car("VIN002", "RAV4", "Toyota", 2022, 15000, 35000.0, CarType.SUV));
        addCar(new Car("VIN003", "Model S", "Tesla", 2023, 10000, 85000.0, CarType.ELECTRIC));
        addCar(new Car("VIN004", "Civic", "Honda", 2021, 30000, 22000.0, CarType.SEDAN));
        addCar(new Car("VIN005", "X5", "BMW", 2022, 20000, 65000.0, CarType.SUV));
        addCar(new Car("VIN006", "Model 3", "Tesla", 2023, 5000, 55000.0, CarType.ELECTRIC));
        addCar(new Car("VIN007", "CR-V", "Honda", 2019, 60000, 28000.0, CarType.SUV));
        addCar(new Car("VIN008", "Corolla", "Toyota", 2021, 35000, 20000.0, CarType.SEDAN));
        addCar(new Car("VIN009", "iX", "BMW", 2023, 3000, 95000.0, CarType.ELECTRIC));
        addCar(new Car("VIN010", "Accord", "Honda", 2020, 40000, 30000.0, CarType.SEDAN));
    }

    // 1. Добавить машину в автоцентр (проверять дубликаты по VIN)
    public boolean addCar(Car car) {
        if (cars.contains(car)) {
            System.out.println("Ошибка: Машина с VIN " + car.getVIN() + " уже существует!");
            return false;
        }
        cars.add(car);
        System.out.println("Машина добавлена: " + car.getManufacturer() + " " + car.getModel());
        return true;
    }

    // 2. Найти все машины указанного производителя (использовать Stream)
    public List<Car> findCarsByManufacturer(String manufacturer) {
        return cars.stream()
                .filter(car -> car.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    // 3. Вывести среднюю цену машин определённого типа
    public double getAveragePriceByType(CarType type) {
        return cars.stream()
                .filter(car -> car.getType() == type)
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0.0);
    }

    // 4. Вернуть список машин, отсортированных по году выпуска (от новых к старым)
    public List<Car> getCarsSortedByYear() {
        return cars.stream()
                .sorted(Comparator.comparingInt(Car::getYear).reversed())
                .collect(Collectors.toList());
    }

    // 5. ** Реализовать статистику
    // Количество машин каждого типа

public Map<CarType, Long> getCarCountByType() {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }

    // Самая старая и самая новая машина в наличии
    public void printOldestAndNewestCars() {
        Optional<Car> oldestCar = cars.stream()
                .min(Comparator.comparingInt(Car::getYear));
        Optional<Car> newestCar = cars.stream()
                .max(Comparator.comparingInt(Car::getYear));

        System.out.println("Самая новая машина:");
        newestCar.ifPresentOrElse(
                car -> System.out.println("  " + car),
                () -> System.out.println("  Нет данных")
        );

        System.out.println("Самая старая машина:");
        oldestCar.ifPresentOrElse(
                car -> System.out.println("  " + car),
                () -> System.out.println("  Нет данных")
        );
    }

    // Дополнительные полезные методы
    public List<Car> getAllCars() {
        return new ArrayList<>(cars);
    }

    public int getTotalCarsCount() {
        return cars.size();
    }

    public void printAllCars() {
        System.out.println("\n=== ВСЕ МАШИНЫ В АВТОЦЕНТРЕ (" + cars.size() + " шт.) ===");
        cars.forEach(car -> System.out.println("  " + car));
    }

    // Поиск машин по типу
    public List<Car> findCarsByType(CarType type) {
        return cars.stream()
                .filter(car -> car.getType() == type)
                .collect(Collectors.toList());
    }

    // Машины с пробегом меньше указанного
    public List<Car> findCarsWithLowMileage(int maxMileage) {
        return cars.stream()
                .filter(car -> car.getMileage() < maxMileage)
                .collect(Collectors.toList());
    }
}

public class CarDealershipSystem {
    private static CarDealership dealership = new CarDealership();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        showMainMenu();
    }

    private static void showMainMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║           АВТОЦЕНТР - МЕНЮ           ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║ 1. Показать все машины               ║");
            System.out.println("║ 2. Добавить машину                   ║");
            System.out.println("║ 3. Найти машины по производителю     ║");
            System.out.println("║ 4. Средняя цена по типу              ║");
            System.out.println("║ 5. Машины по году (новые → старые)   ║");
            System.out.println("║ 6. Статистика                        ║");
            System.out.println("║ 7. Найти машины по типу              ║");
            System.out.println("║ 8. Машины с малым пробегом           ║");
            System.out.println("║ 0. Выход                             ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Выберите действие: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> showAllCars();
                    case 2 -> addNewCar();
                    case 3 -> findCarsByManufacturer();
                    case 4 -> showAveragePriceByType();
                    case 5 -> showCarsSortedByYear();
                    case 6 -> showStatistics();
                    case 7 -> findCarsByType();
                    case 8 -> findCarsWithLowMileage();
                    case 0 -> {
                        System.out.println("До свидания!");
                        return;
                    }
                    default -> System.out.println("Неверный выбор!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите число!");
                scanner.nextLine(); // clear invalid input
            }

}
    }

    private static void showAllCars() {
        dealership.printAllCars();
    }

    private static void addNewCar() {
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОЙ МАШИНЫ ===");
        
        System.out.print("VIN: ");
        String vin = scanner.nextLine();
        
        System.out.print("Модель: ");
        String model = scanner.nextLine();
        
        System.out.print("Производитель: ");
        String manufacturer = scanner.nextLine();
        
        System.out.print("Год выпуска: ");
        int year = scanner.nextInt();
        
        System.out.print("Пробег (км): ");
        int mileage = scanner.nextInt();
        
        System.out.print("Цена: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        
        System.out.println("Доступные типы:");
        for (CarType type : CarType.values()) {
            System.out.println("  " + type.ordinal() + ". " + type);
        }
        System.out.print("Выберите тип (0-" + (CarType.values().length - 1) + "): ");
        int typeIndex = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (typeIndex < 0 || typeIndex >= CarType.values().length) {
            System.out.println("Неверный тип!");
            return;
        }
        
        CarType type = CarType.values()[typeIndex];
        Car newCar = new Car(vin, model, manufacturer, year, mileage, price, type);
        dealership.addCar(newCar);
    }

    private static void findCarsByManufacturer() {
        System.out.print("\nВведите производителя: ");
        String manufacturer = scanner.nextLine();
        
        List<Car> foundCars = dealership.findCarsByManufacturer(manufacturer);
        
        if (foundCars.isEmpty()) {
            System.out.println("Машины производителя '" + manufacturer + "' не найдены.");
        } else {
            System.out.println("\nНайдено " + foundCars.size() + " машин " + manufacturer + ":");
            foundCars.forEach(car -> System.out.println("  " + car));
        }
    }

    private static void showAveragePriceByType() {
        System.out.println("\nДоступные типы:");
        for (CarType type : CarType.values()) {
            System.out.println("  " + type.ordinal() + ". " + type);
        }
        System.out.print("Выберите тип: ");
        int typeIndex = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (typeIndex < 0 || typeIndex >= CarType.values().length) {
            System.out.println("Неверный тип!");
            return;
        }
        
        CarType type = CarType.values()[typeIndex];
        double averagePrice = dealership.getAveragePriceByType(type);
        System.out.printf("Средняя цена машин типа %s: %,.2f руб.\n", type, averagePrice);
    }

    private static void showCarsSortedByYear() {
        List<Car> sortedCars = dealership.getCarsSortedByYear();
        System.out.println("\n=== МАШИНЫ ОТСОРТИРОВАННЫЕ ПО ГОДУ (НОВЫЕ → СТАРЫЕ) ===");
        sortedCars.forEach(car -> System.out.println("  " + car.getYear() + " - " + 
                car.getManufacturer() + " " + car.getModel()));
    }

    private static void showStatistics() {
        System.out.println("\n=== СТАТИСТИКА АВТОЦЕНТРА ===");
        System.out.println("Общее количество машин: " + dealership.getTotalCarsCount());
        
        // Количество машин каждого типа
        Map<CarType, Long> carCountByType = dealership.getCarCountByType();
        System.out.println("\nКоличество машин по типам:");
        carCountByType.forEach((type, count) -> 
            System.out.println("  " + type + ": " + count + " машин"));
        
        // Средние цены по типам
        System.out.println("\nСредние цены по типам:");
        for (CarType type : CarType.values()) {
            double avgPrice = dealership.getAveragePriceByType(type);
            System.out.printf("  %s: %,.2f руб.\n", type, avgPrice);
        }
        
        // Самая старая и новая машина
        dealership.printOldestAndNewestCars();
    }

private static void findCarsByType() {
        System.out.println("\nДоступные типы:");
        for (CarType type : CarType.values()) {
            System.out.println("  " + type.ordinal() + ". " + type);
        }
        System.out.print("Выберите тип: ");
        int typeIndex = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (typeIndex < 0 || typeIndex >= CarType.values().length) {
            System.out.println("Неверный тип!");
            return;
        }
        
        CarType type = CarType.values()[typeIndex];
        List<Car> foundCars = dealership.findCarsByType(type);
        
        if (foundCars.isEmpty()) {
            System.out.println("Машины типа '" + type + "' не найдены.");
        } else {
            System.out.println("\nНайдено " + foundCars.size() + " машин типа " + type + ":");
            foundCars.forEach(car -> System.out.println("  " + car));
        }
    }

    private static void findCarsWithLowMileage() {
        System.out.print("\nВведите максимальный пробег (км): ");
        int maxMileage = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        List<Car> foundCars = dealership.findCarsWithLowMileage(maxMileage);
        
        if (foundCars.isEmpty()) {
            System.out.println("Машины с пробегом менее " + maxMileage + " км не найдены.");
        } else {
            System.out.println("\nНайдено " + foundCars.size() + " машин с пробегом < " + maxMileage + " км:");
            foundCars.forEach(car -> System.out.println("  " + car.getMileage() + " км - " + 
                    car.getManufacturer() + " " + car.getModel()));
        }
    }
}
import java.util.*;
import java.util.stream.Collectors;

class Car {
    private String VIN;
    private String model;
    private String manufacturer;
    private int year;
    private int mileage;
    private double price;

    public Car(String VIN, String model, String manufacturer, int year, int mileage, double price) {
        this.VIN = VIN;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
    }

    // Геттеры
    public String getVIN() { return VIN; }
    public String getModel() { return model; }
    public String getManufacturer() { return manufacturer; }
    public int getYear() { return year; }
    public int getMileage() { return mileage; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("Car{VIN='%s', model='%s', manufacturer='%s', year=%d, mileage=%,d, price=%,.2f}",
                VIN, model, manufacturer, year, mileage, price);
    }
}

public class CarStreamAnalysis {
    public static void main(String[] args) {
        // Создаем список машин
        List<Car> cars = Arrays.asList(
            new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000.0),
            new Car("VIN002", "X5", "BMW", 2022, 15000, 65000.0),
            new Car("VIN003", "Civic", "Honda", 2018, 80000, 18000.0),
            new Car("VIN004", "Model S", "Tesla", 2023, 10000, 85000.0),
            new Car("VIN005", "Corolla", "Toyota", 2021, 35000, 22000.0),
            new Car("VIN006", "X3", "BMW", 2020, 55000, 45000.0),
            new Car("VIN007", "Accord", "Honda", 2019, 60000, 23000.0),
            new Car("VIN008", "Model 3", "Tesla", 2022, 20000, 55000.0),
            new Car("VIN009", "RAV4", "Toyota", 2021, 25000, 32000.0),
            new Car("VIN010", "iX", "BMW", 2023, 5000, 95000.0),
            new Car("VIN011", "CR-V", "Honda", 2020, 48000, 28000.0),
            new Car("VIN012", "Model Y", "Tesla", 2023, 8000, 60000.0)
        );

        System.out.println("ИСХОДНЫЙ СПИСОК МАШИН (" + cars.size() + " шт.):");
        cars.forEach(car -> System.out.println("  " + car.getManufacturer() + " " + car.getModel() + 
                         " -
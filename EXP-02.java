class Vehicle {
    public String brandName;
    public String modelName;
    public float price;

    private float mileage;
    private int speed;

    public float getMileage() {
        return mileage;
    }

    public void setMileage(float mileage) {
        this.mileage = mileage;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public Vehicle() {
        brandName = "MG";
        modelName = "Hector";
        price = 1150000;
        mileage = 15.5f;
        speed = 0;
    }

    public Vehicle(String brandName, String modelName, float price, float mileage) {
        this.brandName = brandName;
        this.modelName = modelName;
        this.price = price;
        this.mileage = mileage;
        this.speed = 0;
    }

    public Vehicle(Vehicle v) {
        this.brandName = v.brandName;
        this.modelName = v.modelName;
        this.price = v.price;
        this.mileage = v.mileage;
        this.speed = v.speed;
    }

    public void start() {
        System.out.println(brandName + " started");
    }

    public void drive() {
        System.out.println(brandName + " is driving");
    }

    public void stop() {
        System.out.println(brandName + " stopped");
        speed = 0;
    }

    public float calcMileage(float fuel, float distance) {
        mileage = distance / fuel;
        return mileage;
    }

    public void changeSpeed(int change) {
        speed += change;
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle();
        Vehicle v2 = new Vehicle("Toyota", "Camry", 2500000, 18.2f);
        Vehicle v3 = new Vehicle(v2);

        Vehicle[] vehicles = {v1, v2, v3};

        System.out.println("------------------------------------------------");
        System.out.println("Brand Name\tModel Name\tPrice\tMileage");
        System.out.println("------------------------------------------------");

        for (Vehicle v : vehicles) {
            System.out.println(
                v.brandName + "\t\t" +
                v.modelName + "\t\t" +
                v.price + "\t" +
                v.getMileage()
            );
        }

        System.out.println("------------------------------------------------");
    }
}

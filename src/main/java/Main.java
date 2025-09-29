import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Race currentRace = new Race();

        for (int i = 1; i <= 3; i++) {

            String name = "";

            while (name.isEmpty()) {

                System.out.println("Введите название машины №:" + i + ":");
                name = scanner.nextLine().trim();

                if (name.isEmpty()) {
                    System.out.println("Название не может быть пустым");
                }
            }
            int speed;

            while (true) {

                System.out.println("Введите скорость машины №:" + i + "(0-250)");

                if (scanner.hasNextInt()) {

                    speed = scanner.nextInt();

                    if (speed >= 0 && speed <= 250) {
                        scanner.nextLine();
                        break;
                    } else {
                        System.out.println("Неправильная скорость");
                    }
                } else {
                    System.out.println("Введите целое число для скорости");
                    scanner.next();
                }
            }

            Car newCar = new Car(name, speed);
            currentRace.checkNewLead(newCar);
        }

        System.out.println("\nСамая быстрая машина: " + currentRace.leadRacer);
        scanner.close();

    }

}

class Car {

    String name;
    int speed;

    Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

}

class Race {

    String leadRacer = "";
    int leadGap = 0;

    public void checkNewLead(Car car) {

        int distance = 24 * car.speed;

        if (distance > leadGap) {
            leadRacer = car.name;
            leadGap = distance;
        }
    }
}


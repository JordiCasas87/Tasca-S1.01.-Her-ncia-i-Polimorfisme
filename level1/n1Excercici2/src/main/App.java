package main;

import model.Car;

public class App {

	public static void main(String[] args) {

       /* Answer:
        Static attributes belong to the class, not the object, so they are not set in the constructor.
        The non-static attribute 'potency' is final: if not initialized in the class, it must be set once in the constructor.
        If 'potency' is already initialized in the class, it cannot be included in the constructor because it is final.
        */

        Car car1 = new Car(145);
		Car car2 = new Car(300);

        System.out.println();
		System.out.println(car1.toString());

        car1.accelerate();

        Car.brake();

        Car.setModel("DoraeSpeed");
		System.out.println();

        System.out.println(car1.toString());
		System.out.println(car2.toString());

	}
}

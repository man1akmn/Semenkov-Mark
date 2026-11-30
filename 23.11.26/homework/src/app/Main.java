package app;

import animals.Animal;
import animals.Cat;
import animals.Dog;

public class Main {
	public static void main(String[] args) {
		Animal[] animals = {
			new Animal("animal", 45),
			new Dog("Бобик", 70),
			new Cat("Кися")
		};

		for (Animal animal : animals) {
			animal.printInfo();
			animal.makeSound();

			int games = 0;

			while (animal.play()) {
				games++;
			}

			animal.feed(25);
			animal.rest();

			System.out.println(animal.getName() + ": " + games);
			animal.printInfo();

			System.out.println("------------------------");
		}

		//1
		System.out.println("Test 1:");

		Animal an = animals[1];
		an.feed(500);
		System.out.println(an.getEnergy());

		//2
		System.out.println("Test 2:");

		an.feed(-1);
		System.out.println(an.getEnergy());

		an.feed(0);
		System.out.println(an.getEnergy());

		//3
		System.out.println("Test 3:");

		Dog dog = new Dog("Шарик", 20);

		System.out.println(dog.play());
		System.out.println(dog.getEnergy());

		System.out.println(dog.play());
		System.out.println(dog.getEnergy());

		//4
		System.out.println("Test 4:");

		Dog d1 = new Dog("Рекс", 40);
		Dog d2 = new Dog("Чарли", 80);

		d1.play();

		System.out.println(d1.getEnergy());
		System.out.println(d2.getEnergy());

	}
}
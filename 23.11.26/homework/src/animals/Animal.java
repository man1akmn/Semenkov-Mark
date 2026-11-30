package animals;

public class Animal {

	private String name;
	private int energy;


	public Animal(String name, int energy) {
		this.name = name;
		this.energy = energy;
	}

	public Animal(String name) {
		this(name, 50);
	}

	public String getName() {
		return name;
	}

	public int getEnergy() {
		return energy;
	}

	public void feed(int amount) {
		int ost = 100 - energy;
		if (amount > 0) {
			if (amount > ost) {
				energy += ost;
			} else {
				energy += amount;
			}
		}
	}

	public void rest() {
		int ost = 100 - energy;
		if (ost >= 10) {
			energy += 10;
		} else {
			energy += ost;
		}
	}

	public void makeSound() {
		System.out.println("Животное издаёт звук");
	}

	public void printInfo() {
		System.out.println("Имя: " + name);
		System.out.println("Энергия: " + energy);
	}

	protected boolean spendEnergy(int amount) {
		if (amount > 0 && energy >= amount) {
			energy -= amount;
			return true;
		} else {
			return false;
		}
	}

	public boolean play() {
		return spendEnergy(10);
	}
}
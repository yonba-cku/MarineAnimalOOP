/**
 * Jipreh Owns this Shits
 */

import java.util.Random;

public class Ability {
	
	Random random = new Random();
	
	String myAnimal = "";
	int encounter = 0, min = 0, max = 3;
	int damage;
	
	Ability(){
		
	}
		
	void hunt() {
		System.out.println(" is hunting");
	}
		
	int attack(int damage) {
		return damage;
	}
	
	int defend(int damage) {
		return damage;
	}
	
	void approach() {
		System.out.print("Approaching");
		for(int i = 0; i < 3; i++) {
			System.out.print(".");
			try {
				Thread.sleep(800);
			}catch (Exception e) {}
		}
		System.out.println();
	}
	
	void swim() {
		System.out.println(" is swimming around");
	}
	
	void idle() {
		System.out.print("Waiting for your next action\t");
	}
	
	void mate() {
		System.out.println(" is mating");
	}


}

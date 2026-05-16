/**
 * Jipreh Owns this Shits
 */

import java.util.Random;
import java.util.Scanner;

public class Main {

	//objects
	static Adventure goAdv = new Adventure("Generic", "Generic", 0, 0);
	static Status stats = new Status();
	static Random rand = new Random();
	static Scanner input = new Scanner(System.in);
	
	//variables
	static int trigger=0;
	static int damage;
	static int foeCurrentHealth, myCurrentHealth;
	static String interaction;
	
	public static void main(String[] args) {
		try {
			System.out.println("Program has started");
			gameplay();
		}catch(Exception e){ //error catcher
			System.out.println("System Error");
			System.gc(); //garbage collector
			trigger--;
			gameplay();
		}
		
	}
	
	//Inheritance
	//Abstraction
	//Encapsulation
	//Polymorphism
	
	static void gameplay() {
		System.out.println();
		for( ; trigger < 1; trigger++) //this line is used to avoid redundancy getting animal in case of error
			goAdv.generateMyAnimal(); 
		idle();
		stats.idle();
		interaction = input.next();
		if(interaction.equals("1")) { // hunt
			goAdv.huntAdv(); //after hunt, it will return here
			gameplay();
		}
		else if(interaction.equals("2")) { // swim
			goAdv.swimAdv();
			gameplay();
		}
		else if(interaction.equals("3")) //mate
			goAdv.mateAdv();
		else if(interaction.equals("4")) {//display info
			goAdv.displayMyInfo();
			gameplay();
			}
		else {
			System.out.println("Invalid Input");
			idle();
			interaction = input.next();
		}
		endGame();
	}
	
	static void idle() {
		System.out.print("Idling");
		stats.loading();
		System.out.println("\n/////////////////////////////////////////");
		System.out.println("//	1 - Hunt      2 - Swim         //");
		System.out.println("//	3 - Mate      4 - DisplayInfo  //");
		System.out.println("/////////////////////////////////////////");
		
	}
	
	static void endGame() {
		trigger--;
		System.out.println("\nGame Over");
		System.gc(); //garbage collector
	}
	
	//destructor-like in java
		protected void finalize() {
			System.out.println("Destructor (finalize): " + goAdv.generatedAnimal + " is being destroyed.");
			System.out.println("Destructor (finalize): " + goAdv.speed + " is being destroyed.");
			System.out.println("Destructor (finalize): " + goAdv.health + " is being destroyed.");
			System.out.println("Destructor (finalize): " + goAdv.generatedColor + " is being destroyed.");
		}
}

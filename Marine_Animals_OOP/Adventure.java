/**
 * Jipreh Owns this Shits
 */

import java.util.Random;
//import java.util.Scanner;

public class Adventure extends MarineWildLifeGenerator {
	
	//objects
	MarineWildLifeGenerator wildlife = MarineWildLifeGenerator();
	Ability ability = new Ability();
	Random rand = new Random();
	
	//variables
	private int encounter = 0, state = 0;
	int damage, hp;
	int foeCurrentHealth, myCurrentHealth, myTagID, foeTagID;
	String interaction;

	MarineWildLifeGenerator MarineWildLifeGenerator() {
		return wildlife;
	}

	Adventure(String c, String a, int s, int h) {
		super(c, a, s, h);
	}
	
	void huntAdv() {
		this.displayMyAnimalColorName();
		stats.hunt();
		stats.loading();
		this.approach();
		System.out.print("It's a ");
		displayFoeAnimalColorName();
		System.out.println();
		idle();
		interaction = input.next();
		if(interaction.equalsIgnoreCase("a")) {
			battle();
		}else if(interaction.equalsIgnoreCase("s")) {
			System.out.println("You fled the battle!");
			stats.idle();
		}else {
			System.out.println("\nInvalid Input! Continuing the hunt...");
			huntAdv();
		}
	}
	
	void mateAdv() {
		if(stats.getMyHealth() < 5) {
			System.out.println("\nYour animal is too weak to mate!");
			stats.idle();
			return;
		}
		stats.mate();
	}

	void swimAdv() {
		this.displayMyAnimalColorName();
		stats.swim();
		stats.loading();
		switch (encounter) { //encounter 
		case 1: // appearance of foe to fight
			System.out.println("\nUnexpected approach!!");
				//ability.approach(); //this will call the approach method from ability
				this.approach(); //this will call the local approach method
				System.out.print("\nFoe Animal:\t");
				this.displayFoeAnimalColorName();
				System.out.print("\nHP:\t");
				this.displayFoeHealth();
				System.out.print("\nSpeed:\t");
				this.displayFoeSpeed();
				battle();
			break;
		case 2: // Stranger Fish on sight;
			System.out.print("\nStranger fish on sight\nDo you want to approach? (Y/N)\t");
			interaction = input.next();
			if (interaction.equalsIgnoreCase("y")) {
				this.generateFoeAnimal();
				System.out.print("\nIt's a " + this.generatedAnimal);
				this.displayFoeAnimalColorName();
				System.out.print("\nHP:\t");
				this.displayFoeHealth();
				battle();
			} else {
				encounter = rand.nextInt(3) + 1; //this is to ensure to have random encounter instead of looping
				swimAdv();
			}
			break;
		case 3: // stranger fish mate
			stats.mate();
			break;
		default:
			encounter = rand.nextInt(3) + 1; //this is to ensure to have random encounter instead of looping
			swimAdv();
			//break;
		}
	}
	
	void battle() {
		int min = 0, max = 3; //min-max basis of damage
		for( ;state<1; state++) { //this is to prevent HP returning to original state
			myCurrentHealth = stats.getMyHealth(); //set my current health from generation
			foeCurrentHealth = stats.getFoeHealth(); //set foe current health form generation
			System.out.println("\n\nBattle Start!");
		}
		do {	//loop starts here 
			damage = ( int ) ( Math.random() * ( max - min + 1 ));
			System.out.println("");
			if( stats.getMySpeed() < stats.getFoeSpeed() ) { //this condition decides the foe will attack first if the foe is faster
				myCurrentHealth = afterYou(myCurrentHealth);
				foeCurrentHealth = meFirst(foeCurrentHealth);
			}else if( stats.getMySpeed() > stats.getFoeSpeed()) { //this condition decides I attack first if I am faster
				foeCurrentHealth = meFirst(foeCurrentHealth);
				myCurrentHealth = afterYou(myCurrentHealth);
			}else if( stats.getMySpeed() == stats.getFoeSpeed() ) {
				if( stats.getMyHealth() > stats.getFoeHealth() ) {
					myCurrentHealth = afterYou(myCurrentHealth);
					foeCurrentHealth = meFirst(foeCurrentHealth);
				}else {
					foeCurrentHealth = meFirst(foeCurrentHealth);
					myCurrentHealth = afterYou(myCurrentHealth);
				}
			}
			if(myCurrentHealth >= 0 && foeCurrentHealth >= 0) {
				idle(); // local idle method
				interaction = input.next();
				if(interaction.equalsIgnoreCase("a")) {
					System.out.println("\nContinuing the battle...");
				}else if(interaction.equalsIgnoreCase("s")) {
					System.out.println("You fled the battle!");
					break;
				}else {
					System.out.println("\nInvalid Input! Continuing the battle...");
				}
			}else {
				state--;
				System.out.println("Battle has ended!");
				if(myCurrentHealth <= 0) {
					System.out.println("\nYour " + stats.getMyAnimalColor() + " " + stats.getMyAnimalName() + " has been defeated!");
					endGame();
				}else if(foeCurrentHealth <= 0) {
					System.out.println("\nYou have defeated the " + stats.getFoeAnimalColor() + " " + stats.getFoeAnimalName() + "!");
					idle();
				}
			}
		}while(myCurrentHealth > 0 && foeCurrentHealth > 0); //this logic will ensure us that it is looping if either of the animal is alive
	}
	
	int meFirst(int foeCurrentHealth) {
		System.out.println( stats.getMyAnimalColor() + " " + stats.getMyAnimalName() + " is attacking!");
		System.out.println(foeCurrentHealth + " | " + stats.getFoeAnimalColor() + " " + stats.getFoeAnimalName() );
			return stats.attack(foeCurrentHealth - damage); //this will calculate foeHealth after damage
	}
	
	int afterYou(int myCurrentHealth) {
		System.out.println("The " + stats.getFoeAnimalColor() + " " + stats.getFoeAnimalName() + " is attacking!");
		System.out.println(myCurrentHealth + " | " + stats.getMyAnimalColor() + " " + stats.getMyAnimalName() );
			return stats.defend(myCurrentHealth - damage); //this will calculate damage 
	}
	
	public void displayMyInfo() {
		System.out.println("\nMy Animal Info:");
		System.out.print("Animal:\t");
		stats.displayMyAnimalColorName();
		System.out.print("\nHP:\t");
		stats.displayMyHealth();
		System.out.print("\nSpeed:\t");
		stats.displayMySpeed();
		System.out.print("\nTag ID:\t");
		myTagID = stats.animalTag(id);
	}
	public void displayFoeInfo() {
		System.out.println("\nFoe Animal Info:");
		System.out.print("Animal:\t");
		stats.displayFoeAnimalColorName();
		System.out.print("\nHP:\t");
		stats.displayFoeHealth();
		System.out.print("\nSpeed:\t");
		stats.displayFoeSpeed();
		System.out.print("\nTag ID:\t");
		foeTagID = stats.animalTag(id);
		
	}
	
	public void endGame() {
		System.out.println("\nGame Over");
		System.gc(); //garbage collector
	}
	
	
	
	/*these blocks below are for Polymorphism 
	 *	I end up using override because I keep getting null output
	 *	it is fixable but for the sake of four pillars i must do it
	 **/
	
	@Override
	void generateFoeAnimal() {
		animalRandomizer(); // this will call animalRandomizer() to generate new animal
		stats.setFoeAnimalColor(colorRandomizer()); // this line will have us color for the animal
		stats.setFoeSpeed(speed); // this will contain the owned marine animal generated speed
		stats.setFoeHealth(health); // this will contain the owned marine animal generated health
		stats.setFoeAnimalName(generatedAnimal); //this will give us the animal
		stats.animalTag(id);
		stats.loading();
	}
	
	@Override
	public void approach() {
		this.generateFoeAnimal();
	}

	@Override
	public void displayMyAnimalColorName() {
		System.out.print(stats.getMyAnimalColor() + " " + stats.getMyAnimalName());		
	}
	@Override
	public void displayFoeAnimalColorName() {
		System.out.print(stats.getFoeAnimalColor() + " " + stats.getFoeAnimalName());
	}

	@Override
	public void displayMyHealth() {
		System.out.print(stats.getMyHealth());
	}

	@Override
	public void displayFoeHealth() {
		System.out.print(stats.getFoeHealth());
	}

	@Override
	public void displayMySpeed() {
		System.out.print(stats.getMySpeed());
	}

	@Override
	public void displayFoeSpeed() {
		System.out.print(stats.getFoeSpeed());
	}
	
	@Override
	public void idle() {
		state--;
		System.out.print("Would you like to attack or swim away? (A/S)\t");
	}

}

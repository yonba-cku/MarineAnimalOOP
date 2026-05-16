/**
 * Jipreh Owns this Shits
 */

import java.util.Random; //this import the random from java utility package
import java.util.Scanner; //this import the input made by the user

public abstract class MarineWildLifeGenerator implements Detail {

	//variables
	// This is an array of animals readily available
	String[] animals = { "Small Fish", "Sardine", "Tuna", "Clam", "Orca", "Crab", "Turtle", "Mackarel",
			"Mako Shark", "Great White Shark", "Hammerhead Shark", "Krill", "Squid", "Octopus", "Grouper",
			"Penguin", "Sardines", "Dolphin", "Sea Lion", "Leopard Seal", "Swordfish", "Jellyfish" }, // this is the end list for animals
			colors = { "Red", "Blue", "Purple", "Orange", "Silver", "White", "Sky Blue", "Orange", "Gold", "Silver" }; // this is the endlist for colors
	
	int speed, health, mySpeed, myHealth, foeSpeed, foeHealth;
	String chosenNickname, generatedAnimal, generatedColor, myColor, foeColor, foeAnimal, foeCurrentAnimal;
	int checker = 0, time = 0, id = 0;
	String setNickname = "N/A";
	
	//objects
	Scanner input = new Scanner(System.in); //object for declaration of input used in this class
	Status stats = new Status();
	
	MarineWildLifeGenerator( String generatedColor, String generatedAnimal, int speed, int health) { // this constructor will generate animal
		animalRandomizer();
		generatedColor = this.generatedColor;
		generatedAnimal = this.generatedAnimal;
		speed = this.speed;
		health = this.health ;
	}

	void animalRandomizer() {

		int min, max;

		Random ranAnimal = new Random(); // we will be getting from animals array in random
		int randomIndex = ranAnimal.nextInt(animals.length); // this indexing "ranAnimal.nextInt" will ensure the index
																// is valid base from the animals array length;
		// stats calculation part starts here
		// here we will be computing the random speed health for each animal
		switch (randomIndex) { //this block gives certain animals stats
		case 0: // Small Fish
			// random health
			min = 5;
			max = 8;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start  
			// random speed
			min = 14;
			max = 20;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 1: // Sardine
			// random health
			min = 3;
			max = 11;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 1;
			max = 30;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 2: // Tuna
			// random health
			min = 9;
			max = 14;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 40;
			max = 55;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 3: // Clam
			// random health
			min = 14;
			max = 20;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 0;
			max = 3;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 4: // Orca
			// random health
			min = 25;
			max = 30;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 25;
			max = 45;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 5: // Crab
			// random health
			min = 14;
			max = 23;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 15;
			max = 20;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 6: // Turtle
			// random health
			min = 40;
			max = 50;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 13;
			max = 30;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 7: // Mackarel
			// random health
			min = 18;
			max = 26;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 14;
			max = 25;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 8: // Mako Shark
			// random health
			min = 25;
			max = 30;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 25;
			max = 45;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 9: // Great White Shark
			// random health
			min = 24;
			max = 40;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 30;
			max = 50;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 10: // Hammerhead Shark
			// random health
			min = 20;
			max = 30;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 30;
			max = 45;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 11: // Krill
			// random health
			min = 15;
			max = 20;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 20;
			max = 40;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 12: // Squid
			// random health
			min = 5;
			max = 20;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 20;
			max = 30;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 13: // Octopus
			// random health
			min = 5;
			max = 30;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 25;
			max = 30;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 14: // Grouper
			// random health
			min = 5;
			max = 12;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 4;
			max = 15;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 15: // Penguin
			// random health
			min = 20;
			max = 30;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 30;
			max = 55;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 16: // Sardines
			// random health
			min = 18;
			max = 28;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 18;
			max = 30;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 17: // Dolphin
			// random health
			min = 30;
			max = 45;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 40;
			max = 55;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 18: // Sea Lion
			// random health
			min = 20;
			max = 25;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 35;
			max = 45;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 19: // Leopard Seal
			// random health
			min = 25;
			max = 30;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 40;
			max = 45;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 20: // Swordfish
			// random health
			min = 20;
			max = 25;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 45;
			max = 55;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		case 21: // Jellyfish
			// random health
			min = 2;
			max = 5;
			health = (int) (Math.random() * (max - min + 1)) + min; // +1 is added as indexing start 0
			// random speed
			min = 1;
			max = 2;
			speed = (int) (Math.random() * (max - min + 1)) + min; // this line of calculation will get us random value
																	// from min and max
			break;
		}
		// abstraction part ends here

		generatedAnimal = animals[randomIndex]; // this will give what animal you got and store it in variable 
		
	}

	// This block will give option to name your marine animal
	void namePicker() {
		for( ; checker < 1; checker++ ) { //this block is used to reduce redundancy in output
			myColor = colorRandomizer(); // this line will have us color for the owned animal as well as it check if color is already generated
			System.out.println("\nYou got " + generatedColor +" "+ generatedAnimal + "!\n");
		}
		System.out.print("Would you like to give your animal a nickname? \n(Type: 'Y' if Yes, 'N' if No):\t");
		String ansQ = input.nextLine(); // this will get the whole line input
		
		if (ansQ.equalsIgnoreCase("y")) {
			System.out.print("Enter the nickname: \t");
			setNickname = input.nextLine();
			chosenNickname = setNickname /* " the " + generatedAnimal + "\n"*/;

		} else if (ansQ.equalsIgnoreCase("n")) {
			chosenNickname = generatedAnimal;
		} else {
			System.out.println("\nError! Invalid Input\n Please follow the instruction!\n\n");
			namePicker();
		}
	}

	// This block will randomly select color from array list
	String colorRandomizer() {
		Random randColor = new Random();
		int colorPicker = randColor.nextInt(colors.length);
		generatedColor = colors[colorPicker];
		return generatedColor;
	}

	void generateMyAnimal() {
		System.out.println("Generating Marine Animal");
		stats.loading(); //this is for loading only
		namePicker(); // this will call the namePicker function
		stats.setMyAnimalName(this.generatedAnimal);
		stats.setMySpeed(this.speed); // this will contain the owned marine animal generated speed
		stats.setMyHealth(this.health); // this will contain the owned marine animal generated health
		stats.setMyAnimalColor(this.generatedColor);
		id = stats.animalTag(id); //call animalTag from status class to create tag
		//prints out details
		System.out.println("\nMy Animal Details:\n");
		System.out.print("Animal: ");
		stats.displayMyAnimalColorName();
		System.out.println("\nNickname: " + setNickname);
		System.out.print("Health: ");
		stats.displayMyHealth();
		System.out.print("\nSpeed: ");
		stats.displayMySpeed();
		System.out.println("\nColor: " + myColor);
		System.out.println(id);
	}

	void generateFoeAnimal() {
		animalRandomizer(); // this will call animalRandomizer() to generate new animal
		stats.setFoeAnimalColor(colorRandomizer()); // this line will have us color for the animal
		stats.setFoeSpeed(this.foeSpeed); // this will contain the owned marine animal generated speed
		stats.setFoeHealth(this.foeHealth); // this will contain the owned marine animal generated health
		stats.setFoeAnimalName(generatedAnimal); //this will give us the animal
		System.out.println("\nFoe Animal:\t" + this.foeCurrentAnimal);
		System.out.println("HP:\t" + this.foeHealth);
		System.out.println("Speed:\t"+this.foeSpeed);
	}
	
}

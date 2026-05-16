/**
 * Jipreh Owns this Shits
 */

import java.util.Random;

public class Status extends Ability {
	
	//object
	//MarineWildLifeGenerator wildlife = new MarineWildLifeGenerator("","",0,0);
	Random random = new Random();
	
	//variable
	//Encapsulated
	private int myHealthStatus, foeHealthStatus ,mySpeedStatus ,foeSpeedStatus;
	private String myNameStatus, foeNameStatus, myColorStatus, foeColorStatus;
	
	
	//return values
	int animalTag(int tagID) {
		int tagContainer = tagID;
		tagID = random.nextInt(99);
		if(tagID==tagContainer) {
			animalTag(0);
		}
		return tagID;
	}
	public int getMyHealth(){
		return myHealthStatus;
	}
	public int getFoeHealth() {
		return foeHealthStatus;
	}	
	public int getMySpeed(){
		return mySpeedStatus;
	}
	public int getFoeSpeed() {
		return foeSpeedStatus;
	}
	public String getMyAnimalColor() {
		return myColorStatus;
	}
	public String getFoeAnimalColor() {
		return foeColorStatus;
	}
	public String getMyAnimalName() {
		return myNameStatus;
	}
	public String getFoeAnimalName() {
		return foeNameStatus;
	}
	//set values
	public void setMyHealth(int myHealthStatus) {
		this.myHealthStatus = myHealthStatus;
	}
	public void setFoeHealth(int foeHealthStatus) {
		this.foeHealthStatus = foeHealthStatus;
	}
	public void setMySpeed(int mySpeedStatus) {
		this.mySpeedStatus = mySpeedStatus;
	}
	public void setFoeSpeed(int foeSpeedStatus) {
		this.foeSpeedStatus = foeSpeedStatus;
	}
	public void setMyAnimalColor(String myColorStatus) {
		this.myColorStatus = myColorStatus;
	}
	public void setFoeAnimalColor(String foeColorStatus) {
		this.foeColorStatus = foeColorStatus;
	}
	public void setMyAnimalName(String myNameStatus) {
		this.myNameStatus = myNameStatus;
	}
	public void setFoeAnimalName(String foeNameStatus) {
		this.foeNameStatus = foeNameStatus;
	}
	//display will be use for visuals
	public void displayMyAnimalColorName() {
		System.out.print(myColorStatus + " " + myNameStatus);
	}
	public void displayFoeAnimalColorName() {
		System.out.print(foeColorStatus + " " + foeNameStatus);
	}
	public void displayMySpeed(){
		System.out.print(mySpeedStatus);
	}
	public void displayFoeSpeed() {
		System.out.print(foeSpeedStatus);
	}	
	public void displayMyHealth(){
		System.out.print(myHealthStatus);
	}
	public void displayFoeHealth() {
		System.out.print(foeHealthStatus);
	}	
	
	void loading() {
		for (int i = 0; i < 3; i++) { //this block is used for loading purpose only
		    System.out.print(".");
		    try {
		    	Thread.sleep(700);
		    } catch (InterruptedException e) {}
		}
	}

}

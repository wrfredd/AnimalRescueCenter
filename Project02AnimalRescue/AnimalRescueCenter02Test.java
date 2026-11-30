/**
 * 
 */

/**
 * 
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class AnimalRescueCenter02Test {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RescueCenter rescue = new RescueCenter("Safe Haven", 4);
		Animal animal1 = new Animal("rex","rat",49.95,3.5);
		Animal animal2 = new Animal("tex","dog",60,7);
		Animal animal3 = new Animal("bex","cat",49.95,9.5);
		Animal animal4 = new Animal("lex","dog",10,15);
		Animal animal5 = new Animal("fex","dog",80,8);
		rescue.addAnimal(animal1);
		rescue.addAnimal(animal2);
		rescue.addAnimal(animal3);
		rescue.addAnimal(animal4);
		rescue.addAnimal(animal5);
		System.out.print(rescue.getRescueName());
		System.out.print(rescue.getAnimalCount());
		
		System.out.printf( "\ntotal weeekly food amount : %.2f cups",rescue.calculateTotalWeeklyFood());
	    double average = rescue.calculateAverageDailyFood();
		System.out.printf( "\ntotal daily average  food amount : %.2f cups",rescue.calculateAverageDailyFood());

		
		rescue.displayAnimalResults();
		
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		try
		{
		
		
		rescue.writeAnimalsToFile(rescue.getRescueName());
	} catch (FileNotFoundException exception)
	{
		System.out.println("Error: Unable to find file ");
	}
	} // end of Main

	

} // end of  Public Class

class RescueCenter
{
	private String rescueName;
	private Animal[] animals;
	private int animalCount;
	
	public RescueCenter (String rescueName,  int maxAnimals)
	{
		this.rescueName= rescueName;
		this.animals= new Animal[maxAnimals];
				
	}
	public String getRescueName()
	{
		return rescueName;
	}
	public int getAnimalCount()
	{
		return animalCount;
	}
	/**
	 * add an animal to the rescue center 
	 * if rescue is full will notified employee what animal not enter and that rescue is
	 * at max compasity
	 * @param animal enter into animals array
	 */
	public void addAnimal(Animal animal)
	{
		if (animalCount < animals.length)
		{
			this.animals[animalCount] = animal;
			++animalCount;
		} else
		{
			System.out.printf("\n%s is full. Can not add %s\n", rescueName,animal.getName());
		}
	}
	
	/**
	 * calculated the amount of food needed for  a week at rescue center
	 * @return total weekly food amount for rescue center
	 */
	public double calculateTotalWeeklyFood()
	{
		double totalWeeklyFoodAmount = 0;
		for (int count = 0; count < animalCount; count++)
		{
			totalWeeklyFoodAmount += animals[count].calculateWeeklyFood();
		}
		
		return totalWeeklyFoodAmount;
	}
	/**
	 *  calculates the aver daily food for rescue
	 * @return  rescue center daily average food amount
	 */
	public double calculateAverageDailyFood()
	{
		double dailyTotalFoodAmount = 0;
		for (int count = 0; count < animalCount; count++)
		{
			dailyTotalFoodAmount += animals[count].getDailyFoodAmount();
		}
		double averageDailyFoodAmount= dailyTotalFoodAmount/animalCount;
		return averageDailyFoodAmount;
	}
	
	
	/**
	 * displays summary of all animals in rescue and the name of rescue ,  max compasity of rescue and current number of animals
	 */
	public void displayAnimalResults()
	{
		System.out.println("\n========== " + rescueName +" Summary ==========");
		System.out.println("Rescue Name:"+ rescueName);
		System.out.println("Maximum number of animals: " + animals.length);
		System.out.println("Current Number Of Animals: " + animalCount);
		
		
		for (int count = 0; count < animalCount; count++)
		{
			animals[count].displayAnimalAnalysis();
		}
	}
	
	public void displayAnimalsAtOrAboveAverageDailyFood(double average)
	{
		System.out.println("Animals at or above the average daily food amount:");
		for (int count = 0; count < animalCount; count++)
		{
			if (animals[count].getDailyFoodAmount() >= average)
			{

				System.out.println ( animals[count].getName()+":"+animals[count].getDailyFoodAmount()+" cups");
			} 
		} 
	}
	/**
	 * saves  rescue center animal details and food analysis report under rescue center name
	 * @param fileName
	 * @throws FileNotFoundException
	 */
	public void writeAnimalsToFile (String fileName) throws FileNotFoundException
	{
		File outputFile = new File(fileName);
		PrintWriter fileWriter = new PrintWriter(fileName);
		fileWriter.println("========== Animal Second Chance Rescue Summary ==========");
		fileWriter.println("Rescue Name:"+ rescueName);
		fileWriter.println("Maximum number of animals: " + animals.length);
		fileWriter.println("Current Number Of animals: " + animalCount+"\n");
			for (int count = 0; count < animalCount; count++)
		{
		
			fileWriter.printf("Animal Name: %s\n", animals[count].getName());
			fileWriter.printf("Species: %s\n",animals[count].getSpecies());
			fileWriter.printf("Animal Weight: %.2f lbs\n", animals[count].getWeight());
			fileWriter.printf("Weight Category: %s\n",animals[count].determineWeightCategory() );
			fileWriter.printf("Daily Food Amount: %.2f cups\n",animals[count].getDailyFoodAmount() );
			fileWriter.printf("Weekly Food Amount: %.2f cups\n",animals[count].calculateWeeklyFood() );
			fileWriter.println ("\n----------------------------------------\n");
			
		}
		fileWriter.println("========================================");
		fileWriter.println("\n========== " + rescueName + " Food Analysis ==========");
		fileWriter.println("Total number of animals: " + animalCount);
		fileWriter.printf("Total weekly food required: %.2f cups%n", calculateTotalWeeklyFood());
		fileWriter.printf("Average daily food amount: %.2f cups%n",calculateAverageDailyFood());
		fileWriter.println("Animals at or above the average daily food amount:");
			for (int count = 0; count < animalCount; count++)
			{
				if (animals[count].getDailyFoodAmount() >= calculateAverageDailyFood())
				{

					fileWriter.println ( animals[count].getName()+": "+animals[count].getDailyFoodAmount()+" cups");
				} 
			} 
		
			System.out.println("========================================\n\n");

			
		fileWriter.close();
		System.out.println("Results written to file:\n" + outputFile.getAbsolutePath());	
	}
	
	
	
}// end of RescueCenter Class
/**
 * Creates and Animal object that holds the animal's name, Species, weight and daily food amount
 */
class Animal
{
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;

	
	public Animal (String name,String species,double weight,double dailyFoodAmount)
	{
		this.name=name;
		this.species=species;
		this.weight=weight;
		this.dailyFoodAmount=dailyFoodAmount;
	}
	public String getName()
	{
		return name;
	}
	public String getSpecies()
	{
		return species;
	}
	public  double getWeight()
	{
		return weight;
	}
		
	public double getDailyFoodAmount()
	{
		return dailyFoodAmount;
	}
	/**
	 * Calculates animal weekly food Amount
	 * @return double weeklyFood Amount
	 */
	/**
	 * @return
	 */
	public double calculateWeeklyFood()
	{
		double weeklyFoodAmount = dailyFoodAmount*7;
		return weeklyFoodAmount;
	}
	/**
	 * determines what weight category animal falls in 
	 */
	
	/**
	 * @return weight category
	 */
	public  String determineWeightCategory()
	{
		String weightCategory  = "selection";
		
		// MINAMAL WEIGHT FOR WEIGHT CATEGORY
		final double MEDIUMMIN= 20;
		final double LARGEMIN = 50;
		final double XTRALARGEMIN = 100;
		
			
		if (weight < MEDIUMMIN)
		{
			weightCategory = "Small";
		} else if (weight < LARGEMIN)
		{
			weightCategory  = "Medium";
		} else if (weight < XTRALARGEMIN )
		{
			weightCategory  = "Large";
		} else
		{
			weightCategory  = "Extra Large";
		}

		return weightCategory ;

	}
	/**
	 *  Display  summary of a animal  containing the following information
	 *  name,species, weight, weight category, daily food amount, and weekly food amount 
	 */
	public void displayAnimalAnalysis()
	{
		System.out.printf("\nAnimal Name: %s\n", name);
		System.out.printf("Species: %s\n",species);
		System.out.printf("Animal Weight: %.2f lbs\n", weight);
		System.out.printf("Weight Category: %s\n",determineWeightCategory() );
		System.out.printf("Daily Food Amount: %.2f cups\n",dailyFoodAmount );
		System.out.printf("Weekly Food Amount: %.2f cups\n",calculateWeeklyFood() );
		System.out.println ("----------------------------------------");
		
	}
	
	
	
	
}// end of Animal Class
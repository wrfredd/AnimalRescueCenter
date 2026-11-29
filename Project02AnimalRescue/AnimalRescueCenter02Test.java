/**
 * 
 */

/**
 * 
 */
public class AnimalRescueCenter02Test {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RescueCenter rescueCenter = new RescueCenter("Safe Haven", 4);
		Animal animal1 = new Animal("rex","rat",49.95,3.5);
		Animal animal2 = new Animal("tex","dog",60,7);
		Animal animal3 = new Animal("bex","cat",49.95,9.5);
		Animal animal4 = new Animal("lex","dog",10,15);
		Animal animal5 = new Animal("fex","dog",80,8);
		rescueCenter.addAnimal(animal1);
		rescueCenter.addAnimal(animal2);
		rescueCenter.addAnimal(animal3);
		rescueCenter.addAnimal(animal4);
		rescueCenter.addAnimal(animal5);
		System.out.print(rescueCenter.getRescueName());
		System.out.print(rescueCenter.getAnimalCount());
		
		
	
	
		animal1.displayAnimalAnalysis();
		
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
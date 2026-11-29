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
	
		Animal animal1 = new Animal("rex","dog",49.95,3.5);
		System.out.printf ("\nanimal name: %s",animal1.getName());
		System.out.printf ("\nanimal species: %s",animal1.getSpecies());
		System.out.printf ("\nanimal weight: %.2f Pounds",animal1.getWeight());
		System.out.printf ("\nanimal Daily Food Amount :: %.2f Cups",animal1.getDailyFoodAmount());
		System.out.printf ("\nanimal Weekly Food Amount :: %.2f Cups",animal1.calculateWeeklyFood());
		System.out.printf ("\nanimal Weight Catagory :: %s",animal1.determineWeightCategory());
		
		animal1.displayAnimalAnalysis();
		
	} // end of Main
	

} // end of Class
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
		System.out.printf("Animal Weight: %.2f lbs\n", weight);
		System.out.printf("Weight Category: %s\n",determineWeightCategory() );
		System.out.printf("Daily Food Amount: %.2f cups\n",dailyFoodAmount );
		System.out.printf("Weekly Food Amount: %.2f cups\n",calculateWeeklyFood() );
		System.out.println ("----------------------------------------");
		
	}
	
			
		
	
	
}// end of Animal Class
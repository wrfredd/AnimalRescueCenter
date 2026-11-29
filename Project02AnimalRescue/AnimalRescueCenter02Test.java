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
	public double calculateWeeklyFood()
	{
		double weeklyFoodAmount = dailyFoodAmount*7;
		return weeklyFoodAmount;
	}
	/**
	 * determies what weight catagory animal falls in 
	 */
	
	public  String determineWeightCategory()
	{
		String category = "selection";
		final double small = 20;
		final double medium = 50;
		final double large = 100;
		
			
		if (weight < small)
		{
			category = "Small";
		} else if (weight < medium)
		{
			category = "Medium";
		} else if (weight <large)
		{
			category = "Large";
		} else
		{
			category = "Extra Large";
		}

		return category;

	}
	
			
		
	
	
}// end of Animal Class
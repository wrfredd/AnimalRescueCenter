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
	
		Animal animal1 = new Animal("rex","dog",50,3.5);
		System.out.printf ("\nanimal name: %s",animal1.getName());
		System.out.printf ("\nanimal species: %s",animal1.getSpecies());
		System.out.printf ("\nanimal weight: %.2f Pounds",animal1.getWeight());
		System.out.printf ("\nanimal Daily Food Amount :: %.2f Cups",animal1.getDailyFoodAmount());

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
	
	
}// end of Animal Class
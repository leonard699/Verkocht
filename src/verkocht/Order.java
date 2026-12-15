package verkocht;

public class Order {
	int ID;
	Meal meal;
	Table tisch;
	
	public Order(int ID, Meal meal, Table tisch) {
		this.ID = ID;
		this.meal = meal;
		this.tisch = tisch;
		
	}

	public Meal getMeal() {
		return this.meal;
	}
}

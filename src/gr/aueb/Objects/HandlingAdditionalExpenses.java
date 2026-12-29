package gr.aueb.Objects;

public class HandlingAdditionalExpenses extends HandlingFinancialBenefits{
	protected int clubbingExpenses;
	protected int beachBarExpenses;
	protected int travellingAbroad;

	public HandlingAdditionalExpenses(){
		super();
	}


	public HandlingAdditionalExpenses(int monthlyIncome, int superMarketExpenses, int electricityExpenses, int rentalExpenses,int clubbingExpenses, int beachBarExpenses, int travellingAbroad){
		super(monthlyIncome, superMarketExpenses, electricityExpenses, rentalExpenses);
		this.clubbingExpenses = clubbingExpenses;
		this.beachBarExpenses = beachBarExpenses;
		this.travellingAbroad = travellingAbroad;
	}

    public void setClubbingExpenses(int clubbingExpenses){
		if (clubbingExpenses < 0){
			throw new IllegalArgumentException("Cannot be negative");
		}
        this.clubbingExpenses = clubbingExpenses;
    }

    public void setBeachBarExpenses(int beachBarExpenses){
		if (beachBarExpenses < 0){
			throw new IllegalArgumentException("Cannot be negative");
		}
        this.beachBarExpenses = beachBarExpenses;
    }

    public void setTravellingAbroad(int travellingAbroad){
		if (travellingAbroad < 0){
			throw new IllegalArgumentException("Cannot be negative");
		}
        this.travellingAbroad = travellingAbroad;
    }

	public int getClubbingExpenses(){
		return clubbingExpenses;
	}

	public int getBeachBarExpenses(){
		return beachBarExpenses;
	}

	public int getTravellingAbroad(){
		return travellingAbroad;
	}

	@Override
	public void calculation() {
		super.calculation();
		gains = gains - clubbingExpenses - beachBarExpenses - travellingAbroad;
	}

	@Override
	public String toString(){
		return "Monthly income: " + getMonthlyIncome() + "\n" + "Super Market: " + getSuperMarketExpenses() + "\n" + "Electricity: " + getElectricityExpenses() + "\n" + "Rental: " + getRentalExpenses() + "\n" + "Clubbing: " + getClubbingExpenses() + "\n" + "Beach Bars: " + getBeachBarExpenses() + "\n" + "Travelling: " + getTravellingAbroad();
	}

	public void cutClubs(){
		setClubbingExpenses(0);
	}

	public void cutBeachBars(){
		setBeachBarExpenses(0);
	}

	public void cutTravelling(){
		setTravellingAbroad(0);
	}

	public void checking() {
		if (getRentalExpenses() > (getMonthlyIncome() / 2)) {
			cutClubs();
			cutBeachBars();
			cutTravelling();
		}

		else if (getRentalExpenses() == (getMonthlyIncome()/2)){
			setTravellingAbroad(100);
			cutBeachBars();
			cutClubs();
		}

		else {
			return;
		}
	}
}

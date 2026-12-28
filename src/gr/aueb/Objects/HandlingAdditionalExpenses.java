package gr.aueb.Objects;

public class HandlingAdditionalExpenses extends HandlingFinancialBenefits{
	private int clubbingExpenses;
	private int beachBarExpenses;
	private int travellingAbroad;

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
        this.clubbingExpenses = clubbingExpenses;
    }

    public void setBeachBarExpenses(int beachBarExpenses){
        this.beachBarExpenses = beachBarExpenses;
    }

    public void setTravellingAbroad(int travellingAbroad){
        this.travellingAbroad = travellingAbroad;
    }

	@Override
	public void calculation() {
		super.calculation();
		gains = gains - clubbingExpenses - beachBarExpenses - travellingAbroad;
	}
}

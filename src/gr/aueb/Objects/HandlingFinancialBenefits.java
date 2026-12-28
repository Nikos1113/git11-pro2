package gr.aueb.Objects;

public class HandlingFinancialBenefits {
    private int monthlyIncome;
    private int superMarketExpenses;
    private int electricityExpenses;
    private int rentalExpenses;
    protected int gains;

    public HandlingFinancialBenefits(){

    }

    public HandlingFinancialBenefits(int monthlyIncome, int superMarketExpenses, int electricityExpenses, int rentalExpenses){
        this.monthlyIncome = monthlyIncome;
        this.superMarketExpenses = superMarketExpenses;
        this.electricityExpenses = electricityExpenses;
        this.rentalExpenses = rentalExpenses;
    }

    public void setMonthlyIncome(int monthlyIncome){
        this.monthlyIncome = monthlyIncome;
    }

    public void setSuperMarketExpenses(int superMarketExpenses){
        this.superMarketExpenses = superMarketExpenses;
    }

    public void setElectricityExpenses(int electricityExpenses){
        this.electricityExpenses = electricityExpenses;
    }

    public void setRentalExpenses(int rentalExpenses){
        this.rentalExpenses = rentalExpenses;
    }

    public int getGains(){
        return gains;
    }

    public void calculation(){
        gains = monthlyIncome - electricityExpenses - rentalExpenses - superMarketExpenses;
    }

    public void withdraw(int balance){
        if (gains < 0){
            gains += balance;
        }
    }
}

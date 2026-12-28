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
        if (monthlyIncome < 0){
            throw new IllegalArgumentException("Cannot be negative");
        }
        this.monthlyIncome = monthlyIncome;
    }

    public void setSuperMarketExpenses(int superMarketExpenses){
        if (superMarketExpenses < 0){
            throw new IllegalArgumentException("Cannot be negative");
        }
        this.superMarketExpenses = superMarketExpenses;
    }

    public void setElectricityExpenses(int electricityExpenses){
        if (electricityExpenses < 0){
            throw new IllegalArgumentException("Cannot be negative");
        }
        this.electricityExpenses = electricityExpenses;
    }

    public void setRentalExpenses(int rentalExpenses){
        if (rentalExpenses < 0){
            throw new IllegalArgumentException("Cannot be negative");
        }
        this.rentalExpenses = rentalExpenses;
    }

    public int getGains(){
        return gains;
    }

    public int getMonthlyIncome(){
        return monthlyIncome;
    }

    public int getSuperMarketExpenses(){
        return superMarketExpenses;
    }

    public int getElectricityExpenses(){
        return electricityExpenses;
    }

    public int getRentalExpenses(){
        return rentalExpenses;
    }

    public void calculation(){
        gains = monthlyIncome - electricityExpenses - rentalExpenses - superMarketExpenses;
    }

    public void withdraw(int balance){
        if (gains < 0){
            gains += balance;
        }
    }

    public String toString(){
        return "Monthly income: " + getMonthlyIncome() + "\n" + "Super Market: " + getSuperMarketExpenses() + "\n" + "Electricity: " + getElectricityExpenses() + "\n" + "Rental: " + getRentalExpenses();
    }
}

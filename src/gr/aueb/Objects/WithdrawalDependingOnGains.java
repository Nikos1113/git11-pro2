package gr.aueb.Objects;

public class WithdrawalDependingOnGains {
    public static void main(String[] args) {
        try {
            HandlingFinancialBenefits hfb = new HandlingFinancialBenefits(1500, 500, 600, 600);
            HandlingFinancialBenefits nikosFinancials = new HandlingAdditionalExpenses();

            nikosFinancials.setMonthlyIncome(2000);
            nikosFinancials.setElectricityExpenses(300);
            nikosFinancials.setRentalExpenses(1000);
            nikosFinancials.setSuperMarketExpenses(400);
            ((HandlingAdditionalExpenses) nikosFinancials).setTravellingAbroad(300);
            ((HandlingAdditionalExpenses) nikosFinancials).setBeachBarExpenses(200);
            ((HandlingAdditionalExpenses) nikosFinancials).setClubbingExpenses(100);

            ((HandlingAdditionalExpenses) nikosFinancials).checking();
            printAttributesForNikos(nikosFinancials);
        } catch (IllegalArgumentException e){
            System.err.println(e.getMessage());
        }
    }

    public static void printAttributesForNikos(HandlingFinancialBenefits hfb){
        System.out.println(hfb.toString());
    }
}

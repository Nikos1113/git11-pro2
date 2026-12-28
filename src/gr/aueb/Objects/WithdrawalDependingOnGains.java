package gr.aueb.Objects;

public class WithdrawalDependingOnGains {
    public static void main(String[] args) {
        try {
            HandlingFinancialBenefits hfb = new HandlingFinancialBenefits(1500, 500, 600, 600);
            HandlingFinancialBenefits nikosFinancials = new HandlingAdditionalExpenses();

            nikosFinancials.setMonthlyIncome(2000);
            nikosFinancials.setElectricityExpenses(300);
            nikosFinancials.setRentalExpenses(900);
            nikosFinancials.setSuperMarketExpenses(400);

            ((HandlingAdditionalExpenses) nikosFinancials).setClubbingExpenses(150);
            ((HandlingAdditionalExpenses) nikosFinancials).setBeachBarExpenses(145);
            ((HandlingAdditionalExpenses) nikosFinancials).setTravellingAbroad(1000);

            ((HandlingAdditionalExpenses) nikosFinancials).calculation();
            System.out.println(((HandlingAdditionalExpenses) nikosFinancials).getGains());
            printAttributesForNikos(nikosFinancials);
        } catch (IllegalArgumentException e){
            System.err.println(e.getMessage());
        }
    }

    public static void printAttributesForNikos(HandlingFinancialBenefits hfb){
        System.out.println(hfb.toString());
    }
}

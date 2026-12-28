package gr.aueb.Objects;

public class WithdrawalDependingOnGains {
    public static void main(String[] args) {
        try {
            HandlingFinancialBenefits hfb = new HandlingFinancialBenefits(1500, 500, 600, 600);
            HandlingFinancialBenefits nikosFinancials = new HandlingAdditionalExpenses();

            nikosFinancials.setMonthlyIncome(2000);
            nikosFinancials.setElectricityExpenses(300);
            nikosFinancials.setRentalExpenses(1100);
            nikosFinancials.setSuperMarketExpenses(400);

            ((HandlingAdditionalExpenses) nikosFinancials).checking(nikosFinancials.getMonthlyIncome(), nikosFinancials.getRentalExpenses());
            printAttributesForNikos(nikosFinancials);
        } catch (IllegalArgumentException e){
            System.err.println(e.getMessage());
        }
    }

    public static void printAttributesForNikos(HandlingFinancialBenefits hfb){
        System.out.println(hfb.toString());
    }
}

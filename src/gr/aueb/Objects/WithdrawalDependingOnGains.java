package gr.aueb.Objects;

public class WithdrawalDependingOnGains {
    public static void main(String[] args) {
        HandlingFinancialBenefits hfb = new HandlingFinancialBenefits(1500,500,600,600);

        hfb.calculation();

        hfb.withdraw(300);
        System.out.println(hfb.getGains());
    }
}

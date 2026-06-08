//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main()
{
    double startCCBal = 5000.0;
    final double ccInterestRate = 1.17;
    double month1 = startCCBal * ccInterestRate;
    double month2 = month1 * ccInterestRate;

    System.out.println("The initial balance on the credit card is: $" + startCCBal);
    System.out.println("After 1 month with a 17% interest rate, the balance is: $" + month1);
    System.out.println("After 2 months with a 17% interest rate, the balance is: $" + month2);

}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Calculate calc = new Calculate();

        float height = 1.83F;
        float weigth = 98.3F;

        System.out.println(calc.bmiCalc( height, weigth ) );

    }
}
// **Calc BMI**
// Write a function taking weight (kg, `double`) and height (m, `double`), returning BMI as `double`.
// Return an interpretation string ("underweight", "normal", "overweight", etc) using if-else.


public class Main {
    public static double calcBMI(double kg,double height){
        double bmi = kg / (height * height) ;
        if(bmi < 18.5){
            System.out.println("underweight") ;
        } else if (bmi <= 24.9) {
            System.out.println("normal") ;

        } else
            System.out.println("overweight") ;

        return bmi ;


    }

    public static void main(String[] args){
        System.out.println(calcBMI(72.5,1.62));

    }
}

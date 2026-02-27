public class Person {

    private double height;
    private double weight;

    public Person(double height, double weight){
        this.height = height;
        this.weight = weight;
    }

    public double calculateBMI(){
        return weight / (height * height);
    }

    public String getHealthStatus(){

        double bmi = calculateBMI();

        if (bmi < 18.5){
            return "Underweight";
        }
        else if (bmi < 25){
            return "Normal";
        }
        else if (bmi < 30){
            return "Over Weight";
        }
        else{
            return "Obese";
        }
    }
}
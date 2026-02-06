public class classAverageCalculation {
    double[] scores = new double[]{};
    public double
    calculateClassAverage(double score1, double score2){
                return (score1 + score2) /2;
    }
    public double calculateClassAverage(double score1, double score2, double score3){
        return (score1 + score2 + score3) /3;
    }
   public double calculateClassAverage(double[] scores) {
        double total =0;
        for (double score : scores){
            total += score;
        }
        return total / scores.length;
   }
   public static void main(String[] args) {
        classAverageCalculation calc = new classAverageCalculation();
       System.out.println(calc.calculateClassAverage(80,90));
       System.out.println(calc.calculateClassAverage(70,85,95));

       double[] scores = {88,92,79,85};
       System.out.println(calc.calculateClassAverage(scores));

   }
}

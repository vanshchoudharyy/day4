package day4;

class AverageCalculator {

    public double calculateAverage(double... numbers) {

        if (numbers.length == 0) {
            return 0;
        }

        double sum = 0;

        for (double num : numbers) {
            sum += num;
        }

        return sum / numbers.length;
    }

    public static void main(String[] args) {
        AverageCalculator obj = new AverageCalculator();

        System.out.println("Avg (2 nums): " + obj.calculateAverage(10, 20));

        System.out.println("Avg (5 nums): " + obj.calculateAverage(10, 20, 30, 40, 50));

        double[] arr = {5, 15, 25};
        System.out.println("Avg (array): " + obj.calculateAverage(arr));
    }
}

public class AverageOfArray {
    public static void main(String[] args) {    
    int[] numbers = {10,20,30,40};  
    int sum = 0;
    int avg = 0;
    for (int i = 0; i < numbers.length; i++) {
        sum = sum + numbers[i];
    }
    avg = sum / numbers.length;
    System.out.println("The average is: " + avg);
}
}
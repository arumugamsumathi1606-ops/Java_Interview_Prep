public class LargestNumberArray {
    public static void main(String[] args) {    
    int[] numbers = {45,20,90,10,75};

int max = numbers[0];

for(int i = 1; i < numbers.length; i++)
{
    if(numbers[i] > max)
    {
        max = numbers[i];
    }
}

System.out.println(max);
}
}

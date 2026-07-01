public class SmallestNumberArray {

    public static void main(String[] args) {    
    int[] numbers = {45,20,90,10,75};

int min = numbers[0];

for(int i = 1; i < numbers.length; i++)
{
    if(numbers[i] < min)
    {
        min = numbers[i];
    }
}

System.out.println(min);
}
}

    


public class EvenOrOdd {
    public static void main(String[] args) {
        int[] number = {2,3,4,5,6,7,8,9,10};
int evenNum=0;
int oddNum=0;

for (int i=0 ; number.length>i ; i++)
{

        if(number[i] % 2 == 0)
        {
            evenNum++;
            
        }
        else
        {
            oddNum++;
        }
       
    }
     System.out.println("Even numbers are: " + evenNum);
        System.out.println("Odd numbers are: " + oddNum);
}
}


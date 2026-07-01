public class SearchElementArray {
    public static void main(String[] args) {    
    int[] numbers = {45,20,90,10,75};

int search = 20; // Element to search for

for(int i = 1; i < numbers.length; i++)
{
    if(numbers[i] == search)
    {
        System.out.println("Element found : " + search);
    }
}


}
}



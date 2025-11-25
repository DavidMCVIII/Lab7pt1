
/**
 * The ArrayMethods class contains a sample integer array and methods
 * that perform basic operations such as counting, summing, averaging,
 * and finding the maximum value and its index.
 *
 * @author David Castaneda 
 * @version v1.0
 * @since 11/25/2025
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Method using for each with counter to return number of elements
     * @return number of elements in the array 
     */
    public int count (){
        int count = 0;
        for(int value : myArray){
            count++;
        }
        return count;
    }

    /**
     * Method using for each to sum elements in myArray
     * @return sum of element values in myArray 
     */
    public int sum (){
        int accumulator = 0;
        for(int value : myArray){
            accumulator+=value;
        }
        return accumulator;
    }

    /**
     * Method using for each to average elements in myArray
     * @return average of element values in myArray 
     */
    public double average (){
        return (double)sum() / count();
    }

    /**
     * Method using for eac to find the largest number in the array
     * @return the max value in myArray 
     */
    public int findMax(){
        int max; 
        max = myArray[0];
        for(int value : myArray){
            if(value > max)
                max = value;
        }
        return max;

    }
    /**
     * Use for loop to find the max index of myArray 
     * @return the max Index 
     */
    public int findIndexOfMax(){
        int max; 
        int index = 0; //index of largest value
        max = myArray[0];
        for(int i = 0; i < myArray.length; i++){
            if(myArray[i] > max){
            max = myArray[i];
            index = i;
        }
        }
        return index;
    }
} //end ArrayMethods
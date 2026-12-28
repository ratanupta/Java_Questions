package Arrays;
import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args){
        int [] array = {10, 20, 10, 30, 20, 40};
        Arrays.sort(array);

        //approach 1
        for(int i = 0 ; i < array.length ; i++){
            boolean isDuplicate = false;
            for(int j = 0 ; j < i ; j++){
                if(array[i] == array[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(isDuplicate == false){
                System.out.print(array[i] + " ");
            }
        }

        //approach 2
        int j = 0;
        for(int i = 1 ; i < array.length ; i++){
            if(array[i] != array[j]){
                j++;
                array[j] = array[i];
            }
        }
        for (int i = 0; i < j; i++) {
            System.out.print(array[i] + " ");
        }
    }
}

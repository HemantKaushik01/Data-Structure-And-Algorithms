package basic;
public class binarySearch {
    public static void main (String[] args){
        int target = 7;
        int found = binarySearch(new int[]{1,2,3,4,5,6,7,8,9}, target);
        if(found != -1){
            System.out.println("Found at index: " + found);
        }
        else{
            System.out.println("Not Found");
        }
    }
    static int binarySearch(int[] arr, int target){
        int left =0;
        int right = arr.length-1;
        while(left<=right){
            int mid = left + (right - left)/2;
            if(arr[mid] == target){
                return mid;

            }
            else if(arr[mid]<target){
                left = mid +1;
            }
            else{
                right = mid -1;
            }

        }
        return -1;
    }
}
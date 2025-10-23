package sorting;

public class BubbleSort {
    public static void bubbleSort(int arr[]){
      for(int i=0; i<arr.length;i++) {
          for(int j=1;j<arr.length-i;j++){
              if(arr[j-1]>arr[j])
              {
                  int temp =arr[j];
                  arr[j]=arr[j-1];
                  arr[j-1]=temp;

              }
          }

      }
    }
    public static void printSortedArray(int arr[]){ //method to print the sorted array
     for(int i =0; i<arr.length;i++)
     {
         System.out.print(arr[i]+" ");
     }

    }

    public static void main(String args[])
    {
        int arr[]= {4,2,1,7,9};
        bubbleSort(arr); //calling the method to sort the array
        printSortedArray(arr); // calling the method to print the sorted array
    }


}

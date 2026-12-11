class Solution{

   int getMinIndex(int[] arr , int current){
        
          int minIndex = current; 

          for(int i = current + 1; i < arr.length; i++){
               if(arr[i] < arr[minIndex]){
                   minIndex = i; 
               }
          }

          return minIndex;
   }

   private void swap(int[] arr , int a , int b){
        int temp = arr[a]; 
        arr[a] = arr[b]; 
        arr[b] = temp; 
   }

     void selectionSort(int[] arr){
     
       for(int i = 0; i < arr.length - 1; i++){
         
           int minIndex = getMinIndex(arr , i); 
           swap(arr , i , minIndex);
       }
   }

   void display(int[] arr){

     System.out.println();

     for(int data : arr){
       System.out.print(data + " ");
     }

     System.out.println(); 
   }
}

public class Main {
    public static void main(String[] args) {
      
      int[] arr = {9, 7, 3, 1, 6};

      Solution obj = new Solution(); 

      obj.display(arr); 

      obj.selectionSort(arr); 

      obj.display(arr); 

    }
}

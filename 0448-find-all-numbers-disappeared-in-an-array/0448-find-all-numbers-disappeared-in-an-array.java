class Solution {
    public List<Integer> findDisappearedNumbers(int[] arr)  {
           List<Integer> ans = new ArrayList<>();
           int n=arr.length;
           int i=0;
           while(i<n){
               int rigthidx =arr[i]-1;
               if(arr[i]==i+1 || arr[rigthidx]==arr[i]) i++;
               else swap(arr,i,rigthidx);
           }
           for ( i = 0; i <n ; i++) {
               if(arr[i]!=i+1) ans.add(i+1);
           }
   return ans; 
       }
   public static void swap(int arr[],int i, int idx){
           int temp=arr[i];
           arr[i]=arr[idx];
           arr[idx]=temp;
   }
    }

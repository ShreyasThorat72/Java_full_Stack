class max_in_array
{
    public static void main(String[] args) {
        
        int arr[]={2,3,8,4,1};

        int temp=arr[0];
     
        for(int i=0;i<=arr.length-1;i++)
        {

        
        if(arr[i]>temp)
        {
         temp=arr[i];
         
        }
       
  
    }
         System.out.println(temp);
}
}

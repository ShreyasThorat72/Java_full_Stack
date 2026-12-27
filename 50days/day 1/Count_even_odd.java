class Count_even_odd
{
    public static void main(String[] args) {
        
        int arr[]={2,3,6,7,4,9,5};
        int even=0;
        int odd=0;
        for(int i=0;i<=arr.length-1;i++)
        {
            if(arr[i]%2==0)
            {
                even++;
            }

            else{
                odd++;
            }
        }
        System.out.println(even);
        System.out.println(odd);
    }
}
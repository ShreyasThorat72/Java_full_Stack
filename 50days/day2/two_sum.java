class two_sum
{
    public static void main(String[] args) {
        
        int arr[]={4,7,11,2,13};
        int target=9;
        for(int i=0;i<=arr.length-1;i++)
        {
           int  temp=arr[i];
            for(int j=0;j<=arr.length-1;j++)
            {
                if(temp+arr[j]==target)
                {
                    System.out.println(i+","+j);
                    return ;
                }
            }

        }
    }
}
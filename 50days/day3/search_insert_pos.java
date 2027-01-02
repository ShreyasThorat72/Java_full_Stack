

class search_insert_pos
{
    
    public static void main(String[] args) {
        
    
    int arr[]={1,3,5,6};
    int target=7;

    
    for(int i=0; i<arr.length ;i++)
    {
     if(arr[i]==target)
     {
        System.out.println(i);
        return ;
     }
     else if(target<arr.length-1&&target>arr[i]&&target<arr[i+1])
     {
        System.out.println(i+1);
        return ;
     }
     
    }

    if(target>arr.length-1)
    {
        System.out.println(arr.length);
    }
    }
}
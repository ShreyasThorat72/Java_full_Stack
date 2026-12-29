class reverse_integer
{
    public static void main(String args[])
    {
     int num=3452;
     int digits;

     int reversed=0;

     while(num!=0)
     {
        digits=num%10;
        num=num/10;
        reversed=reversed*10 + digits;
     }

    System.out.println(reversed);

    }
    
}
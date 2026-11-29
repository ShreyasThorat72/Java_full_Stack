class Nested_while_loop
{
    public static void main(String[] args) {
        
        int a=1;

        while(a<6)
        {
            
            int b=3;
        
            while(b<8)
            {
                
                System.out.print(b);
                b++;
            }
           System.out.println(a);
            a++;
        }
    }
}
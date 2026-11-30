// print avg of three numbers by creating class"Average" and method to calculate & print avg

class Average
{
    float avgg(int a,int b)
    {
      float ans=(a+b)/2;
      return ans;
    }
}

class avg
{
    public static void main(String[] args) {
        
        int a=5;
        int b=6;

        Average av=new Average();
        float ans=av.avgg(a, b);
        System.out.println(ans);

       
    }
}
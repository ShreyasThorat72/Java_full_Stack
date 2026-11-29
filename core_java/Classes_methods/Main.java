class calculator
{
     int add(int n1, int n2)
     {
      int result=n1+n2;
      System.out.println(result);
      return result;
     }
}

class Main
{
    public static void main(String[] args) {
        
        int n1=5;
        int n2=4;

        calculator c =new calculator();
        c.add(n1,n2);
    }
}
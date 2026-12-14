class addition
{
    int add(int a,int b)
    {
        return a+b;
    }
    double add(double a,double b)
    {
        return a+b;
    }
}
class method_overloading
{
    public static void main(String[] args) {
        addition a=new addition();
        System.out.println(a.add(4, 6));
        System.out.println(a.add(3.5, 4));
    }
}
class A
{
    void Shreyas()
    {
        System.out.println("my name is shreyas");
    }
    class b
    {
        void roll()
        {
            System.out.println("my roll no is 2417002");
        }
    }
}

class Inner_class
{
    public static void main(String args[])
    {
     
     A obj=new A();
     obj.Shreyas();

     A.b obj1= obj.new b();
     obj1.roll();
    }
}
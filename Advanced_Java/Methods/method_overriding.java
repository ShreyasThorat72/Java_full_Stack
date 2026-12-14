class dog
{
    void dance()
    {
        System.out.println("dog dances");
    }
}
class cat extends dog
{
   @Override void dance()
   {
    System.out.println("cat dances not the dog");
   }
}

class method_overriding
{
    public static void main(String[] args) {
        cat c=new cat();
        c.dance();

    }
}
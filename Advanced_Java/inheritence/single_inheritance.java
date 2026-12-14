class dog
{
    void bark()
    {
        System.out.println("dog barks");
    }
}
class cat extends dog
{
  void eat()
  {
    System.out.println("cat eats fish");
  }
}

class single_inheritance
{
    public static void main(String[] args) {
        cat a=new cat();
        a.bark();
        a.eat();

    }
}
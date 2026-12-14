interface bark
{
    void bark();
}
interface eat
{
    void eat();
}

class dog implements bark,eat 

{
    public void bark()
    {
        System.out.println("dog barks");
    }

    public void eat()
    {
        System.out.println("dog eats veg");
    }
}
class multiple_inheritence
{
    public static void main(String[] args) {
        dog obj=new dog();
        obj.bark();
        obj.eat();
    }
}
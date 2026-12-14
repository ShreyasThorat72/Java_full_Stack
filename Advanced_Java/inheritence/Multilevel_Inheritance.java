class dog
{
    void barks()
    {
        System.out.println("dog barks");
    }
}
class cat extends dog
{
 void Eat()
 {
    System.out.println("eats fish");
 }
}
class human extends cat
{
    void live()
    {
        System.out.println("human lives ");
    }
}
class Multilevel_Inheritance
{
    public static void main(String[] args) {
        human h=new human();
        h.barks();
        h.live();
        h.Eat();
    }
}
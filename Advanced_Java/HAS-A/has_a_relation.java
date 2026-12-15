class battery
{
    void supplypower()
    {
        System.out.println("battery is supplying power");
    }
}
class Smartphone
{
    private final battery b=new battery();
    
    void poweron()
    {
        b.supplypower();
        System.out.println("smatrphone turned on ");
    }
}


class has_a_relation
{
    public static void main(String[] args) {
        Smartphone s=new Smartphone();
        s.poweron();
    }
}
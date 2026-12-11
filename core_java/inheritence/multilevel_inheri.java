
class Car
{
    void vehical()
    {
         System.out.println("hii");
    }

}
class Maruti extends Car{
    void brand()
    {
        String brand_name="toyota";
        System.out.println(brand_name);

    }
}
class Maruti_800 extends Maruti{
    void speed()
    {
        System.out.println("kkkk22");
    }
}
class multilevel_inheri
{
    public static void main(String[] args) {
        
        Maruti_800 m=new Maruti_800();

        m.vehical();
        m.brand();
        m.speed();
    }
}
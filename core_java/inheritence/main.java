class employee
{
    int salary=13000;
}
class Programmer extends employee
{
   int bonus=5000;
}

class main
{
    public static void main(String args[])
    {
        Programmer p=new Programmer();
        System.out.println(p.salary);
        System.out.println(p.bonus);
    }
}
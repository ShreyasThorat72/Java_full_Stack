class teacher
{
    String name;
    int age;

     teacher(String name, int age)
     {
      this.name=name;
      this.age=age;
     }
}
class parametrized_const
{
    public static void main(String[] args) {
        
        teacher t=new teacher("divya",30);
        System.out.println(t.name);
        System.out.println(t.age);

    }
}
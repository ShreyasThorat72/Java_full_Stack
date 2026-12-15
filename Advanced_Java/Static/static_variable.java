class animal
{
    static String name="Shreyas";
    String company;

    animal(String company)
    {
     this.company=company;
    }

    void print()
    {
        System.out.println(company+""+name);
    }
}


class static_variable
{
    public static void main(String[] args) {
       animal a=new animal("tcs");
       
       a.print(); 
    }
}
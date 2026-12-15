class patient
{
    String name;
    patient(String name)
    {
        this.name=name;
    }

}
class doctor
{
    void treat(patient p)
   {
    System.out.println("doctor is treating "+p.name);
   }    

}

class associationn
{
    public static void main(String[] args) {
        doctor d=new doctor();
        patient p=new patient("Shreyas");
        d.treat(p);
    }
}
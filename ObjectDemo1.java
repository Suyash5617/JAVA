class Marvellous
 {
    public int i,j;

    public Marvellous()
    {
        System.out.println("Marvellous Constructor");
    }
    protected void finalize()
    {
        System.out.println("Inside finalize method");
    }
 }

 
 class ObjectDemo
 {
    public static void main(String[] args) 
    {
        Marvellous obj = new Marvellous();     // finalize method
        System.out.println(obj.hashCode());    // HashCode
        obj = null;
        System.gc();

    }
 }
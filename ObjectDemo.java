/*
 * getClass()
 * hashCode()
 * equal()
 * clone()
 * finalize()
 */

 class Marvellous
 {}

 // class ObjectDemo extends object
 class ObjectDemo
 {
    public static void main(String[] args) 
    {
        Object obj = new Marvellous();     // upcasting
        System.out.println(obj.getClass().getName());
    }
 }
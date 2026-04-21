class A{
    void m1()
{
    System.out.println("Java");
}
}
class B extends A{
{
    System.out.println("Program");
}
}
class C extends A{

    void m3()
{
    System.out.println( "C");
}
}
class Add{
    public static void main (string[] args)
{
 C b1=new C();
 b1.m1();
 B b2=new B();
 b2.m1();
}
}
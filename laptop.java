class a extends Thread{
    public void run()
    {
       for(int i=1;i<=100;i++)
    {
    System.out.println("jump in");
}
    }
}

class b extends Thread 
{
    public void run()
    {
      for(int i=1;i<=100;i++)
    {
    System.out.println("jump out");
}
    }
}

public class laptop {  
    public static void main(String[] args)  {
         a obj1 = new a();
         b obj2 = new b();
        obj1.start();
        obj2.start();
        }
    }

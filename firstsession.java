public class firstsession{

    int number=120;
   
    static void method1(){
        System.out.println("Hello Method1");
    }
    public static void main(String[] args){
        System.out.println("Hello World");
        method1();
    }
    
     static{
        System.out.println("Hii I am static block");
    }
    static{
        
        System.out.println("Hiii I am too static block ");
    }
    static void method3(int b){
        b++;
        System.out.println(b);
    }
  
}
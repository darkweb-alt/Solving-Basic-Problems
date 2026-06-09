// // // // // public class testthegenerics{
// // // // //     public static void main(String[] args){
        
// // // // //     }
// // // // // }
// // // // class Pair{
// // // //     Object x;
// // // //     Object y;
// // // // }
// // // // class Test{
// // // //     public static void main(String[] args) {
// // // //         Pair p=new Pair();
// // // //         p.x=10;
// // // //         p.y="Hello boss";
// // // //         // System.out.println();
// // // //         String newthing=(String)p.x;
// // // //         System.out.println(newthing);
// // // //     }

// // // // }
// // // // Now I will create a method that will work for all the data types:
// // // class A{
// // // public static void printvalue(int a){
// // //     System.out.println(a);
// // // }

// // //     public static void main(String[] args) {
// // //         int value=12;
// // //         String name="Pitambar";
// // //         printvalue(value);
// // //         printvalue(name);
// // //     }
// // // }
// // // Scenario idk how many types or what kind of daattype is the array will they pass and which is repeated how many times that's it:
// // class A{
// //     public static<T> int count(T[] arr,T x){
// //         int count=0;
// //         for(T e: arr){
// //             if(e.equals(x)){
// //                 count++;
// //             }

// //         }
// //         return count;
// //     }
// //     public static void main(String[] args) {
// //         String[] arr={"Apple","Apple","apple","Banana"};
// //         System.out.println("The frequency of repition is "+ count(arr,"Apple".toLowerCase()));
// //     }
// // }
// class Student{
//     // pass;
// }
// class Engstudent extends Student{

// }
// class Main{
//     public static void main(String[] args) {
//         Student sc=new Student();
//         Engstudent engsc=new Engstudent();
//         sc=engsc;
//         System.out.println(sc);
//     }
// }
class nothing{
    public static void main(String[] args) {
        String name="pitambar";
        for(int i=0;i<name.length()-1;i++){
if(name[i]==name[name.length()-i-1]){
    
}
        }
    }
}
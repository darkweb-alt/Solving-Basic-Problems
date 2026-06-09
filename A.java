public class A{
    public static void main(String[] args) {
        int original=11212345;
        for(int i=0;i<=9;i++){
            int count=0;
            int temp=original;
            while (temp!=0) {
                if(temp%10==i){
                    count++;
                }
                temp=temp/10;     
            }
            if(count>0){
                System.out.println(i +"->"+ count);
            }
        }
    }
}
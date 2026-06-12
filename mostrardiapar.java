package para;

public class mostrardiapar {
     public static void main(String[] arg){
        int suma=0;
        for(int i=2 ; i<=30;i+=2){
             System.out.println("numero:"+i);
            suma=i+suma;
        }
         System.out.println("la suma total es;"+(suma));
    }
    
}

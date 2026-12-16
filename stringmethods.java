public class stringmethods {
    public static void main(String[] agrs){
        StringBuilder sb = new StringBuilder("my favourite food is");
        sb.insert(5,"o");
        System.out.println(sb);
        StringBuilder sb1 = new StringBuilder("my favourite food is ");
        sb1.append("dosa");
        System.out.println(sb1);
        StringBuilder sb2 = new StringBuilder("my favourite food is");
        sb2.delete(2,6);
        System.out.println(sb2);
        StringBuilder sb3 = new StringBuilder("my favourite food is");
        sb3.deleteCharAt(7);
        System.out.println(sb3);
        StringBuilder sb4 = new StringBuilder("my favourite food is");
        sb4.replace(14,20,"briyani");
        System.out.println(sb4);
        StringBuilder sb5 = new StringBuilder("friedrice");
        sb5.length();
        System.out.println(sb5);
        
    }
}



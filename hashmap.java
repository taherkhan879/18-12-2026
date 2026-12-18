
import java.util.HashMap;
class Main {
    public static void main(String[] args) {
        HashMap<Integer,String> hm=new HashMap<>();
        hm.put(18,"Taher");
        hm.put(34,"Khan");
        hm.put(18,"AA");
         hm.put(19,"BB");
        hm.put(20,"CC");
        hm.put(22,"DD");
       
              System.out.println(hm);
        System.out.println(hm.size());
        System.out.println(hm.get(22));
        System.out.println(hm.remove(22));
        System.out.println(hm.values());
         System.out.println(hm.keySet());
          System.out.println(hm.entrySet());
        System.out.println(hm);
    }
}

import java.util.*;

public class Mahasiswa {
    static void main(String[] args) {
        //List<String> dataList = new ArrayList<>();
        //dataList.add("joko");
        //dataList.add("budi");
        //dataList.add("andre");
        //dataList.add("sulis");

        //dataList.remove("budi");

       // System.out.println("data list :"+ dataList);
        //Set<String> dataSet1 = new HashSet<>();
        //dataSet1.add("joko");
        //dataSet1.add("budi");
       // dataSet1.add("andre");
       // dataSet1.add("sulis");
      //  System.out.println("data set1:"+dataSet1);
        Map<String,Integer>StokBuah = new HashMap<>();
        StokBuah.put("apel",50);
        StokBuah.put("mangga",150);
        System.out.println("stok mangga"+ StokBuah.get("mangga"));
        System.out.println("stok apel"+ StokBuah.get("apel"));
    }


}

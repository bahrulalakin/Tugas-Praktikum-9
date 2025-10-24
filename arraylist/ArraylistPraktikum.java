import java.util.ArrayList;

public class ArraylistPraktikum {
        public static void main(String[] args) {
            ArrayList arr = new ArrayList();
            arr.add("email");
            arr.add("Bob");
            arr.add(20);
            arr.add(null);
            arr.set(2, "melisa");
            Object removedValue = arr.remove("melisa");
            System.out.println("value yang dihapus: " + removedValue);
            System.out.println(arr);

            ArrayList arrl = new ArrayList();
            arrl.add("emely");
            arrl.add("Bob");
            arrl.add("Cindy");
            System.out.println(arrl);

            System.out.println("Element yang diambil " );
            for(int i = 0; i < arrl.size(); i++){
                System.out.println(arrl.get(i) + "" );
            }
            arr.addAll(arrl);
            System.out.println(arr);


            ArrayList<Integer> nilaiMahasiswa = new ArrayList();
            nilaiMahasiswa.add (92);
            nilaiMahasiswa.add (98);
            nilaiMahasiswa.add (96);
            nilaiMahasiswa.add (95);

            System.out.println (nilaiMahasiswa);
            nilaiMahasiswa.sort((o1, o2) -> 0{
            });
        }
    
}
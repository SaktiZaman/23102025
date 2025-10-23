public class array {
    public static void main(String[] args) {
        String[] kota ={"darjo", "madura", "acceh", "malang", "banyuwangi", "boyolali", "jakarta"};
        String[] mapel ={"Bing", "Bind", "RPL", "Sejarah", "PJOK", "PKN"};
        String[] hewan ={"Anjing", "Singa", "Ikan", "ant", "kodok"};


        for(int i = 0; i<kota.length; i++){
            System.out.println(kota[i]);
        }
        
        for(int a = 0; a< mapel.length; a++){
            System.out.println((a + 1) + " " + mapel[a]);
        }

        for(int b = 0; b< hewan.length; b++){
            if (hewan[b].length() <= 4) {
                System.out.println((b + 1) + " " + hewan[b]);
            }
        }
    }
}
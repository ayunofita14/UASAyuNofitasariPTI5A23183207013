import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;

/**
 * Kelas databaseinfokalkulator berfungsi untuk membaca
 * dan menyimpan informasi kalkulator dari file teks (.txt)
 */
public class databaseinfokalkulator {

    // Menyimpan data informasi dengan urutan sesuai file
    private LinkedHashMap<String, String> infoMap = new LinkedHashMap<>();

    /**
    * Membaca file teks dengan format:
    * KEY : VALUE
    * dan menyimpannya ke dalam LinkedHashMap
    */
    public void loadData(File file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.contains(":")) {
                    String[] parts = line.split(":", 2);

                    String key = parts[0].trim();
                    String value = parts[1].trim();

                    infoMap.put(key, value);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
    * Mengembalikan seluruh informasi kalkulator
    * dalam bentuk teks yang siap ditampilkan ke dialog
    */
    public String getAllInfo() {
        if (infoMap.isEmpty()) {
            return "Informasi kalkulator belum tersedia.";
        }

        StringBuilder sb = new StringBuilder();
        for (String key : infoMap.keySet()) {
            sb.append(key.toUpperCase())
              .append(" : ")
              .append(infoMap.get(key))
              .append("\n\n");
        }
        return sb.toString();
    }
}
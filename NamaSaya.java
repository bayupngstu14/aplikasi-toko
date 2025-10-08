import javax.swing.JOptionPane;;

public class NamaSaya {
    public static void main(String[] args) {
        String namaLengkap = JOptionPane.showInputDialog("Masukkan Nama Lengkap:");
        String nim = JOptionPane.showInputDialog("Masukkan NIM:");
        String kelas = "03SIFP003";
        String ruang = "Ruang V.120";

        // Menggunakan beberapa karakter tab untuk memberikan jarak
        String pesan = "Nama:\t" + namaLengkap + "\nNIM:\t" + nim + "\nKelas:\t" + kelas + "    " + ruang;

        JOptionPane.showMessageDialog(null, pesan);
    }

    @Override
    public String toString() {
        return "NamaSaya []";
    }
}
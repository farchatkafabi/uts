import java.util.Scanner;

public class uts {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean adaPinjamlagi = true;

        do {
            System.out.println("=============================");
            System.out.println("     PERPUSTAKAAN UISI       ");
            System.out.println("=============================");

            System.out.print("nama peminjam:");
            String namaPeminjam = input.nextLine();

            System.out.print("status peminjam (mahasiswa/dosen) :");
            String statuspeminjam = input.nextLine();

            for (int i = 1; i <= 2; i++) {
                System.out.print("jumlah buku:");
                int jumlahbuku = input.nextInt();
                if (jumlahbuku >= 5) {
                    System.out.println("jumlah buku maksimal 5");
                }
            }
            int lamapinjambuku = 0;
            System.out.print("lama pinjam buku (hari):");
            lamapinjambuku = input.nextInt();
            input.nextLine();

            String status = lamapinjambuku > 7 ? "denda" : "tidakdenda";
            System.out.println("status peminjam: " + status);

            System.out.print("kondisi buku (baik/rusak):");
            String kondisibuku = input.nextLine();

            int lamaterlambat = Math.max(0, lamapinjambuku - 7);
            int dendaperhari = 1000;
            int denda = lamaterlambat * dendaperhari;
            System.out.println("total denda yang harus dibayar: Rp" + denda);

            System.out.println("\nOrang yang meminjam:" +
                    "\nNama peminjam: " + namaPeminjam +
                    "\nStatus peminjam: " + statuspeminjam +
                    "\nLama pinjam buku: " + lamapinjambuku +
                    "\nKondisi buku: " + kondisibuku +
                    "\nTotal denda yang harus dibayar: Rp" + denda);

        } while (adaPinjamlagi);

    }
}

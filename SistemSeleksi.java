import java.util.Scanner;

public class SistemSeleksi {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        System.out.println("Sistem Seleksi Asisten Dosen");

        
        double strukturData, pbo, basisData, algo, rpl;

        System.out.print("Masukkan nilai Struktur Data : ");
        strukturData = ns.nextDouble();
        System.out.print("Masukkan nilai Pemrograman Berorientasi Objek : ");
        pbo = ns.nextDouble();
        System.out.print("Masukkan nilai Basis Data : ");
        basisData = ns.nextDouble();
        System.out.print("Masukkan nilai Algoritma dan Pemrograman : ");
        algo = ns.nextDouble();
        System.out.print("Masukkan nilai Rekayasa Perangkat Lunak : ");
        rpl = ns.nextDouble();

        if (strukturData < 0 || pbo < 0 || basisData < 0 || algo < 0 || rpl < 0 ||
            strukturData > 100 || pbo > 100 || basisData > 100 || algo > 100 || rpl > 100) {
            System.out.println("Error: Nilai harus berada di antara 0 hingga 100!");
            return;
        }

        
        double rataNilai = (strukturData + pbo + basisData + algo + rpl) / 5;
        double ipkSederhana = rataNilai / 25; 

        
        System.out.println("Rata-rata nilai: " + rataNilai);
        System.out.println("IPK Sederhana: " + ipkSederhana);

       
        String predikat;
        if (ipkSederhana >= 3.75) {
            predikat = "A (Sangat Baik)";
        } else if (ipkSederhana >= 3.50) {
            predikat = "AB (Baik Sekali)";
        } else if (ipkSederhana >= 3.00) {
            predikat = "B (Baik)";
        } else if (ipkSederhana >= 2.50) {
            predikat = "BC (Cukup)";
        } else {
            predikat = "C (Kurang)";
        }

        System.out.println("Predikat: " + predikat);

        if (ipkSederhana < 3.50) {
            System.out.println("Maaf, Anda belum memenuhi syarat untuk mendaftar sebagai Asisten Dosen.");
            return;
        }

       
        System.out.println("Anda memenuhi syarat untuk melanjutkan seleksi!");
        System.out.println("Pilih mata kuliah yang ingin diajukan untuk posisi Asisten Dosen:");
        System.out.println("1. Struktur Data");
        System.out.println("2. Pemrograman Berorientasi Objek");
        System.out.println("3. Basis Data");
        System.out.println("4. Algoritma dan Pemrograman");
        System.out.println("5. Rekayasa Perangkat Lunak");
        System.out.print("Masukkan pilihan (1-5): ");
        int pilihan = ns.nextInt();

        double nilaiDipilih = 0;
        String namaMK = "";

        switch (pilihan) {
            case 1:
                nilaiDipilih = strukturData;
                namaMK = "Struktur Data";
                break;
            case 2:
                nilaiDipilih = pbo;
                namaMK = "Pemrograman Berorientasi Objek";
                break;
            case 3:
                nilaiDipilih = basisData;
                namaMK = "Basis Data";
                break;
            case 4:
                nilaiDipilih = algo;
                namaMK = "Algoritma dan Pemrograman";
                break;
            case 5:
                nilaiDipilih = rpl;
                namaMK = "Rekayasa Perangkat Lunak";
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                return;
        }

       
        System.out.println(" Nilai Anda di mata kuliah " + namaMK + ": " + nilaiDipilih);

        if (nilaiDipilih >= 75) {
            System.out.println("Selamat! Anda dinyatakan eligible menjadi Asisten Dosen pada mata kuliah " + namaMK + ".");
        } else {
            System.out.println("Maaf, nilai Anda belum memenuhi syarat untuk menjadi Asisten Dosen pada mata kuliah " + namaMK + ".");
        }

        System.out.println(" Proses Seleksi Selesai ");
    }
}

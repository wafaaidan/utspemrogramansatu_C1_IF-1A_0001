import java.util.Scanner;

public class utsFile01_wafa {
    public static void main(String[] args) {
        Scanner ini = new Scanner(System.in);

        String namaPegawai;
        double gajiPokok, tunjanganTrans, tunjanganMakan;
        double gajiBersih, totalGaji;
        System.out.println("Sistem Gaji Karyawan");
        System.out.print("Masukkan Nama Pegawai: ");
        namaPegawai = ini.nextLine();

        System.out.print("Masukkan Gaji Pokok Pegawai: ");
        gajiPokok = ini.nextDouble();
        System.out.print("Masukkan Tunjangan Transport Karyawan: ");
        tunjanganTrans = ini.nextDouble();
        System.out.print("Masukkan Tunjangan Makan Karywan: ");
        tunjanganMakan = ini.nextDouble();
        
        double pajakBpjs = gajiPokok * 0.10;
        gajiBersih = gajiPokok - pajakBpjs;
        totalGaji = gajiBersih + tunjanganTrans + tunjanganMakan;

        System.out.println("=======Detail Gaji Pewagai=======");
        System.out.println("\nNama Pegawai           : " + namaPegawai);
        System.out.println("\nGaji Pokok             : " + gajiPokok);
        System.out.println("\nTunjangan Transportasi : " + tunjanganTrans);
        System.out.println("\nTunjangan Makan        : " + tunjanganMakan);
        System.out.println("---------------------------");
        System.out.println("Potongan Kesehatan     : 10%" );
        System.out.println("\nGaji Bersih Pegawai    : " + gajiBersih);
        System.out.println("\nTotal Gaji Pegawai     : " + totalGaji);

        ini.close();
    }
}

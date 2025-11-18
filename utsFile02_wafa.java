import java.util.Scanner;

public class utsFile02_wafa {
    public static void main(String[] args) {
        Scanner ini = new Scanner(System.in);
        boolean hitungLagi = true;
        String namaPegawai;
        System.out.println("Sistem Gaji Karyawan");
        System.out.print("Masukkan Nama Pegawai: ");
        namaPegawai = ini.nextLine();

        do {
        boolean sudahHitungGaji = false;
        double gajiPokok, tunjanganTrans, tunjanganMakan;
        double gajiBersih= 0.0;
        double pajakBpjs = 0.0;
        double totalGaji = 0.0;
        double gajiSetahun, pajakBpjsSetahun;

            System.out.println("Pilih Menu berikut:");
            System.out.println("1. Hitung Gaji Pokok per-Bulan Pegawai");
            System.out.println("2. Hitung Gaji Pokok per-Tahun Pegawai");
            System.out.println("3. keluar");
            int menu = ini.nextInt();

            ini.nextLine();
            
            switch (menu) {
                    case 1:
                    System.out.print("Masukkan Gaji Pokok Pegawai: ");
                    gajiPokok = ini.nextDouble();
                    System.out.print("Masukkan Tunjangan Transport Karyawan: ");
                    tunjanganTrans = ini.nextDouble();
                    System.out.print("Masukkan Tunjangan Makan Karywan: ");
                    tunjanganMakan = ini.nextDouble();
                    ini.nextLine();
                    pajakBpjs = gajiPokok * 0.10;
                    gajiBersih = gajiPokok - pajakBpjs;
                    totalGaji = gajiBersih + tunjanganTrans + tunjanganMakan;
                    sudahHitungGaji = true;
                    if (gajiPokok >=1000000) {
                        if (totalGaji > 10000000) { 
                            System.out.println("---------------------------");
                            System.out.println("Note : Pendapatan Besar");
                            System.out.println("---------------------------");
                        } else if (totalGaji >=5000000 && totalGaji < 10000000) {
                            System.out.println("---------------------------");
                            System.out.println("Note : Pendapatan Sedang");
                            System.out.println("---------------------------");
                        } else if (totalGaji < 5000000) {
                            System.out.println("---------------------------");
                            System.out.println("Note : Pendapatan Rendah");
                            System.out.println("---------------------------");
                        } else {
                            System.out.println("Apakah sudah seusai datanya?");
                        }
                            System.out.println("=======Detail Gaji Pewagai=======");
                            System.out.println("\nNama Pegawai           : " + namaPegawai);
                            System.out.println("\nGaji Pokok             : " + gajiPokok);
                            System.out.println("\nTunjangan Transportasi : " + tunjanganTrans);
                            System.out.println("\nTunjangan Makan        : " + tunjanganMakan);
                            System.out.println("---------------------------");
                            System.out.println("Potongan Kesehatan     : 10%" );
                            System.out.println("\nGaji Bersih Pegawai    : " + gajiBersih);
                            System.out.println("\nTotal Gaji Pegawai     : " + totalGaji);
                            
                        } else {
                            System.out.println("Masukkan nominal yang sesuai, coba lagi!");
                        }
                        break;
                    
                    case 2:
                        if (sudahHitungGaji = true) {
                            gajiSetahun = gajiBersih * 12;
                            pajakBpjsSetahun = pajakBpjs * 12;

                            if (totalGaji > 10000000) { 
                                System.out.println("---------------------------");
                                System.out.println("Note : Pendapatan Besar");
                                System.out.println("---------------------------");
                            } else if (totalGaji >=5000000 && totalGaji < 10000000) {
                                System.out.println("---------------------------");
                                System.out.println("Note : Pendapatan Sedang");
                                System.out.println("---------------------------");
                            } else if (totalGaji < 5000000) {
                                System.out.println("---------------------------");
                                System.out.println("Note : Pendapatan Rendah");
                                System.out.println("---------------------------");
                            } else {
                                System.out.println("Apakah sudah sesuai datanya?");
                            }
                            System.out.println("-----=======+Detail Gaji Pewagai+=======-----");
                            System.out.println("\nNama Pegawai                          : " + namaPegawai);
                            System.out.println("---------------------------------------------");
                            System.out.println("Potongan Pajak Kesehatan              : 10%" );
                            System.out.println("\nPotongan Pajak Kesehatan per-Tahun    : " + pajakBpjsSetahun);
                            System.out.println("\nGaji Bersih Pegawai                   : " + gajiBersih);
                            System.out.println("\nGaji Bersih per-Tahun                 : " + gajiSetahun);
                            
                        } else {
                            System.out.println("Perhitungan Gaji Per-bulan belum tersedia.");
                        }
                       
                        break;
                    
                    case 3:
                    System.exit(menu);
                        break;
                
                    default:
                        System.out.println("Pilihan Anda tidak valid");
                        break;
            }
            System.out.print("\nHitung Ulang? (yes/ no): ");
            String repeat = ini.nextLine();

            if (!repeat.equalsIgnoreCase("yes")) {
                hitungLagi = false;
            }
        } while (hitungLagi);
        
        ini.close();
    }
}

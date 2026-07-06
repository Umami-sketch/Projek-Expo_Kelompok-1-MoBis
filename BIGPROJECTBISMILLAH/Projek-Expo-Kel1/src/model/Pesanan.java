package model;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

@XStreamAlias("order")
public class Pesanan {

    @XStreamAsAttribute
    private String idPesanan;

    private String usernamePelanggan;
    private String namaMenu;
    private int jumlahPorsi;
    private String tanggalPengiriman;
    private String alamatPengiriman;
    private String catatanKhusus;
    private String statusPesanan;
    private String statusPembayaran;
    private double totalHarga;

    private static final String FILE_PATH = "data/pesanan.xml";

    // Constructor kosong (wajib untuk XStream)
    public Pesanan() {}

    public Pesanan(String idPesanan, String usernamePelanggan, String namaMenu, int jumlahPorsi,
                   String tanggalPengiriman, String alamatPengiriman, String catatanKhusus,
                   String statusPesanan, String statusPembayaran, double totalHarga) {
        this.idPesanan = idPesanan;
        this.usernamePelanggan = usernamePelanggan;
        this.namaMenu = namaMenu;
        this.jumlahPorsi = jumlahPorsi;
        this.tanggalPengiriman = tanggalPengiriman;
        this.alamatPengiriman = alamatPengiriman;
        this.catatanKhusus = catatanKhusus;
        this.statusPesanan = statusPesanan;
        this.statusPembayaran = statusPembayaran;
        this.totalHarga = totalHarga;
    }

    // === GETTER ===
    public String getIdPesanan() { return idPesanan; }
    public String getUsernamePelanggan() { return usernamePelanggan; }
    public String getNamaMenu() { return namaMenu; }
    public int getJumlahPorsi() { return jumlahPorsi; }
    public String getTanggalPengiriman() { return tanggalPengiriman; }
    public String getAlamatPengiriman() { return alamatPengiriman; }
    public String getCatatanKhusus() { return catatanKhusus; }
    public String getStatusPesanan() { return statusPesanan; }
    public String getStatusPembayaran() { return statusPembayaran; }
    public double getTotalHarga() { return totalHarga; }

    // === SETTER ===
    public void setIdPesanan(String idPesanan) { this.idPesanan = idPesanan; }
    public void setUsernamePelanggan(String usernamePelanggan) { this.usernamePelanggan = usernamePelanggan; }
    public void setNamaMenu(String namaMenu) { this.namaMenu = namaMenu; }
    public void setJumlahPorsi(int jumlahPorsi) { this.jumlahPorsi = jumlahPorsi; }
    public void setTanggalPengiriman(String tanggalPengiriman) { this.tanggalPengiriman = tanggalPengiriman; }
    public void setAlamatPengiriman(String alamatPengiriman) { this.alamatPengiriman = alamatPengiriman; }
    public void setCatatanKhusus(String catatanKhusus) { this.catatanKhusus = catatanKhusus; }
    public void setStatusPesanan(String statusPesanan) { this.statusPesanan = statusPesanan; }
    public void setStatusPembayaran(String statusPembayaran) { this.statusPembayaran = statusPembayaran; }
    public void setTotalHarga(double totalHarga) { this.totalHarga = totalHarga; }

    // === SIMPAN KE XML ===
    public static boolean simpanPesananBaru(Pesanan pesanan) {
        try {
            List<Pesanan> list = getAllPesanan();
            list.add(pesanan);

            XStream xstream = new XStream();
            xstream.processAnnotations(Pesanan.class);
            xstream.alias("orders", List.class);

            String xml = xstream.toXML(list);
            FileWriter writer = new FileWriter(FILE_PATH);
            writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            writer.write(xml);
            writer.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // === AMBIL SEMUA PESANAN ===
    public static List<Pesanan> getAllPesanan() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();

            XStream xstream = new XStream();
            xstream.processAnnotations(Pesanan.class);
            xstream.alias("orders", List.class);

            @SuppressWarnings("unchecked")
            List<Pesanan> list = (List<Pesanan>) xstream.fromXML(file);
            return list != null ? list : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // === AMBIL RIWAYAT BERDASARKAN USERNAME ===
    public static List<Pesanan> getRiwayatByUser(String username) {
        List<Pesanan> semua = getAllPesanan();
        List<Pesanan> hasil = new ArrayList<>();
        for (Pesanan p : semua) {
            if (p.getUsernamePelanggan().equals(username)) {
                hasil.add(p);
            }
        }
        return hasil;
    }
}
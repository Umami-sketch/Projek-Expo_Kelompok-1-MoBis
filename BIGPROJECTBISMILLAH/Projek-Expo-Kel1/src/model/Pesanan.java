package model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class Pesanan {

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

    // GETTER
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

    // SETTER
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

    // SIMPAN PESANAN
    public static boolean simpanPesananBaru(Pesanan pesanan) {
        try {
            File xmlFile = new File(FILE_PATH);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc;

            if (xmlFile.exists()) {
                doc = dBuilder.parse(xmlFile);
                doc.getDocumentElement().normalize();
            } else {
                doc = dBuilder.newDocument();
                Element rootElement = doc.createElement("orders");
                doc.appendChild(rootElement);
            }

            Element root = doc.getDocumentElement();
            Element newOrder = doc.createElement("order");
            newOrder.setAttribute("id", pesanan.idPesanan);

            tambahChild(doc, newOrder, "usernamePelanggan", pesanan.usernamePelanggan);
            tambahChild(doc, newOrder, "namaMenu", pesanan.namaMenu);
            tambahChild(doc, newOrder, "jumlahPorsi", String.valueOf(pesanan.jumlahPorsi));
            tambahChild(doc, newOrder, "tanggalPengiriman", pesanan.tanggalPengiriman);
            tambahChild(doc, newOrder, "alamatPengiriman", pesanan.alamatPengiriman);
            tambahChild(doc, newOrder, "catatanKhusus", pesanan.catatanKhusus);
            tambahChild(doc, newOrder, "statusPesanan", pesanan.statusPesanan);
            tambahChild(doc, newOrder, "statusPembayaran", pesanan.statusPembayaran);
            tambahChild(doc, newOrder, "totalHarga", String.valueOf(pesanan.totalHarga));

            root.appendChild(newOrder);

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.transform(new DOMSource(doc), new StreamResult(xmlFile));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // AMBIL SEMUA PESANAN
    public static List<Pesanan> getAllPesanan() {
        List<Pesanan> list = new ArrayList<>();
        try {
            File xmlFile = new File(FILE_PATH);
            if (!xmlFile.exists()) return list;

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("order");
            for (int i = 0; i < nList.getLength(); i++) {
                Element el = (Element) nList.item(i);
                list.add(new Pesanan(
                    el.getAttribute("id"),
                    el.getElementsByTagName("usernamePelanggan").item(0).getTextContent(),
                    el.getElementsByTagName("namaMenu").item(0).getTextContent(),
                    Integer.parseInt(el.getElementsByTagName("jumlahPorsi").item(0).getTextContent()),
                    el.getElementsByTagName("tanggalPengiriman").item(0).getTextContent(),
                    el.getElementsByTagName("alamatPengiriman").item(0).getTextContent(),
                    el.getElementsByTagName("catatanKhusus").item(0).getTextContent(),
                    el.getElementsByTagName("statusPesanan").item(0).getTextContent(),
                    el.getElementsByTagName("statusPembayaran").item(0).getTextContent(),
                    Double.parseDouble(el.getElementsByTagName("totalHarga").item(0).getTextContent())
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // AMBIL RIWAYAT BERDASARKAN USERNAME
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

    private static void tambahChild(Document doc, Element parent, String tag, String value) {
        Element child = doc.createElement(tag);
        child.appendChild(doc.createTextNode(value));
        parent.appendChild(child);
    }
}
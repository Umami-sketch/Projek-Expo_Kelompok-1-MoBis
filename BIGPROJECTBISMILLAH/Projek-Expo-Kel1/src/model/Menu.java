package model;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

@XStreamAlias("menu")
public class Menu {

    @XStreamAsAttribute
    private String id;

    private String namaMenu;
    private String deskripsi;
    private double harga;
    private String status;

    private static final String FILE_PATH = "data/menu.xml";

    public Menu() {}

    public Menu(String id, String namaMenu, String deskripsi, double harga, String status) {
        this.id = id;
        this.namaMenu = namaMenu;
        this.deskripsi = deskripsi;
        this.harga = harga;
        this.status = status;
    }

    // === GETTER ===
    public String getId() { return id; }
    public String getNamaMenu() { return namaMenu; }
    public String getDeskripsi() { return deskripsi; }
    public double getHarga() { return harga; }
    public String getStatus() { return status; }

    // === SETTER ===
    public void setId(String id) { this.id = id; }
    public void setNamaMenu(String namaMenu) { this.namaMenu = namaMenu; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    public void setHarga(double harga) { this.harga = harga; }
    public void setStatus(String status) { this.status = status; }

    // === AMBIL SEMUA MENU ===
    public static List<Menu> getAllMenu() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();

            XStream xstream = new XStream();
            xstream.processAnnotations(Menu.class);
            xstream.alias("menus", List.class);

            @SuppressWarnings("unchecked")
            List<Menu> list = (List<Menu>) xstream.fromXML(file);
            return list != null ? list : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private static XStream getXStream() {
    XStream xstream = new XStream();
    xstream.processAnnotations(Menu.class);
    xstream.alias("menus", List.class);
    xstream.allowTypes(new Class[]{Menu.class, List.class, ArrayList.class});
    xstream.allowTypesByWildcard(new String[]{"model.*"});
    return xstream;
}
}
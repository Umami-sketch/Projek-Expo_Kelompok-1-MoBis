package model;

import java.io.File;
import java.io.FileWriter;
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

public class User {

    private String username;
    private String password;
    private String role;

    // ===== PASTIKAN PATH INI =====
    private static final String FILE_PATH = "data/users.xml";

    public User() {}

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }

    // === REGISTRASI ===
    public static boolean laksanakanRegistrasi(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) return false;

        try {
            // 1. Cek apakah folder data/ ada, kalo belum bikin
            File xmlFile = new File(FILE_PATH);
            File parentDir = xmlFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc;

            if (xmlFile.exists()) {
                doc = dBuilder.parse(xmlFile);
                doc.getDocumentElement().normalize();
                NodeList nList = doc.getElementsByTagName("username");
                for (int i = 0; i < nList.getLength(); i++) {
                    if (nList.item(i).getTextContent().equals(username)) {
                        return false;
                    }
                }
            } else {
                doc = dBuilder.newDocument();
                Element rootElement = doc.createElement("users");
                doc.appendChild(rootElement);
                // Tambahkan default admin & owner
                tambahUser(doc, "admin1", "123", "Admin");
                tambahUser(doc, "owner1", "owner123", "Owner");
            }

            tambahUser(doc, username, password, "Pelanggan");

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(xmlFile);
            transformer.transform(source, result);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // === LOGIN ===
    public static User laksanakanLogin(String username, String password) {
        try {
            File xmlFile = new File(FILE_PATH);
            if (!xmlFile.exists()) {
                // Kalo file users.xml gak ada, bikin default dulu
                laksanakanRegistrasi("dummy", "dummy");
                return null;
            }

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("user");
            for (int i = 0; i < nList.getLength(); i++) {
                Element element = (Element) nList.item(i);
                String u = element.getElementsByTagName("username").item(0).getTextContent();
                String p = element.getElementsByTagName("password").item(0).getTextContent();
                String r = element.getElementsByTagName("role").item(0).getTextContent();
                if (u.equals(username) && p.equals(password)) {
                    return new User(u, p, r);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // === AMBIL SEMUA USER ===
    public static List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        try {
            File xmlFile = new File(FILE_PATH);
            if (!xmlFile.exists()) return list;

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("user");
            for (int i = 0; i < nList.getLength(); i++) {
                Element element = (Element) nList.item(i);
                list.add(new User(
                    element.getElementsByTagName("username").item(0).getTextContent(),
                    element.getElementsByTagName("password").item(0).getTextContent(),
                    element.getElementsByTagName("role").item(0).getTextContent()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // === METHOD BANTUAN ===
    private static void tambahUser(Document doc, String username, String password, String role) {
        Element root = doc.getDocumentElement();
        Element newUser = doc.createElement("user");

        Element uname = doc.createElement("username");
        uname.appendChild(doc.createTextNode(username));
        newUser.appendChild(uname);

        Element upass = doc.createElement("password");
        upass.appendChild(doc.createTextNode(password));
        newUser.appendChild(upass);

        Element urole = doc.createElement("role");
        urole.appendChild(doc.createTextNode(role));
        newUser.appendChild(urole);

        root.appendChild(newUser);
    }
}
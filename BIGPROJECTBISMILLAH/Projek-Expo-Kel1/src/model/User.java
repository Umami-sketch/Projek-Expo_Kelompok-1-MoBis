package model;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

@XStreamAlias("user")
public class User {

    private String username;
    private String password;
    private String role;

    private static final String FILE_PATH = "data/users.xml";

    public User() {}

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // GETTER
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    // SETTER
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }

    // ===== XStream dengan Security =====
    private static XStream getXStream() {
        XStream xstream = new XStream();
        xstream.processAnnotations(User.class);
        xstream.alias("users", List.class);
        
        // ===== IZINKAN CLASS model.User =====
        xstream.allowTypes(new Class[]{User.class, List.class, ArrayList.class});
        xstream.allowTypesByWildcard(new String[]{"model.*"});
        
        return xstream;
    }

    // === REGISTRASI ===
    public static boolean laksanakanRegistrasi(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) return false;

        List<User> list = getAllUsers();

        for (User u : list) {
            if (u.getUsername().equals(username)) return false;
        }

        list.add(new User(username, password, "Pelanggan"));
        return saveUsers(list);
    }

    // === LOGIN ===
    public static User laksanakanLogin(String username, String password) {
        List<User> list = getAllUsers();
        for (User u : list) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    // === AMBIL SEMUA USER ===
    public static List<User> getAllUsers() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                List<User> defaultUsers = new ArrayList<>();
                defaultUsers.add(new User("admin1", "admin123", "Admin"));
                defaultUsers.add(new User("owner1", "owner123", "Owner"));
                saveUsers(defaultUsers);
                return defaultUsers;
            }

            XStream xstream = getXStream();
            @SuppressWarnings("unchecked")
            List<User> list = (List<User>) xstream.fromXML(file);
            return list != null ? list : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // === SIMPAN USER ===
    public static boolean saveUsers(List<User> list) {
        try {
            XStream xstream = getXStream();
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
}
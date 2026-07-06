package Pelanggan;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

public class LanggananController {

    // DATA LANGGANAN
    private int sisaHari = 14;
    private int totalHari = 30;
    private int hariIzinDigunakan = 0;
    private LocalDate tanggalBerakhir = LocalDate.of(2026, 7, 17);

    private Set<LocalDate> tanggalIzinDipilih = new HashSet<>();
    private YearMonth currentYearMonth = YearMonth.now();

    @FXML private Text txtSisaHari, txtBerakhir, txtMenuLangganan, txtDurasi, txtStatusPembayaran;
    @FXML private Text txtTotalPengiriman, txtBerhasilDikirim, txtHariIzin, txtHariIzinStat;
    @FXML private Text txtBulanTahun;
    @FXML private GridPane gridKalender;

    @FXML
    public void initialize() {
        txtMenuLangganan.setText("Nasi Box Spesial");
        txtDurasi.setText("30 hari");
        txtStatusPembayaran.setText("Lunas");
        txtSisaHari.setText(String.valueOf(sisaHari));
        updateInfo();
        renderKalender();
    }

    private void updateInfo() {
        txtSisaHari.setText(String.valueOf(sisaHari));
        txtBerakhir.setText(formatTanggal(tanggalBerakhir));
        txtTotalPengiriman.setText(String.valueOf(totalHari - hariIzinDigunakan));
        txtBerhasilDikirim.setText(String.valueOf(totalHari - hariIzinDigunakan));
        txtHariIzin.setText(String.valueOf(hariIzinDigunakan));
        txtHariIzinStat.setText(String.valueOf(hariIzinDigunakan));
    }

    private void renderKalender() {
        gridKalender.getChildren().clear();

        String[] namaHari = {"Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min"};
        for (int i = 0; i < 7; i++) {
            Label lbl = new Label(namaHari[i]);
            lbl.setStyle("-fx-font-weight: bold; -fx-font-size: 12; -fx-text-fill: #666666;");
            gridKalender.add(lbl, i, 0);
        }

        LocalDate firstOfMonth = currentYearMonth.atDay(1);
        int dayOfWeek = firstOfMonth.getDayOfWeek().getValue() - 1;
        int daysInMonth = currentYearMonth.lengthOfMonth();
        LocalDate today = LocalDate.now();

        int row = 1;
        int col = dayOfWeek;

        for (int day = 1; day <= daysInMonth; day++) {
            LocalDate date = LocalDate.of(currentYearMonth.getYear(), currentYearMonth.getMonth(), day);
            Button btnDate = new Button(String.valueOf(day));
            btnDate.setMaxWidth(Double.MAX_VALUE);
            btnDate.setPrefSize(35, 35);

            String style = "-fx-background-color: white; -fx-border-color: #E0E0E0; -fx-border-radius: 4; -fx-text-fill: #333333;";

            if (tanggalIzinDipilih.contains(date)) {
                style = "-fx-background-color: #F54D2D; -fx-border-color: #F54D2D; -fx-border-radius: 4; -fx-text-fill: white; -fx-font-weight: bold;";
            }

            if (isTanggalTidakBisaDipilih(date, today)) {
                style = "-fx-background-color: #F5F5F5; -fx-border-color: #E0E0E0; -fx-border-radius: 4; -fx-text-fill: #BDBDBD;";
                btnDate.setDisable(true);
            }

            if (date.equals(today)) {
                style += " -fx-border-color: #2E7D32; -fx-border-width: 2;";
            }

            btnDate.setStyle(style);
            btnDate.setOnAction(e -> handlePilihTanggal(date, btnDate));
            gridKalender.add(btnDate, col, row);

            col++;
            if (col == 7) { col = 0; row++; }
        }

        txtBulanTahun.setText(currentYearMonth.getMonth().toString() + " " + currentYearMonth.getYear());
    }

    private boolean isTanggalTidakBisaDipilih(LocalDate date, LocalDate today) {
        int dayOfWeek = date.getDayOfWeek().getValue();
        if (dayOfWeek == 6 || dayOfWeek == 7) return true;
        if (date.isBefore(today)) return true;
        if (date.isBefore(today.plusDays(2))) return true;
        return false;
    }

    private void handlePilihTanggal(LocalDate date, Button btnDate) {
        if (isTanggalTidakBisaDipilih(date, LocalDate.now())) return;

        if (tanggalIzinDipilih.contains(date)) {
            tanggalIzinDipilih.remove(date);
            btnDate.setStyle("-fx-background-color: white; -fx-border-color: #E0E0E0; -fx-border-radius: 4; -fx-text-fill: #333333;");
        } else {
            tanggalIzinDipilih.add(date);
            btnDate.setStyle("-fx-background-color: #F54D2D; -fx-border-color: #F54D2D; -fx-border-radius: 4; -fx-text-fill: white; -fx-font-weight: bold;");
        }
    }

    @FXML private void handlePrevMonth() { currentYearMonth = currentYearMonth.minusMonths(1); renderKalender(); }
    @FXML private void handleNextMonth() { currentYearMonth = currentYearMonth.plusMonths(1); renderKalender(); }

    @FXML
    private void handleSimpan() {
        hariIzinDigunakan = tanggalIzinDipilih.size();
        sisaHari = totalHari - hariIzinDigunakan;
        updateInfo();
        renderKalender();
        System.out.println("✅ Izin disimpan! Hari izin: " + hariIzinDigunakan);
    }

    @FXML
    private void handleBatal() {
        tanggalIzinDipilih.clear();
        renderKalender();
        System.out.println("❌ Izin dibatalkan.");
    }

    private String formatTanggal(LocalDate date) {
        return date.format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));
    }
}
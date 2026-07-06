package Pelanggan;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import model.Pesanan;
import java.util.List;

public class DashboardPelangganController {

    @FXML private TableView<Pesanan> tableRecentOrders;
    @FXML private TableColumn<Pesanan, String> colId;
    @FXML private TableColumn<Pesanan, String> colMenu;
    @FXML private TableColumn<Pesanan, Integer> colQty;
    @FXML private TableColumn<Pesanan, String> colTanggal;
    @FXML private TableColumn<Pesanan, String> colStatus;
    @FXML private TableColumn<Pesanan, Double> colTotal;

    @FXML private Text txtTotalPesanan;
    @FXML private Text txtPesananAktif;
    @FXML private Text txtTotalPengeluaran;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idPesanan"));
        colMenu.setCellValueFactory(new PropertyValueFactory<>("namaMenu"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("jumlahPorsi"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggalPengiriman"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("statusPesanan"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));

        List<Pesanan> list = Pesanan.getRiwayatByUser("Pelanggan Aktif");
        ObservableList<Pesanan> data = FXCollections.observableArrayList(list);
        tableRecentOrders.setItems(data);

        int total = data.size();
        int aktif = 0;
        double totalHarga = 0;

        for (Pesanan p : data) {
            totalHarga += p.getTotalHarga();
            if (p.getStatusPesanan().equalsIgnoreCase("Dikonfirmasi") || 
                p.getStatusPesanan().equalsIgnoreCase("Dimasak")) {
                aktif++;
            }
        }

        txtTotalPesanan.setText(String.valueOf(total));
        txtPesananAktif.setText(String.valueOf(aktif));
        txtTotalPengeluaran.setText("Rp " + String.format("%,.0f", totalHarga));
    }
}
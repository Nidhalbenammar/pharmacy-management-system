package View;

import Connexion.LaConnexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private BarChart<String, Number> patientMedicamentsChart;

    @FXML
    private BarChart<String, Number> medicamentQteChart;

    @FXML
    private PieChart topUsersChart;

    @FXML
    private BarChart<String, Number> expiringMedicamentsChart;

    @FXML
    private Button btnRetourAccueil;
    @FXML
     @FXML
    public void initialize() {
        loadPatientMedicamentsChart();
        loadMedicamentQteChart();
        loadTopUsersChart();
        loadTopExpiringMedicamentsChart();
    }
        private void loadPatientMedicamentsChart() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Nombre de medicaments");

        String sql = "SELECT CONCAT(p.nom, ' ', p.prenom) AS patient_name, COUNT(lm.id_med) AS total_med " +
                     "FROM patient p " +
                     "LEFT JOIN listemedicaments lm ON p.id = lm.id_pat " +
                     "GROUP BY p.id, p.nom, p.prenom " +
                     "ORDER BY total_med DESC";

        try {
            Connection con = LaConnexion.seConnecter();
            if (con == null) {
                return;
            }
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String patientName = rs.getString("patient_name");
                int totalMed = rs.getInt("total_med");
                series.getData().add(new XYChart.Data<>(patientName, totalMed));
            }
            patientMedicamentsChart.getData().clear();
            patientMedicamentsChart.getData().add(series);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    }
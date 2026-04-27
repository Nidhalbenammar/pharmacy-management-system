
package View;

import connexion.LaConnexion;
import Login_Register.AlertMessage;
import Models.Medicament;
import Models.Patient;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class MedicamentController implements Initializable {
     
    @FXML
    void Ajouter() {
        AlertMessage alert = new AlertMessage();
        String nom = txtNom.getText() == null ? "" : txtNom.getText().trim();
        String quantite = txtQte.getText() == null ? "" : txtQte.getText().trim();
        LocalDate date = txtDate.getValue();

        if (nom.isEmpty() || quantite.isEmpty() || date == null) {
            alert.errorMessage("Tous les champs sont obligatoires.");
            return;
        }

        int qte;
        try {
            qte = Integer.parseInt(quantite);
        } catch (NumberFormatException e) {
            alert.errorMessage("La quantité doit être un nombre valide.");
            return;
        }

        if (qte < 0) {
            alert.errorMessage("La quantité ne peut pas être négative.");
            return;
        }

        if (!date.isAfter(LocalDate.now())) {
            alert.errorMessage("La date d'expiration doit être supérieure à aujourd'hui.");
            return;
        }

        try {
            con = LaConnexion.seConnecter();
            if (con == null) {
                alert.errorMessage("Connexion base de données indisponible.");
                return;
            }

            if (medicamentNameExists(nom, null)) {
                alert.errorMessage("Un médicament avec ce nom existe déjà.");
                return;
            }

            prepare = con.prepareStatement("insert into medicament (nom,qte,dateexpiration) values (?,?,?)");
            prepare.setString(1, nom);
            prepare.setInt(2, qte);
            prepare.setString(3, date.toString());
            prepare.executeUpdate();
            alert.sucessMessage("Ajouté avec succès");
            table();
            clearForm();
            showLowStockAlerts();
        } catch (SQLException ex) {
            Logger.getLogger(MedicamentController.class.getName()).log(Level.SEVERE, null, ex);
            alert.errorMessage("Erreur lors de l'ajout du médicament.");
        }
    }

   @FXML
    void Modifier() {
        AlertMessage alert = new AlertMessage();
        int myIndex = TableMedicaments.getSelectionModel().getSelectedIndex();
        if (myIndex < 0) {
            alert.errorMessage("Veuillez sélectionner un médicament.");
            return;
        }
        int id = Integer.parseInt(String.valueOf(TableMedicaments.getItems().get(myIndex).getId()));
        String nom = txtNom.getText() == null ? "" : txtNom.getText().trim();
        String quantite = txtQte.getText() == null ? "" : txtQte.getText().trim();
        LocalDate date = txtDate.getValue();

        if (nom.isEmpty() || quantite.isEmpty() || date == null) {
            alert.errorMessage("Tous les champs sont obligatoires.");
            return;
        }

        int qte;
        try {
            qte = Integer.parseInt(quantite);
        } catch (NumberFormatException e) {
            alert.errorMessage("La quantité doit être un nombre valide.");
            return;
        }

        if (qte < 0) {
            alert.errorMessage("La quantité ne peut pas être négative.");
            return;
        }

        if (!date.isAfter(LocalDate.now())) {
            alert.errorMessage("La date d'expiration doit être supérieure à aujourd'hui.");
            return;
        }

        try {
            con = LaConnexion.seConnecter();
            if (con == null) {
                alert.errorMessage("Connexion base de données indisponible.");
                return;
            }

            if (medicamentNameExists(nom, id)) {
                alert.errorMessage("Un médicament avec ce nom existe déjà.");
                return;
            }

            prepare = con.prepareStatement("update medicament set nom = ?, qte = ?, dateexpiration = ? where id = ?");
            prepare.setString(1, nom);
            prepare.setInt(2, qte);
            prepare.setString(3, date.toString());
            prepare.setInt(4, id);
            prepare.executeUpdate();
            alert.sucessMessage("Modifié avec succès");
            table(); 
            clearForm();
            showLowStockAlerts();
        } catch (SQLException ex) {
           Logger.getLogger(MedicamentController.class.getName()).log(Level.SEVERE, null, ex);
           alert.errorMessage("Erreur lors de la modification du médicament.");
        }
    
}
  
   
}

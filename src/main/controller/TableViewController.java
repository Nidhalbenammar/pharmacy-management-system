package controller;

import Connexion.LaConnexion;
import model.Patient;
import java.io.IOException;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class TableViewController implements Initializable {
    @FXML
    private TableColumn<Patient, String> AdresseCol;

    @FXML
    private TableColumn<Patient, String> EditCol;

    @FXML
    private TableColumn<Patient, String> NameCol;
    
     @FXML
    private TableColumn<Patient, String> idCol;

    @FXML
    private TableColumn<Patient, String> PrenomCol;

    @FXML
    private TableView<Patient> TablePatients;

    @FXML
    private TableColumn<Patient, String> TelCol;

   
    @FXML
    private Button btnAdd;
     @FXML
    private Button afficherMed;

    @FXML
    private Button btnAddMed;
    @FXML
    private Button VoirMed;
    
    @FXML
    private Button btnDelete;

    @FXML
    private Button btnUpdate;

    @FXML
    private TextField txtAdresse;

    @FXML
    private TextField txtNom;

    @FXML
    private TextField txtPrenom;

    @FXML
    private TextField txtTel;
    
    @FXML
    private TextField txtSearchPatient;
    
    @FXML
    private TextField txtSearchMedicament;
    @FXML
    private Button btnRetour;

    @FXML
    private ComboBox<String> cmbMedicaments;
     @FXML
    private TextField ListeNom;

    @FXML
    private TextField ListePrenom;
    @FXML
    private Button btnSuppMed;

   @FXML
    private ComboBox<String> ComboMed;
      @FXML
    private AnchorPane ListeMedicaments;
    @FXML
    void Ajouter() {
  
         String nom=txtNom.getText();
         String prenom=txtPrenom.getText();
         String tels=txtTel.getText();
         String adresse=txtTel.getText();
         int tel = Integer.parseInt(tels);
        AlertMessage alert=new AlertMessage();
    try { 
         prepare=con.prepareStatement("insert into patient (nom,prenom,tel,adresse) values (?,?,?,?)");
         prepare.setString(1, nom);
         prepare.setString(2, prenom);
         prepare.setInt(3, tel);
         prepare.setString(4, adresse);
         prepare.executeUpdate();
         alert.sucessMessage("Ajouté avec succés");
         table();
         clearForm();
     } catch (SQLException ex) {
         Logger.getLogger(TableViewController.class.getName()).log(Level.SEVERE, null, ex);
     }
        

    }
     @FXML
    void Modifier() {
   int myIndex = TablePatients.getSelectionModel().getSelectedIndex();
   int id = Integer.parseInt(String.valueOf(TablePatients.getItems().get(myIndex).getId()));
        String nom = txtNom.getText();
        String prenom = txtPrenom.getText();
        String tels = txtTel.getText();
        String adresse = txtAdresse.getText();
        int tel = Integer.parseInt(tels);

        try {
            prepare = con.prepareStatement("update patient set nom = ?, prenom = ?, tel = ?, adresse = ? where id = ?");
            prepare.setString(1, nom);
            prepare.setString(2, prenom);
            prepare.setInt(3, tel);
            prepare.setString(4, adresse);
            prepare.setInt(5, id);
            prepare.executeUpdate();
            AlertMessage alert = new AlertMessage();
            alert.sucessMessage("Modifié avec succès");
            table(); 
            clearForm();
        } catch (SQLException ex) {
            Logger.getLogger(TableViewController.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
        }
    
    }
     
}
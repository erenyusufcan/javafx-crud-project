package com.sau.cr.Controller;

import com.sau.cr.db.ComputerCrudOperations;
import com.sau.cr.dto.Computer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.util.Optional;

public class ComputerController {

    @FXML
    private TextField txtComputerId;
    @FXML
    private TextField txtBrand;
    @FXML
    private TextField txtModel;
    @FXML
    private TextField txtSerialNumber;

    @FXML
    private Button btnSave;
    @FXML
    private Button btnUpdate;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnFetch;
    @FXML
    private Button btnClose;

    private ComputerCrudOperations crudOperations = new ComputerCrudOperations();

    @FXML
    void btnFetchClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtComputerId.getText());
            Optional<Computer> computerOpt = crudOperations.getComputerById(id);

            if (computerOpt.isPresent()) {
                Computer computer = computerOpt.get();
                txtBrand.setText(computer.getBrand());
                txtModel.setText(computer.getModel());
                txtSerialNumber.setText(computer.getSerialNumber());
                showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Bilgisayar bilgileri getirildi.");
            } else {
                showAlert(Alert.AlertType.WARNING, "Uyarı", "Computer with id " + id + " not found");
                clearFields();
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Lütfen geçerli bir sayısal ID giriniz.");
        }
    }

    @FXML
    void btnSaveClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtComputerId.getText());

            if (crudOperations.getComputerById(id).isPresent()) {
                showAlert(Alert.AlertType.ERROR, "Hata", "There another computer with id: " + id);
                return;
            }

            String brand = txtBrand.getText();
            String model = txtModel.getText();
            String serialNumber = txtSerialNumber.getText(); // YENİ: Kutudaki yazıyı okur

            Computer computer = new Computer(id, brand, model, serialNumber);
            crudOperations.saveComputer(computer);

            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Bilgisayar başarıyla kaydedildi.");
            clearFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "ID alanı boş veya hatalı formatta olamaz.");
        }
    }

    @FXML
    void btnUpdateClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtComputerId.getText());

            if (crudOperations.getComputerById(id).isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Uyarı", "Güncellenecek kayıt bulunamadı!");
                return;
            }

            String brand = txtBrand.getText();
            String model = txtModel.getText();
            String serialNumber = txtSerialNumber.getText(); // YENİ

            Computer computer = new Computer(id, brand, model, serialNumber); // YENİ
            crudOperations.updateComputer(computer);

            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Bilgisayar başarıyla güncellendi.");
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Güncelleme için geçerli bir ID girmelisiniz.");
        }
    }

    @FXML
    void btnDeleteClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtComputerId.getText());

            if (crudOperations.getComputerById(id).isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Uyarı", "Silinecek kayıt bulunamadı!");
                return;
            }

            crudOperations.deleteComputer(id);
            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Bilgisayar başarıyla silindi.");
            clearFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Silmek için geçerli bir ID girmelisiniz.");
        }
    }

    @FXML
    void btnCloseClicked(ActionEvent event) {
        javafx.application.Platform.exit();
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields() {
        txtBrand.clear();
        txtModel.clear();
        txtSerialNumber.clear();
    }
}
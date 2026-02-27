package com.sau.cr.Controller;

import com.sau.cr.db.ReservationCrudOperations;
import com.sau.cr.dto.Reservation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.util.Optional;

public class ReservationController {

    @FXML
    private TextField txtReservationId;
    @FXML
    private TextField txtStudentId;
    @FXML
    private TextField txtComputerId;
    @FXML
    private TextField txtDate;
    @FXML
    private TextField txtDuration;

    // Butonlarımız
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

    // Veritabanı operasyon sınıfımızı çağırıyoruz
    private ReservationCrudOperations crudOperations = new ReservationCrudOperations();

    @FXML
    void btnFetchClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtReservationId.getText());
            Optional<Reservation> reservationOpt = crudOperations.getReservationById(id);

            if (reservationOpt.isPresent()) {
                Reservation reservation = reservationOpt.get();
                txtStudentId.setText(String.valueOf(reservation.getStudentId()));
                txtComputerId.setText(String.valueOf(reservation.getComputerId()));
                txtDate.setText(reservation.getDate());
                txtDuration.setText(String.valueOf(reservation.getDuration()));

                showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Rezervasyon bilgileri getirildi.");
            } else {
                showAlert(Alert.AlertType.WARNING, "Uyarı", "Reservation with id " + id + " not found");
                clearFields();
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Lütfen geçerli bir ID giriniz.");
        }
    }

    @FXML
    void btnSaveClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtReservationId.getText());

            // Bu ID'de başka bir rezervasyon var mı kontrolü
            if (crudOperations.getReservationById(id).isPresent()) {
                showAlert(Alert.AlertType.ERROR, "Hata", "There is another reservation with id: " + id);
                return;
            }

            int studentId = Integer.parseInt(txtStudentId.getText());
            int computerId = Integer.parseInt(txtComputerId.getText());
            String date = txtDate.getText();
            int duration = Integer.parseInt(txtDuration.getText());

            Reservation reservation = new Reservation(id, studentId, computerId, date, duration);
            crudOperations.saveReservation(reservation);

            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Rezervasyon başarıyla kaydedildi.");
            clearFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Lütfen sayısal alanlara (ID, Öğrenci ID, Bilgisayar ID, Süre) sadece rakam giriniz.");
        }
    }

    @FXML
    void btnUpdateClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtReservationId.getText());

            if (crudOperations.getReservationById(id).isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Uyarı", "Güncellenecek kayıt bulunamadı! Reservation with id " + id + " not found");
                return;
            }

            int studentId = Integer.parseInt(txtStudentId.getText());
            int computerId = Integer.parseInt(txtComputerId.getText());
            String date = txtDate.getText();
            int duration = Integer.parseInt(txtDuration.getText());

            Reservation reservation = new Reservation(id, studentId, computerId, date, duration);
            crudOperations.updateReservation(reservation);

            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Rezervasyon başarıyla güncellendi.");
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Lütfen güncelleme için alanları doğru formatta doldurunuz.");
        }
    }

    @FXML
    void btnDeleteClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtReservationId.getText());

            if (crudOperations.getReservationById(id).isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Uyarı", "Silinecek kayıt bulunamadı! Reservation with id " + id + " not found");
                return;
            }

            crudOperations.deleteReservation(id);

            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Rezervasyon başarıyla silindi.");
            clearFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Silmek için geçerli bir ID girmelisiniz.");
        }
    }

    @FXML
    void btnCloseClicked(ActionEvent event) {
        javafx.application.Platform.exit();
    }

    // Yardımcı metotlar
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields() {
        txtStudentId.clear();
        txtComputerId.clear();
        txtDate.clear();
        txtDuration.clear();
    }
}
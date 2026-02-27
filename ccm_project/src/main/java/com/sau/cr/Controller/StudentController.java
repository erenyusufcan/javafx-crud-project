package com.sau.cr.Controller;

import com.sau.cr.db.StudentCrudOperations;
import com.sau.cr.dto.Student;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.event.ActionEvent;
import java.util.Optional;

public class StudentController {

    @FXML
    private TextField txtStudentId;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtDepartment;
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

    private StudentCrudOperations crudOperations = new StudentCrudOperations();

    @FXML
    void btnSaveClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtStudentId.getText());
            String name = txtName.getText();
            String department = txtDepartment.getText();

            // alınan verilerle yeni öğrenci nesnesi oluşturuldu
            Student student = new Student(id, name, department);
            crudOperations.saveStudent(student); // veritabanına gönderme

            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Öğrenci başarıyla kaydedildi.");
            clearFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Lütfen geçerli bir sayısal değer girin");
        }
    }

    @FXML
    void btnDeleteClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtStudentId.getText());
            crudOperations.deleteStudent(id);

            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Öğrenci başarıyla silindi.");
            clearFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Silmek için geçerli bir ID girmelisiniz.");
        }
    }

    @FXML
    void btnFetchClicked(ActionEvent event) {
        try {
            // Text kutusundaki yazıyı alıp int çeviriyoruz
            int id = Integer.parseInt(txtStudentId.getText());
            Optional<Student> studentOpt = crudOperations.getStudentById(id);

            if (studentOpt.isPresent()) {
                Student student = studentOpt.get();
                // Veritabanından gelen verileri ekrandaki kutulara yazdırıyoruz
                txtName.setText(student.getName());
                txtDepartment.setText(student.getDepartment());
                showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Öğrenci bulundu.");
            } else {
                showAlert(Alert.AlertType.WARNING, "Uyarı", "Bu ID'ye sahip öğrenci bulunamadı.");
                clearFields();
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Lütfen geçerli bir sayısal ID giriniz.");
        }
    }

    @FXML
    void btnUpdateClicked(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtStudentId.getText());
            String name = txtName.getText();
            String department = txtDepartment.getText();

            Student student = new Student(id, name, department);
            crudOperations.updateStudent(student);

            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Öğrenci başarıyla güncellendi.");
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Hata", "Güncelleme için geçerli bir Id giriniz");
        }
    }

    @FXML
    void btnCloseClicked(ActionEvent event) {
        javafx.application.Platform.exit();
    }

    // Ekranda pop-up uyarı mesajları göstermek için
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // İşlemden sonra metin kutularının içini temizlemek için
    private void clearFields() {
        txtName.clear();
        txtDepartment.clear();
    }
}
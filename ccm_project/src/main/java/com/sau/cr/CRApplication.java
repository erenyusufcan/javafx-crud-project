package com.sau.cr;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class CRApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Ana menümüz olan cr-view.fxml dosyasını yüklüyoruz
        FXMLLoader fxmlLoader = new FXMLLoader(CRApplication.class.getResource("/com/sau/cr/cr-view.fxml"));

        // Pencere boyutunu TabPane boyutumuzla aynı (650x450) yapıyoruz
        Scene scene = new Scene(fxmlLoader.load(), 650, 450);

        stage.setTitle("Bilgisayar ve Öğrenci Yönetim Sistemi");
        stage.setScene(scene);
        stage.setResizable(false); // Tasarım bozulmasın diye boyutu sabitliyoruz
        stage.show(); // Motoru ateşle ve ekranı göster!
    }

    public static void main(String[] args) {
        launch(args);
    }
}
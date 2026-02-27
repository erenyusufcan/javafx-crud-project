module com.sau.cr {
    // Arayüz için JavaFX kütüphaneleri
    requires javafx.controls;
    requires javafx.fxml;

    // Veritabanı (PostgreSQL) işlemleri için SQL kütüphanesi
    requires java.sql;

    // FXML dosyalarının Controller'larımıza erişebilmesi için kapıları açıyoruz
    opens com.sau.cr to javafx.fxml;
    opens com.sau.cr.Controller to javafx.fxml;

    // Uygulamanın dışarıdan çalıştırılabilmesi için
    exports com.sau.cr;
}
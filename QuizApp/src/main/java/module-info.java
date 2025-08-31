module com.lqv.quzzapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;
    requires lombok;
    opens com.lqv.quzzapp to javafx.fxml;
    exports com.lqv.quzzapp;
}

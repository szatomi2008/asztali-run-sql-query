package hu.szatomi.sqlrunner;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class MainController {
    @FXML
    private TextField input_host;
    @FXML
    private Spinner<Integer> number_port;
    @FXML
    private TextField input_username;
    @FXML
    private PasswordField input_password;
    @FXML
    private TextField input_database_name;
    @FXML
    private TextArea input_sql;
    @FXML
    private TextArea output_result;

    private Database database;

    @FXML
    private void initialize() {
        input_host.setText(EnvLoader.get("DB_HOST", "127.0.0.1"));
        number_port.getValueFactory().setValue(Integer.parseInt(EnvLoader.get("DB_PORT", "3306")));
        input_username.setText(EnvLoader.get("DB_USERNAME", "root"));
        input_password.setText(EnvLoader.get("DB_PASSWORD", ""));
        input_database_name.setText(EnvLoader.get("DB_DATABASE", "test"));
    }

    @FXML
    private void onConnect() {
        close();

        try {
            number_port.commitValue();
            database = new Database(
                    input_host.getText().trim(),
                    number_port.getValue(),
                    input_database_name.getText().trim(),
                    input_username.getText().trim(),
                    input_password.getText()
            );
            output_result.setText("Connected.");
        } catch (SQLException | NumberFormatException e) {
            output_result.setText("Connection failed: " + e.getMessage());
        }
    }

    @FXML
    private void onExecute() {
        if (database == null) {
            output_result.setText("Not connected.");
            return;
        }

        if (input_sql.getText().isBlank()) {
            output_result.setText("Write an SQL statement first.");
            return;
        }

        try {
            output_result.setText(database.execute(input_sql.getText()));
        } catch (SQLException e) {
            output_result.setText("Error: " + e.getMessage());
        }
    }

    public void close() {
        if (database == null) {
            return;
        }

        try {
            database.close();
        } catch (SQLException e) {
            output_result.setText("Error: " + e.getMessage());
        }

        database = null;
    }
}

package hu.szatomi.sqlrunner;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class Database implements AutoCloseable {
    private final Connection connection;

    public Database(String host, int port, String database, String username, String password) throws SQLException {
        String url = String.format("jdbc:mysql://%s:%d/%s", host, port, database);
        connection = DriverManager.getConnection(url, username, password);
    }

    public String execute(String sql) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            if (!statement.execute(sql)) {
                return "Affected rows: " + statement.getUpdateCount();
            }

            try (ResultSet resultSet = statement.getResultSet()) {
                return format(resultSet);
            }
        }
    }

    private String format(ResultSet resultSet) throws SQLException {
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columns = metaData.getColumnCount();
        StringBuilder result = new StringBuilder();

        for (int i = 1; i <= columns; i++) {
            result.append(metaData.getColumnLabel(i)).append(i < columns ? "\t" : "\n");
        }

        int rows = 0;

        while (resultSet.next()) {
            for (int i = 1; i <= columns; i++) {
                result.append(resultSet.getString(i)).append(i < columns ? "\t" : "\n");
            }
            rows++;
        }

        return result.append("Rows: ").append(rows).toString();
    }

    @Override
    public void close() throws SQLException {
        connection.close();
    }
}

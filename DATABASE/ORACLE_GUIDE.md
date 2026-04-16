# Oracle XE + Neovim + Java: User Guide

This guide explains how to interact with your Oracle XE database directly from Neovim and how to connect to it using Java.

---

## 1. Using Oracle in Neovim (vim-dadbod)

I have configured **vim-dadbod** in your `init.lua`. This allows you to run SQL queries and manage your database without leaving Neovim.

### Keybindings

- `<leader>db` (Space + d + b): Toggle the Database UI sidebar.
- `<C-n>` (Ctrl + n): Toggle the File Tree (standard file navigation).

### Adding Your First Connection

1. Open Neovim.
2. Press `<leader>db` to open the DBUI.
3. Press `a` (add connection).
4. Enter the connection string (adjust `password` and `service_name` as needed):
   - **Format:** `oracle://system:password@localhost:1521/XEPDB1`
   - _Note: For Oracle 21c XE, the service name is usually `XEPDB1` or `XE`._
5. Press `Enter`, give it a name (e.g., `OracleXE`), and you're ready to go!

---

## 2. Connecting Java to Oracle XE

To use Oracle in Java, you must tell the Java compiler and runner where the **JDBC Driver** is located.

### Your Driver Path

`C:\app\91638\product\21c\dbhomeXE\jdbc\lib\ojdbc11.jar`

### Sample Java Code (`OracleTest.java`)

```java
import java.sql.*;

public class OracleTest {
    public static void main(String[] args) {
        // Update with your actual credentials
        String url = "jdbc:oracle:thin:@localhost:1521:xe"; // or /XEPDB1
        String user = "system";
        String pass = "your_password";

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            System.out.println("Connected to Oracle XE successfully!");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT 'Hello from Oracle' FROM dual");

            if (rs.next()) {
                System.out.println(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
```

---

## 3. How to Compile and Run (The Classpath)

Since you are running Java manually (without Maven/Gradle), you must use the `-cp` (classpath) flag to include the Oracle driver.

### Step 1: Compile

Open your Neovim terminal (`<C-t>`) and run:

```bash
javac -cp "C:\app\91638\product\21c\dbhomeXE\jdbc\lib\ojdbc11.jar" OracleTest.java
```

### Step 2: Run

Include both the current directory (`.`) and the driver in the runtime classpath:

```bash
java -cp ".;C:\app\91638\product\21c\dbhomeXE\jdbc\lib\ojdbc11.jar" OracleTest
```

---

## Troubleshooting Tips

- **Connection Refused:** Ensure the Oracle service and Listener are running (check `services.msc` on Windows).
- **Invalid Service Name:** Try `XE` instead of `XEPDB1` in the connection string if one fails.
- **ClassNotFoundException:** This means the `-cp` path to the `.jar` file is incorrect or contains a typo.

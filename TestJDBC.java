class TestJDBC {
    public static void main(String[] args) {
        String url = "jdbc:sqlserver://127.0.0.1:1433;databaseName=SportCourse;trustServerCertificate=true;";
        String user = "sa";
        String password = "indocyber";
        try {
            java.sql.Connection conn = java.sql.DriverManager.getConnection(url, user, password);
            System.out.println("Connected!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

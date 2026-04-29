public class User {
    public int id;
    public String email;
    public String password;

    public User(int id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }

    public void index() {
        System.out.println("SQL: SELECT * FROM user;");
    }

    public void create() {}

    public void store() {
        System.out.println("SQL: INSERT INTO user (id, email, password) VALUES (" + id + ", '" + email + "', '" + password + "');");
    }

    public void edit() {}

    public void update() {
        System.out.println("SQL: UPDATE user SET email = '" + email + "', password = '" + password + "' WHERE id = " + id + ";");
    }

    public void destroy() {
        System.out.println("SQL: DELETE FROM user WHERE id = " + id + ";");
    }
}
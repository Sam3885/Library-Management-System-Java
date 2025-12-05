public class User {
    private String userId;
    private String name;
    private int booksIssued;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.booksIssued = 0;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public int getBooksIssued() {
        return booksIssued;
    }

    public void issueBook() {
        booksIssued++;
    }

    public void returnBook() {
        if (booksIssued > 0) booksIssued--;
    }

    @Override
    public String toString() {
        return "User: " + name + " (ID: " + userId + "), Books Issued: " + booksIssued;
    }
}

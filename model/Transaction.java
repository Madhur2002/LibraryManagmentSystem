package model;

public class Transaction {
    private String id;
    private String userId;
    private String bookId;
    private String type; // BORROW or RETURN

    public Transaction(String id, String userId, String bookId, String type) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getType() {
        return type;
    }
}

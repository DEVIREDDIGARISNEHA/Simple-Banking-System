import java.util.Date;

public class Transaction {
    int transId;
    int accNo;
    String type;
    double amount;
    Date dateTime;

    public Transaction(int transId, int accNo, String type, double amount, Date dateTime) {
        this.transId = transId;
        this.accNo = accNo;
        this.type = type;
        this.amount = amount;
        this.dateTime = dateTime;
    }
}
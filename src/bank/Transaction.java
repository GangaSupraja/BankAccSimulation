package bank;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Transaction {
	String type;
    double amount;
    String timestamp;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    public String toString() {
        return type + ": INR" + amount + " on " + timestamp;
    }

	

}

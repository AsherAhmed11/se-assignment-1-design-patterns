package external;

public class GlobalPayService {
    public String executeTransaction(String currency, double value) {
        System.out.println("[GlobalPayService] Processing " + value + " " + currency);
        return "success";
    }
}

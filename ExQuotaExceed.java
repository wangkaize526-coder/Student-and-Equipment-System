public class ExQuotaExceed extends Exception{
    public ExQuotaExceed(){super("Loan quota exceeded ");}
    public ExQuotaExceed(String message){super(message);}
}

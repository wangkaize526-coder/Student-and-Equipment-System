public class ExItemnotAvailable extends Exception{
    public ExItemnotAvailable(){super("Item is not available");}
    public ExItemnotAvailable(String message){super(message);}
}

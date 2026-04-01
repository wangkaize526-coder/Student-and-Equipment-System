public class ExItemnotborrowedby extends Exception{
    public ExItemnotborrowedby(){super("item is not borrowed by this guy");}
    public ExItemnotborrowedby(String message){super(message);}
}

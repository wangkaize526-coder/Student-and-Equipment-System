public class ExItemIdUsedAlready extends Exception{
    
    public ExItemIdUsedAlready()
    {
        super("this item's id is used");
    }
    public ExItemIdUsedAlready(String message)
    {
        super(message);
    }
}

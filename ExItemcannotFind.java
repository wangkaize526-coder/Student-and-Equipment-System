public class ExItemcannotFind extends Exception{
    public ExItemcannotFind()
    {
        super("Item cannnot be found");
    }
    public ExItemcannotFind(String message)
    {
        super(message);
    }
}

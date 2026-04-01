public class ExMembercannotFind extends Exception{
    public ExMembercannotFind()
    {
        super("member cannot be found");
    }
    public ExMembercannotFind(String message)
    {
        super(message);
    }
}

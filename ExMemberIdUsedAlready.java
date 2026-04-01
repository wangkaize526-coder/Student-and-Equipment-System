public class ExMemberIdUsedAlready extends Exception{
    public ExMemberIdUsedAlready()
    {
        super("Member id is already used");
    }
    public ExMemberIdUsedAlready(String message)
    {
        super(message);
    }
}

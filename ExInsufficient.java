
public class ExInsufficient extends Exception{
    public ExInsufficient(){super("Insufficient command arguments.");}
    public ExInsufficient(String m){super(m);}
}

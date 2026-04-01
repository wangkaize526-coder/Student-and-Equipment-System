public class ExItemisRequestAlready extends Exception{
    public ExItemisRequestAlready(){super("item is requsted by this member already");}
    public ExItemisRequestAlready(String m){super(m);}
}

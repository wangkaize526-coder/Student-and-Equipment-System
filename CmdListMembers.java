public class CmdListMembers extends RecordedCommand{
    Member m;

    @Override
    public void execute(String[] cdmParts)
    {
        Club club =  Club.getInstance();
        club.listClubMembers();
    }

    @Override
    public void undoMe(){}
    
    @Override
    public void redoMe(){}
}

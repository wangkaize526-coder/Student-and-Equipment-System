public class CmdListItems extends RecordedCommand{
    
    
    @Override
    public void execute(String[] cdmParts)
    {
        Club club =  Club.getInstance();
        club.listClubItems();
    }

    @Override
    public void undoMe(){}
    
    @Override
    public void redoMe(){}

}

public class CmdArrive extends RecordedCommand{
    Item I;
    
    @Override
    public void execute(String[] cmdParts)
    {
        try
        {
            checkItems(cmdParts);
            I= new Item(cmdParts[1], cmdParts[2]);
        }catch(ExItemIdUsedAlready e)
        {
            String message="Item ID already in use: "+I.getItemId()+" "+I.getItemName();
            System.out.println(message);
            return; // if error, should not store the process to undo
        }
        
        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
    }

    public void checkItems(String[] cmdParts) throws ExItemIdUsedAlready
    {
        Club club= Club.getInstance();
        
        for(int i=0;i<club.getItems().size();i++)
        {
            if(cmdParts[1].equals(club.getItems().get(i).getItemId()))
            {
                I=club.getItems().get(i);
                throw new ExItemIdUsedAlready();
            }
        }
    }

    @Override
    public void undoMe()
    {
        Club club = Club.getInstance();
        club.removeItem(I);
        addRedoCommand(this);
    }
    
    @Override
    public void redoMe()
    {
        Club club =Club.getInstance();
        club.addItem(I);
        addUndoCommand(this);
    }
}

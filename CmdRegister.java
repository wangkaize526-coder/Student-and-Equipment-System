public class CmdRegister extends RecordedCommand{
    Member m;
    
    @Override
    public void execute(String[] cdmParts)
    {
        try
        {
            checkMember(cdmParts);
            m= new Member(cdmParts[1], cdmParts[2]);
        }catch(ExMemberIdUsedAlready e)
        {
            String message="Member ID already in use: "+m.getId()+" "+m.getName();
            System.out.println(message);
            return; // if error, should not store the process to undo
        }
        
        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
    }

    public void checkMember(String[] cdmParts) throws ExMemberIdUsedAlready
    {
        Club club= Club.getInstance();
        for(int i=0;i<club.getMembers().size();i++)
        {
            if(cdmParts[1].equals(club.getMembers().get(i).getId()))
            {
                m=club.getMembers().get(i);
                throw new ExMemberIdUsedAlready();
            }
        }

    }

    @Override
    public void undoMe()
    {
        Club club = Club.getInstance();
        club.removeMember(m);
        addRedoCommand(this);
    }
    
    @Override
    public void redoMe()
    {
        Club club = Club.getInstance();
        club.addMember(m);
        addUndoCommand(this);
    }
}

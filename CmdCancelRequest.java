public class CmdCancelRequest extends RecordedCommand{
    
    Member m;
    Item I;
    
    int originalIndex;
    
    @Override
    public void execute(String[] cmdParts)
    {
        try
        {
            if (cmdParts.length != 3) {
                System.out.println("Insufficient command arguments.");
                return;
            }

            Club club = Club.getInstance();
            
            m = null;
            for (Member member : club.getMembers()) {
                if (member.getId().equals(cmdParts[1])) { m = member; break; }
            }
            if (m == null) { throw new ExMembercannotFind(); }

            I = null;
            for (Item item : club.getItems()) {
                if (item.getItemId().equals(cmdParts[2])) { I = item; break; }
            }
            if (I == null) { throw new ExItemcannotFind(); }

            checktheRequest(m, I);

            originalIndex = I.getQueueMembers().indexOf(m);

            m.removeRequestItem(I);
            I.getQueueMembers().remove(m);

            addUndoCommand(this);
            clearRedoList();
            System.out.println("Done.");

        }catch(ExRequestnotfound e)
        {
            System.out.println("The request record is not found.");
        }catch(ExMembercannotFind e)
        {
            System.out.println("Member not found.");
        }catch(ExItemcannotFind e)
        {
            System.out.println("Item not found.");
        }
    }


    public void checktheRequest(Member member, Item item) throws ExRequestnotfound
    {
        boolean found = false;
        
        for (Item reqItem : member.getRequestItems()) {
            if (reqItem.getItemId().equals(item.getItemId())) {
                found = true;
                break;
            }
        }
        
        if (!found) {
            throw new ExRequestnotfound();
        }
    }

    @Override
    public void undoMe()
    {
        m.addRequestItem(I);
        I.getQueueMembers().add(originalIndex, m);
        addRedoCommand(this);
    }

    @Override
    public void redoMe()
    {
        m.removeRequestItem(I);
        I.getQueueMembers().remove(m); 
        addUndoCommand(this);
    }
}
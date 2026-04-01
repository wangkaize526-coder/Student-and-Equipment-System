public class Cmdcheckin extends RecordedCommand{
    Member m;
    Item I;
    
    ItemStatus originalStatus; 
    Member poppedMember;
    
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

            checkifborrowedby(m, I);

            originalStatus = I.getStatus();
            poppedMember = null;
            m.removeBorrowedItem(I);

            if (I.getQueueMembers().isEmpty()) {
                I.setStatus(new ItemStatusAvailable());
            } else {
                poppedMember = I.getQueueMembers().get(0);
                poppedMember.removeRequestItem(I);
                I.getQueueMembers().remove(0);

                ItemStatusOnhold onHoldStatus = new ItemStatusOnhold(poppedMember, I);
                I.setStatus(onHoldStatus);
                System.out.printf("Item [%s] is now ready for pick up by [%s].  On hold due on %s.\n",
                    I.getItemId() + " " + I.getItemName(),
                    poppedMember.getId() + " " + poppedMember.getName(),
                    onHoldStatus.getDay().toString() 
                );
            }
            
            addUndoCommand(this);
            clearRedoList();
            System.out.println("Done.");

        } catch(ExItemnotborrowedby e) {
            System.out.println("The item has not been borrowed by this member.");
        } catch(ExMembercannotFind e) {
            System.out.println("Member not found.");
        } catch(ExItemcannotFind e) {
            System.out.println("Item not found.");
        }
    }

    public void checkifborrowedby(Member member, Item item) throws ExItemnotborrowedby {
        boolean found = false;
        
        for (Item borrowedItem : member.getBorrowedItems()) {
            if (borrowedItem.getItemId().equals(item.getItemId())) {
                found = true;
                break;
            }
        }
        
        if (!found) {
            throw new ExItemnotborrowedby();
        }
    }

    @Override
    public void undoMe()
    {
        m.addBorrowedItem(I);
        I.setStatus(originalStatus);
        
        if (poppedMember != null) {
            I.getQueueMembers().add(0, poppedMember); 
            poppedMember.addRequestItem(I);

            System.out.printf("Sorry. %s please ignore the pick up notice for %s.\n", 
                poppedMember.getId() + " " + poppedMember.getName(),
                I.getItemId() + " " + I.getItemName());
        }
        addRedoCommand(this);
    }

    @Override
    public void redoMe()
    {
        m.removeBorrowedItem(I);
        
        if (poppedMember == null) {
            I.setStatus(new ItemStatusAvailable());
        } else {
            I.getQueueMembers().remove(0); // Take them out of the queue again
            poppedMember.getRequestItems().remove(I);
            
            ItemStatusOnhold onHoldStatus = new ItemStatusOnhold(poppedMember, I);
            I.setStatus(onHoldStatus);
            
            System.out.printf("Item [%s] is now ready for pick up by [%s].  On hold due on %s.\n",
                I.getItemId() + " " + I.getItemName(),
                poppedMember.getId() + " " + poppedMember.getName(),
                onHoldStatus.getDay().toString() 
            );
        }
        addUndoCommand(this);
    }
}
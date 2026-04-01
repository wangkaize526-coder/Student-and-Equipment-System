public class Cmdcheckout extends RecordedCommand{
    Member m;
    Item I;
    ItemStatus originalItemStatus;

    @Override
    public void execute(String[] cmdParts)
    {
        try
        {
            if (cmdParts.length != 3) {
                throw new ExInsufficient();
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

            checkItemAvailable(I, cmdParts[1]);
            checkIfExceed();
            
            originalItemStatus = I.getStatus();

            m.addBorrowedItem(I);
            I.setStatus(new ItemStatusBorrowed(m));

        } catch (ExInsufficient e) {
            System.out.println("Insufficient command arguments.");
            return;
        } catch (ExMembercannotFind e) {
            System.out.println("Member not found.");
            return; 
        } catch (ExItemcannotFind e) {
            System.out.println("Item not found.");
            return; 
        } catch (ExItemnotAvailable e) {
            System.out.println("The item is not available.");
            return;
        } catch (ExQuotaExceed e) {
            System.out.println("Loan quota exceeded.");
            return;
        }
        
        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");
    }

    public void checkItemAvailable(Item item, String memberId) throws ExItemnotAvailable {
        if (item.getStatus() instanceof ItemStatusAvailable) {
            return; 
        } 
        if (item.getStatus() instanceof ItemStatusOnhold) {
            ItemStatusOnhold status = (ItemStatusOnhold) item.getStatus();
            if (status.getMember().getId().equals(memberId)) {
                return; 
            }
        }
        throw new ExItemnotAvailable();
    }

    public void checkIfExceed() throws ExQuotaExceed {
        if (m.getBorrowedItems().size() >= 6) { throw new ExQuotaExceed(); }
    }

    @Override
    public void undoMe() {
        m.removeBorrowedItem(I);
        I.setStatus(originalItemStatus);
        addRedoCommand(this);
    }
    
    @Override
    public void redoMe() {
        m.addBorrowedItem(I);
        I.setStatus(new ItemStatusBorrowed(m));
        addUndoCommand(this);
    }
}
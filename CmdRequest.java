public class CmdRequest extends RecordedCommand {
    Member m;
    Item I;

    @Override
    public void execute(String[] cmdParts) {
        try {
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

            checkIfItemAvailable(I, m);
            checkifBorrowedbyHisself(I, m);
            checkifItemisRequestbyHisself(I, m);
            checkifExceed(m);

            m.addRequestItem(I);
            I.addRequestMember(m);

        } catch(ExInsufficient e) {
            System.out.println("Insufficient command arguments.");
            return;
        } catch(ExMembercannotFind e) {
            System.out.println("Member not found.");
            return;
        } catch(ExItemcannotFind e) {
            System.out.println("Item not found.");
            return; 
        } catch (ExItemisAvailable e) {
            System.out.println("The item is currently available.");
            return; 
        } catch(ExItemnotAvailable e) {
            System.out.println("The item has been borrowed by the same member already.");
            return;
        } catch(ExItemisRequestAlready e) {
            System.out.println("The same member has already requested the item.");
            return;
        } catch(ExQuotaExceed e) {
            System.out.println("Item request quota exceeded.");
            return;
        }
        
        addUndoCommand(this);
        clearRedoList();

        int noQueue = I.getQueueMembers().size();
        System.out.println("Done. This request is no. " + noQueue + " in the queue.");  
    }


    public void checkIfItemAvailable(Item item, Member member) throws ExItemisAvailable {
        if (item.getStatus() instanceof ItemStatusAvailable) {
            throw new ExItemisAvailable();
        }
        if (item.getStatus() instanceof ItemStatusOnhold) {
            ItemStatusOnhold status = (ItemStatusOnhold) item.getStatus();
            if (status.getMember().getId().equals(member.getId())) {
                throw new ExItemisAvailable();
            }
        }
    }

    public void checkifBorrowedbyHisself(Item item, Member member) throws ExItemnotAvailable {
        for (Item borrowedItem : member.getBorrowedItems()) {
            if (borrowedItem.getItemId().equals(item.getItemId())) {
                throw new ExItemnotAvailable();
            }
        }
    }

    public void checkifItemisRequestbyHisself(Item item, Member member) throws ExItemisRequestAlready {
        for (Item requestedItem : member.getRequestItems()) {
            if (requestedItem.getItemId().equals(item.getItemId())) {
                throw new ExItemisRequestAlready();
            }
        }
    }

    public void checkifExceed(Member member) throws ExQuotaExceed {
        if (member.getRequestItems().size() >= 3) {
            throw new ExQuotaExceed();
        }
    }
    
    @Override
    public void undoMe() {
        m.removeRequestItem(I);
        I.getQueueMembers().remove(m);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        m.addRequestItem(I);
        I.addRequestMember(m);
        addUndoCommand(this);
    }
}
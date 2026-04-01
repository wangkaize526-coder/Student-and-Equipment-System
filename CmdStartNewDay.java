public class CmdStartNewDay extends RecordedCommand{
    SystemDate now_day;
    SystemDate ori_day;
    Item I;
    
    @Override
    public void execute(String[] cdmParts)
    {
        ori_day= SystemDate.getInstance();
        now_day= new SystemDate(cdmParts[1]);
        ori_day.modify(now_day);

        Club club= Club.getInstance();
        for (Item Item: club.getItems())
            {
                if(Item.getStatus() instanceof ItemStatusOnhold)
                {
                    ItemStatusOnhold currentHold = (ItemStatusOnhold) Item.getStatus();

                    if(now_day.getDay()-currentHold.getDay().getDay()>0)
                        {
                            System.out.printf("On hold period is over for %s.\n", Item.getItemId() + " " + Item.getItemName());
                            
                            if(Item.getQueueMembers().size()==0){Item.setStatus(new ItemStatusAvailable());}
                            else
                            {
                                Member nextM = Item.getQueueMembers().remove(0);
                                nextM.removeRequestItem(Item);
                                
                                ItemStatusOnhold nextHold = new ItemStatusOnhold(nextM, Item);
                                Item.setStatus(nextHold);
                                
                                System.out.printf("Item [%s] is now ready for pick up by [%s].  On hold due on %s.\n",
                                    Item.getItemId() + " " + Item.getItemName(),
                                    nextM.getId() + " " + nextM.getName(),
                                    nextHold.getDay().toString() // Should now show Jan 14
                                );
                            }
                        }
                }
            }
        
        
        
        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");

    }

    @Override
    public void undoMe()
    {
        SystemDate systemdate= SystemDate.getInstance();
        systemdate.modify(ori_day);
        addRedoCommand(this);
    }
    
    @Override
    public void redoMe()
    {
        SystemDate systemdate= SystemDate.getInstance();
        systemdate.modify(now_day);
        addUndoCommand(this);
    }
}

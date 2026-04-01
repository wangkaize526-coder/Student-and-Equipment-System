import java.util.ArrayList;

public class Item {
    
    private String id;
    private String Itemname;
    private Day arrive_date;
    private ItemStatus status;
    private ArrayList<Member> requestMembers;

    public Item(String id, String Itemname)
    {
        this.id=id;
        this.Itemname=Itemname;
        status= new ItemStatusAvailable();
        arrive_date=SystemDate.getInstance().clone();
        requestMembers = new ArrayList<>();
        Club.getInstance().addItem(this);
    }

    public static void list(ArrayList<Item> allItems) {
        // 4 placeholders for 4 arguments, all left-aligned using "-"
        System.out.printf("%-5s%-17s%11s   %s\n", "ID", "Name", "  Arrival  ", "Status");  
        
        for (Item i : allItems) {
            if(i.requestMembers.size()==0)
                System.out.printf("%-5s%-17s%11s   %s\n", i.id, i.Itemname, i.arrive_date.toString(), i.getStatus().getStatusString());
            else{
                String message="";
                for(Member m: i.requestMembers)
                    {
                        message+=" "+m.getId();
                    }
                System.out.printf("%-5s%-17s%11s   %s\n", i.id, i.Itemname, i.arrive_date.toString(), i.getStatus().getStatusString()+ " + " + i.requestMembers.size() + " request(s):" + message );
            }
        }

    }

    public void setStatus(ItemStatus newStatus){status=newStatus;}
    public void addRequestMember(Member m){requestMembers.add(m);}
    public void removeRequestMember(Member m){requestMembers.remove(m);}
   

    public String getItemId(){return id;}
    public String getItemName(){return Itemname;}
    public ItemStatus getStatus(){return this.status;}
    public ArrayList<Member> getQueueMembers(){return requestMembers;}
    
}

import java.util.ArrayList;

public class Member implements Comparable<Member>{
    private String id;
    private String name;
    private Day joinDate;
    private ArrayList<Item> Items;
    private ArrayList<Item> RequestItems;

    public Member(String id,String name)
    {
        this.id=id;
        this.name=name;
        joinDate=SystemDate.getInstance().clone();
        this.Items =new ArrayList<Item>();
        this.RequestItems= new ArrayList<Item>();
        Club.getInstance().addMember(this);
    }

    public static void list(ArrayList<Member> allMembers) {
        //Learn: "-" means left-aligned
            System.out.printf("%-5s%-9s%11s%11s%13s\n", "ID", "Name",
            "Join Date ", "#Borrowed", "#Requested");
            for (Member m: allMembers) {
            System.out.printf("%-5s%-9s%11s%7d%13d\n", m.id, m.name,m.joinDate.toString(), m.Items.size(), m.RequestItems.size());
        }
    } 

    public void addBorrowedItem(Item I)
    {
        Items.add(I);
    }

    public void addRequestItem(Item I)
    {
        RequestItems.add(I);
    }

    public void removeBorrowedItem(Item I)
    {
        Items.remove(I);
    }

    public void removeRequestItem(Item I)
    {
        RequestItems.remove(I);
    }

    @Override
    public int compareTo(Member another)
    {
        if (this.id.equals(another.id)) return 0;
        else if (this.id.compareTo(another.id)>0) return 1;
        else return -1;
    }

    public String getId(){return id;}
    public String getName(){return name;}
    public ArrayList<Item> getBorrowedItems(){return Items;}
    public ArrayList<Item> getRequestItems(){return RequestItems;}
}

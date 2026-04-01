import java.util.ArrayList;
import java.util.Collections;
public class Club {
    private ArrayList<Member> allMembers;
    private ArrayList<Item> allItems;

    private static Club instance = new Club();
    private Club()
    {
        allMembers = new ArrayList<Member>();
        allItems = new ArrayList<Item>();
    }
    public static Club getInstance(){return instance;}

    public void addMember(Member m)
    {
        allMembers.add(m);
        Collections.sort(allMembers);
    }

    public void removeMember(Member m)
    {
        for(int i=0;i<allMembers.size();i++)
            {
                if(allMembers.get(i).equals(m)){allMembers.remove(i);}
            }
    }

    public void removeItem(Item I)
    {
        for(int i=0;i<allItems.size();i++)
        {
            if(allItems.get(i).equals(I)){allItems.remove(i);}
        }
    }

    public void addItem(Item I)
    {
        allItems.add(I);
    }

    public void listClubMembers()
    {
        Member.list(this.allMembers);
    }

    public void listClubItems()
    {
        Item.list(this.allItems);
    }

    public ArrayList<Member> getMembers(){return allMembers;}
    public ArrayList<Item> getItems(){return allItems;}
   

}

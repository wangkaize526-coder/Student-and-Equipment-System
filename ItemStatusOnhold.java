
public class ItemStatusOnhold implements ItemStatus
{
    Member requestingMember;
    Day holdDay;
    Item I;

    public ItemStatusOnhold(Member m, Item I)
    {
        requestingMember=m;
        this.I=I;
        holdDay=SystemDate.getInstance().clone();
        holdDay=holdDay.addThreeDays();
    }

    public boolean isExpired(Day currentDate) {
        
        Day dueDate = holdDay.addThreeDays();
        return currentDate.isAfter(dueDate);
    }

    public Day getDay(){return holdDay;}
    public Member getMember(){return requestingMember;}

    @Override
    public String getStatusString()
    {
        return "On holdshelf for " + requestingMember.getId() + " " + requestingMember.getName() +" until "+holdDay.toString();
    }
}
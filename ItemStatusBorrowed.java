public class ItemStatusBorrowed implements ItemStatus{
    private Member borrowing_member;
    private Day loan_date;

    public ItemStatusBorrowed(Member m )
    {
        borrowing_member=m;
        loan_date=SystemDate.getInstance().clone();
    }

    @Override
    public String getStatusString()
    {
        return "Borrowed by " + borrowing_member.getId() + " " + borrowing_member.getName() + " on " + loan_date.toString();
    }
}

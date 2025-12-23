namespace Payroll;

class InHousePatient : Patient
{


    public InHousePatient(int b, int d, int dis) : base(b, d)
    {
        Discount = dis;
    }

    public int Discount { get; set; }

    public override double GetBillAmount()
    {
        double bill = base.GetBillAmount();
        if (bill > 5000)
        return bill - (bill * Discount / 100);
        return bill - (bill * 5 / 100);
}
}
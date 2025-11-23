package Domain;
public class VipCustomer extends Customer {//declaro la cariabley es herencia de Customer
    private static final long serialVersionUID = 1L;

    private double discount;
    private String vipLevel;//nuevos atributus para el descuento y el nivel de VIP

    public VipCustomer(int id, String name, String email,
                       double discount, String vipLevel) {
        super(id, name, email);
        this.discount = discount;
        this.vipLevel = vipLevel;//aqui hago hice el constructor y llamo a super para inicializar los atributos que se heredo
    }

    @Override
    public void buyTicket(Event e) {
        double finalPrice = e.getTicketPrice() - (e.getTicketPrice() * discount);//metodo sobreescrito
        e.sellTicket(this, finalPrice); // esta variante la puedes implementar en Event
    }

    public double getDiscount() { return discount; }
    public String getVipLevel() { return vipLevel; }
}




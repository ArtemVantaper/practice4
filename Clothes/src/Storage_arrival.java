import java.util.Date;

public class Storage_arrival {
	private int id_arrival;
    private int id_storage;
    private int id_workwear;
    private Date date_arrival;
    private int number_invoice;
    private String supplier;

    public Storage_arrival(int id_arrival, int id_storage, int id_workwear, Date date_arrival, int number_invoice, String supplier) {
        this.id_arrival = id_arrival;
        this.id_storage = id_storage;
        this.id_workwear = id_workwear;
        this.date_arrival = date_arrival;
        this.number_invoice = number_invoice;
        this.supplier = supplier;
    }

    // ГЕТТЕРЫ
    public int getId_arrival() { return id_arrival; }
    public int getId_storage() { return id_storage; }
    public int getId_workwear() { return id_workwear; }
    public Date getDate_arrival() { return date_arrival; }
    public int getNumber_invoice() { return number_invoice; }
    public String getSupplier() { return supplier; }

}

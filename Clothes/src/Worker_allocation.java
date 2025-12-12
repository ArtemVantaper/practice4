import java.util.Date;

public class Worker_allocation {
	private int id_allocation;
    private int id_worker;
    private int id_storage;
    private Date date_appointment;
    private String status_allocation;

    public Worker_allocation(int id_allocation, int id_worker, int id_storage, Date date_appointment, String status_allocation) {
        this.id_allocation = id_allocation;
        this.id_worker = id_worker;
        this.id_storage = id_storage;
        this.date_appointment = date_appointment;
        this.status_allocation = status_allocation;
    }

    // ГЕТТЕРЫ
    public int getId_allocation() { return id_allocation; }
    public int getId_worker() { return id_worker; }
    public int getId_storage() { return id_storage; }
    public Date getDate_appointment() { return date_appointment; }
    public String getStatus_allocation() { return status_allocation; }

}

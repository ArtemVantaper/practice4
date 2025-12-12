
public class Storage {
	private int id_storage;
    private int id_worker;
    private String name_storage;
    private String address_storage;
    private int phone_storage;

    public Storage(int id_storage, int id_worker, String name_storage, String address_storage, int phone_storage) {
        this.id_storage = id_storage;
        this.id_worker = id_worker;
        this.name_storage = name_storage;
        this.address_storage = address_storage;
        this.phone_storage = phone_storage;
    }

    // ГЕТТЕРЫ
    public int getId_storage() { return id_storage; }
    public int getId_worker() { return id_worker; }
    public String getName_storage() { return name_storage; }
    public String getAddress_storage() { return address_storage; }
    public int getPhone_storage() { return phone_storage; }

}

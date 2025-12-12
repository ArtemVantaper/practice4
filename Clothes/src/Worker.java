
public class Worker {
	private int id_worker;
    private int id_position;
    private String surname_worker;
    private String name_worker;
    private String patronymic_worker;
    private String division;
    private String gender;

    public Worker(int id_worker, int id_position, String surname_worker, String name_worker, String patronymic_worker, String division, String gender) {
        this.id_worker = id_worker;
        this.id_position = id_position;
        this.surname_worker = surname_worker;
        this.name_worker = name_worker;
        this.patronymic_worker = patronymic_worker;
        this.division = division;
        this.gender = gender;
    }

    // ГЕТТЕРЫ
    public int getId_worker() { return id_worker; }
    public int getId_position() { return id_position; }
    public String getSurname_worker() { return surname_worker; }
    public String getName_worker() { return name_worker; }
    public String getPatronymic_worker() { return patronymic_worker; }
    public String getDivision() { return division; }
    public String getGender() { return gender; }

}

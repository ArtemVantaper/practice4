
public class Position {
	private int id_position;
    private int salary;
    private String name_position;
    private String duties;

    public Position(int idPosition, int salary, String namePosition, String duties) {
        this.id_position = idPosition;
        this.salary = salary;
        this.name_position = namePosition;
        this.duties = duties;
    }

    // ГЕТТЕРЫ
    public int getIdPosition() { return id_position; }
    public int getSalary() { return salary; }
    public String getNamePosition() { return name_position; }
    public String getDuties() { return duties; }

}

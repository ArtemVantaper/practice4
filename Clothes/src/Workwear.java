
public class Workwear {
	private int id_workwear;
    private String name_workwear;
    private String article;
    private String material;

    public Workwear(int id_workwear, String name_workwear, String article, String material) {
        this.id_workwear = id_workwear;
        this.name_workwear = name_workwear;
        this.article = article;
        this.material = material;
    }

    // ГЕТТЕРЫ
    public int getId_workwear() { return id_workwear; }
    public String getName_workwear() { return name_workwear; }
    public String getArticle() { return article; }
    public String getMaterial() { return material; }

}

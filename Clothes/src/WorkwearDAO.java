import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkwearDAO {
	public List<Workwear> getAllWorkwear() {
        List<Workwear> workwearList = new ArrayList<>();
        String sql = "SELECT * FROM Workwear";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Workwear workwear = new Workwear(
                    rs.getInt("id_workwear"),
                    rs.getString("name_workwear"),
                    rs.getString("article"),
                    rs.getString("material")
                );
                workwearList.add(workwear);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return workwearList;
    }

}

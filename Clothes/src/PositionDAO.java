import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PositionDAO {
	public List<Position> getAllPosition() {
        List<Position> positionList = new ArrayList<>();
        String sql = "SELECT * FROM Position";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Position position = new Position(
                    rs.getInt("id_position"),
                    rs.getInt("salary"),
                    rs.getString("name_position"),
                    rs.getString("duties")
                );
                positionList.add(position);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return positionList;
    }

}

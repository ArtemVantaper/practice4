import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Storage_arrivalDAO {
	public List<Storage_arrival> getAllStorageArrival() {
        List<Storage_arrival> storageArrivalList = new ArrayList<>();
        String sql = "SELECT * FROM Storage_arrival";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
            	Storage_arrival storageArrival = new Storage_arrival(
                    rs.getInt("id_arrival"),
                    rs.getInt("id_storage"),
                    rs.getInt("id_workwear"),
                    rs.getDate("date_arrival"),
                    rs.getInt("number_invoice"),
                    rs.getString("supplier")
                );
                storageArrivalList.add(storageArrival);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return storageArrivalList;
    }

}

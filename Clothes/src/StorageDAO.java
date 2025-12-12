import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StorageDAO {
	public List<Storage> getAllStorage() {
        List<Storage> storageList = new ArrayList<>();
        String sql = "SELECT * FROM Storage";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Storage storage = new Storage(
                    rs.getInt("id_storage"),
                    rs.getInt("id_worker"),
                    rs.getString("name_storage"),
                    rs.getString("address_storage"),
                    rs.getInt("phone_storage")
                );
                storageList.add(storage);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return storageList;
    }

}

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkerDAO {
	public List<Worker> getAllWorker() {
        List<Worker> workerList = new ArrayList<>();
        String sql = "SELECT * FROM Worker";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Worker worker = new Worker(
                    rs.getInt("id_worker"),
                    rs.getInt("id_position"),
                    rs.getString("surname_worker"),
                    rs.getString("name_worker"),
                    rs.getString("patronymic_worker"),
                    rs.getString("division"),
                    rs.getString("gender")
                );
                workerList.add(worker);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return workerList;
    }

}

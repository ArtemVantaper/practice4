import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Worker_allocationDAO {
	public List<Worker_allocation> getAllWorkerAllocation() {
        List<Worker_allocation> workerAllocationList = new ArrayList<>();
        String sql = "SELECT * FROM clothes_worker_allocation";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
            	Worker_allocation workerAllocation = new Worker_allocation(
                    rs.getInt("id_allocation"),
                    rs.getInt("id_worker"),
                    rs.getInt("id_storage"),
                    rs.getDate("date_appointment"),
                    rs.getString("status_allocation")
                );
                workerAllocationList.add(workerAllocation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return workerAllocationList;
    }

}

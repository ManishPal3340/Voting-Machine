package votingMachine;
import java.sql.*;

public class CandidateService {

    public static void showCandidates() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM candidates");

            System.out.println("\nCandidate List:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("candidate_id") + " - " +
                    rs.getString("name") + " (" +
                    rs.getString("party") + ")"
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showResult() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM candidates");

            System.out.println("\n🗳️ Voting Result:");
            while (rs.next()) {
                System.out.println(
                    rs.getString("name") + " : " +
                    rs.getInt("votes") + " votes"
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

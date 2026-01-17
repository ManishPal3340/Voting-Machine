package votingMachine;
import java.sql.*;
import java.util.Scanner;

public class VoterService {

    public static void registerVoter() {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            if (age < 18) {
                System.out.println("❌ Not eligible to vote");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO voters(name, age) VALUES (?, ?)"
            );
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.executeUpdate();

            System.out.println("✅ Voter Registered Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void castVote() {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Voter ID: ");
            int voterId = sc.nextInt();

            PreparedStatement check = con.prepareStatement(
                "SELECT has_voted FROM voters WHERE voter_id=?"
            );
            check.setInt(1, voterId);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                if (rs.getBoolean("has_voted")) {
                    System.out.println("❌ You already voted!");
                    return;
                }
            } else {
                System.out.println("❌ Invalid Voter ID");
                return;
            }

            CandidateService.showCandidates();
            System.out.print("Enter Candidate ID: ");
            int cid = sc.nextInt();

            PreparedStatement vote = con.prepareStatement(
                "UPDATE candidates SET votes=votes+1 WHERE candidate_id=?"
            );
            vote.setInt(1, cid);
            vote.executeUpdate();

            PreparedStatement updateVoter = con.prepareStatement(
                "UPDATE voters SET has_voted=true WHERE voter_id=?"
            );
            updateVoter.setInt(1, voterId);
            updateVoter.executeUpdate();

            System.out.println("✅ Vote Cast Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

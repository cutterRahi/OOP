import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StudentApp
{
    public static void main(String[] args) throws Exception
    {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        Student s4 = new Student();
        Student s5 = new Student();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Student 1
        s1.setName(JOptionPane.showInputDialog("Enter Student 1 Name:"));
        s1.setId(JOptionPane.showInputDialog("Enter Student 1 ID:"));
        Date d1 = sdf.parse(JOptionPane.showInputDialog("Enter Student 1 Date (dd/MM/yyyy):"));
        s1.setDate(d1);
        s1.setBloodGroup((BloodGroup) JOptionPane.showInputDialog(
                null, "Select Blood Group", "Blood Group",
                JOptionPane.QUESTION_MESSAGE, null,
                BloodGroup.values(), BloodGroup.A_POSITIVE));
        s1.setGender((Gender) JOptionPane.showInputDialog(
                null, "Select Gender", "Gender",
                JOptionPane.QUESTION_MESSAGE, null,
                Gender.values(), Gender.MALE));

        // Student 2
        s2.setName(JOptionPane.showInputDialog("Enter Student 2 Name:"));
        s2.setId(JOptionPane.showInputDialog("Enter Student 2 ID:"));
        Date d2 = sdf.parse(JOptionPane.showInputDialog("Enter Student 2 Date (dd/MM/yyyy):"));
        s2.setDate(d2);
        s2.setBloodGroup((BloodGroup) JOptionPane.showInputDialog(
                null, "Select Blood Group", "Blood Group",
                JOptionPane.QUESTION_MESSAGE, null,
                BloodGroup.values(), BloodGroup.A_POSITIVE));
        s2.setGender((Gender) JOptionPane.showInputDialog(
                null, "Select Gender", "Gender",
                JOptionPane.QUESTION_MESSAGE, null,
                Gender.values(), Gender.MALE));

        // Student 3
        s3.setName(JOptionPane.showInputDialog("Enter Student 3 Name:"));
        s3.setId(JOptionPane.showInputDialog("Enter Student 3 ID:"));
        Date d3 = sdf.parse(JOptionPane.showInputDialog("Enter Student 3 Date (dd/MM/yyyy):"));
        s3.setDate(d3);
        s3.setBloodGroup((BloodGroup) JOptionPane.showInputDialog(
                null, "Select Blood Group", "Blood Group",
                JOptionPane.QUESTION_MESSAGE, null,
                BloodGroup.values(), BloodGroup.A_POSITIVE));
        s3.setGender((Gender) JOptionPane.showInputDialog(
                null, "Select Gender", "Gender",
                JOptionPane.QUESTION_MESSAGE, null,
                Gender.values(), Gender.MALE));

        // Student 4
        s4.setName(JOptionPane.showInputDialog("Enter Student 4 Name:"));
        s4.setId(JOptionPane.showInputDialog("Enter Student 4 ID:"));
        Date d4 = sdf.parse(JOptionPane.showInputDialog("Enter Student 4 Date (dd/MM/yyyy):"));
        s4.setDate(d4);
        s4.setBloodGroup((BloodGroup) JOptionPane.showInputDialog(
                null, "Select Blood Group", "Blood Group",
                JOptionPane.QUESTION_MESSAGE, null,
                BloodGroup.values(), BloodGroup.A_POSITIVE));
        s4.setGender((Gender) JOptionPane.showInputDialog(
                null, "Select Gender", "Gender",
                JOptionPane.QUESTION_MESSAGE, null,
                Gender.values(), Gender.MALE));

        // Student 5
        s5.setName(JOptionPane.showInputDialog("Enter Student 5 Name:"));
        s5.setId(JOptionPane.showInputDialog("Enter Student 5 ID:"));
        Date d5 = sdf.parse(JOptionPane.showInputDialog("Enter Student 5 Date (dd/MM/yyyy):"));
        s5.setDate(d5);
        s5.setBloodGroup((BloodGroup) JOptionPane.showInputDialog(
                null, "Select Blood Group", "Blood Group",
                JOptionPane.QUESTION_MESSAGE, null,
                BloodGroup.values(), BloodGroup.A_POSITIVE));
        s5.setGender((Gender) JOptionPane.showInputDialog(
                null, "Select Gender", "Gender",
                JOptionPane.QUESTION_MESSAGE, null,
                Gender.values(), Gender.MALE));

        String message =
                "Student 1\nName: " + s1.getName() +
                "\nID: " + s1.getId() +
                "\nDate: " + sdf.format(s1.getDate()) +
                "\nBlood Group: " + s1.getBloodGroup() +
                "\nGender: " + s1.getGender() +

                "\n\nStudent 2\nName: " + s2.getName() +
                "\nID: " + s2.getId() +
                "\nDate: " + sdf.format(s2.getDate()) +
                "\nBlood Group: " + s2.getBloodGroup() +
                "\nGender: " + s2.getGender() +

                "\n\nStudent 3\nName: " + s3.getName() +
                "\nID: " + s3.getId() +
                "\nDate: " + sdf.format(s3.getDate()) +
                "\nBlood Group: " + s3.getBloodGroup() +
                "\nGender: " + s3.getGender() +

                "\n\nStudent 4\nName: " + s4.getName() +
                "\nID: " + s4.getId() +
                "\nDate: " + sdf.format(s4.getDate()) +
                "\nBlood Group: " + s4.getBloodGroup() +
                "\nGender: " + s4.getGender() +

                "\n\nStudent 5\nName: " + s5.getName() +
                "\nID: " + s5.getId() +
                "\nDate: " + sdf.format(s5.getDate()) +
                "\nBlood Group: " + s5.getBloodGroup() +
                "\nGender: " + s5.getGender();

        JOptionPane.showMessageDialog(null, message);
    }
}
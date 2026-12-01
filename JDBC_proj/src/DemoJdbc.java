import java.sql.*;

public class DemoJdbc {

    public static void main(String args[]) throws ClassNotFoundException, SQLException {

        String url="jdbc:postgresql://localhost:5432/college_data";
        String uname="postgres";
        String pass = System.getenv("DB_PASS");
        String selectquery="select * from student ";
        //String insertquery="insert into student (s_id,s_name,admission_date,dob,phone_no,address) values (3,'John','12-11-2020','21-12-2002','8898070890','Pune,Maharashtra');";
        //String updatequery="update student set s_name='Max' where s_id=3";
        String deletequery="delete from student where s_id=3 ";
        Class.forName("org.postgresql.Driver");

        Connection con= DriverManager.getConnection(url,uname,pass);  //create connection
        System.out.println("Connection established");
        Statement st=con.createStatement();  //create statement
        //boolean is=st.execute(insertquery);  //Used to insert query
       // boolean us=st.execute(updatequery);    //Used to update query
        boolean ds=st.execute(deletequery);
        ResultSet rs=st.executeQuery(selectquery);   //execute select statement
        while(rs.next()){

            String name=rs.getString("s_name");
            Date dob=rs.getDate(4);
            System.out.println("Student name: "+name);
            System.out.println("Student date of birth: "+dob);
            System.out.println("-------------------");
        }      //Moves db cursor forward by one row

        con.close();  //connection closed

        System.out.println("connection closed");


    }
}

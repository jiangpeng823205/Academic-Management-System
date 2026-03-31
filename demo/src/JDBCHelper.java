import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JDBCHelper {

    private static JDBCHelper _instance = null;
    //private Connection connection = null;

    private final String host = "127.0.0.1";

    public boolean Login(String name, String password) throws SQLException, ClassNotFoundException {
        
        Class.forName("com.mysql.jdbc.Driver");

        Connection connection = DriverManager.getConnection("jdbc:mysql://" + host + ":3306/db_stu_score", "root", "3125883585jp");
        
        String sql = "SELECT * FROM tb_user WHERE name = ? AND password = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
   
        statement.setString(1, name);
        statement.setString(2, password);

        ResultSet resultSet = statement.executeQuery();

        boolean flag = resultSet.next();

        statement.close();
        connection.close();

        return flag;
    }

    public Object[][] Get_cource () throws ClassNotFoundException, SQLException {
        Object[][] table_data = null;
        List<Object[]> table_data_list = new ArrayList<>(); 
        Class.forName("com.mysql.jdbc.Driver");

        Connection connection = DriverManager.getConnection("jdbc:mysql://" + host + ":3306/db_stu_score", "root", "3125883585jp");
        
        String sql = "SELECT * FROM tb_cource;";
        Statement statement = connection.createStatement();

        ResultSet rs = statement.executeQuery(sql);

        int num = 0;
        while(rs.next())
        {
            num ++;
            String id = rs.getString("id");
            String name = rs.getString("name");
            table_data_list.add(new Object[]{num, id, name});
        }

        table_data = new Object[table_data_list.size()][];
        for (int i = 0; i < table_data_list.size(); i++) {
            table_data[i] = table_data_list.get(i);
        }

        statement.close();
        connection.close();

        return table_data;
    }

    public void add_cource (String id, String name) throws SQLException, ClassNotFoundException {
        
        Class.forName("com.mysql.jdbc.Driver");

        Connection connection = DriverManager.getConnection("jdbc:mysql://" + host + ":3306/db_stu_score", "root", "3125883585jp");
        

        
        String sql = "INSERT into tb_cource values (?,?,0,0,0,0); ";
        PreparedStatement statement = connection.prepareStatement(sql);
   
        statement.setString(1, id);
        statement.setString(2, name);

        statement.executeUpdate();

        statement.close();
        connection.close();
    }

    public void del_cource (String id) throws SQLException, ClassNotFoundException {
        
        Class.forName("com.mysql.jdbc.Driver");

        Connection connection = DriverManager.getConnection("jdbc:mysql://" + host + ":3306/db_stu_score", "root", "3125883585jp");
        
        String sql = "DELETE from tb_cource where id = ?; ";
        PreparedStatement statement = connection.prepareStatement(sql);
   
        statement.setString(1, id);

        statement.executeUpdate();

        statement.close();
        connection.close();
    }

    public Object[][] Get_statistic () throws ClassNotFoundException, SQLException {
        Object[][] table_data = null;
        List<Object[]> table_data_list = new ArrayList<>(); 
        Class.forName("com.mysql.jdbc.Driver");

        Connection connection = DriverManager.getConnection("jdbc:mysql://" + host + ":3306/db_stu_score", "root", "3125883585jp");
        
        String sql = "SELECT * FROM tb_cource;";
        Statement statement = connection.createStatement();

        ResultSet rs = statement.executeQuery(sql);

        int num = 0;
        while(rs.next())
        {
            num ++;
            String id = rs.getString("id");
            String name = rs.getString("name");
            int count = rs.getInt("count");
            float avg = rs.getInt("avg");
            int max = rs.getInt("max");
            int min = rs.getInt("min");
            table_data_list.add(new Object[]{num, id, name, count, avg, max, min});
        }

        table_data = new Object[table_data_list.size()][];
        for (int i = 0; i < table_data_list.size(); i++) {
            table_data[i] = table_data_list.get(i);
        }

        statement.close();
        connection.close();

        return table_data;
    } 

    public Object[][] Get_score () throws ClassNotFoundException, SQLException {
        Object[][] table_data = null;
        List<Object[]> table_data_list = new ArrayList<>(); 
        Class.forName("com.mysql.jdbc.Driver");

        Connection connection = DriverManager.getConnection("jdbc:mysql://" + host + ":3306/db_stu_score", "root", "3125883585jp");
        
        String sql = "SELECT * FROM tb_score;";
        Statement statement = connection.createStatement();

        ResultSet rs = statement.executeQuery(sql);

        
        while(rs.next())
        {
            
            String id=rs.getString("id");
            String name = rs.getString("name");
            String cource_id = rs.getString("cource_id");
            String score = rs.getString("score");
            table_data_list.add(new Object[]{id, cource_id,name, score});
        }

        table_data = new Object[table_data_list.size()][];
        for (int i = 0; i < table_data_list.size(); i++) {
            table_data[i] = table_data_list.get(i);
        }

        statement.close();
        connection.close();

        return table_data;
    }

    public void add_score(String id,  String cource_id, String name, String score)throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");

        Connection connection = DriverManager.getConnection("jdbc:mysql://" + host + ":3306/db_stu_score", "root", "3125883585jp");
        
        String sql = "INSERT into tb_score values (?,?,?,?); ";
        PreparedStatement statement = connection.prepareStatement(sql);
   
        statement.setString(1, id);
        statement.setString(2, cource_id);
        statement.setString(3, name);
        statement.setString(4, score);

        statement.executeUpdate();

        statement.close();
        connection.close();
    }


        

        
        
    public void del_score (String id) throws SQLException, ClassNotFoundException {
        
        Class.forName("com.mysql.jdbc.Driver");

        Connection connection = DriverManager.getConnection("jdbc:mysql://" + host + ":3306/db_stu_score", "root", "3125883585jp");
        
        String sql = "DELETE from tb_score where id = ?; ";
        PreparedStatement statement = connection.prepareStatement(sql);
   
        statement.setString(1,id);

        statement.executeUpdate();

        statement.close();
        connection.close();
    }



    public static JDBCHelper GetInstance() {
        if (_instance == null) {
            _instance = new JDBCHelper();
        } 
        return _instance;
    }
}
                
        

    
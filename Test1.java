import java.sql.*;   

class Test1
{
    public static void main(String[] args) 
    {
        try
        {
            Connection cobj = DriverManager.getConnection("path","username","password");

            Statement sobj = cobj.createStatement();        // 3

            ResultSet robj = sobj.executeQuery("select * from student");      // 4

            while(robj.next())          // 5
            {
                System.out.println("RNO : "+robj.getInt("rno"));
                System.out.println("Name : "+robj.getString("name"));
                System.out.println("City : "+robj.getString("City"));
            }
        }
        catch(Exception obj)  
        {}  
        }
        
    };
}
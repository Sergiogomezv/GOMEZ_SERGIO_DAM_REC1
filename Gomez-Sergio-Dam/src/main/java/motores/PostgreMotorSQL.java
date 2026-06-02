package motores;

import java.sql.DriverManager;

public class PostgreMotorSQL {
    private static final String URL =
            "jdbc:mariadb://database-1.cw6bcbrsda5l.us-east-1.rds.amazonaws.com:3306/admin";

    private static final String USER =
            "postgres";

    private static final String PASSWORD =
            "12345678";

    private static final String DRIVER =
            "org.mariadb.jdbc.Driver";

    public void MariaDBMotorSQL(){

        super(
                URL,
                USER,
                PASSWORD,
                DRIVER
        );
    }

    @Override
    public void connect(){

        try{

            Class.forName(driver);

            conn =
                    DriverManager.getConnection(
                            url,
                            user,
                            password
                    );

            System.out.println(
                    "CONEXIÓN OK");

        }catch (Exception e){

            System.out.println(
                    e.getMessage());
        }
    }
}


package Controller;

import java.sql.SQLException;

import model.beans.utilisateur;
import model.entity.UtilisateurDAO;

public class loginC {
    private final int id;
    private final String password;
    private final String type;
    public loginC(int id, String password, String type) {
        this.id = id;

        this.password = password;
        this.type = type;
    }
    public String getType() throws SQLException{
        UtilisateurDAO userD = new UtilisateurDAO();
        utilisateur user;
        user=userD.trouveUser(id);
        if (user==null ) {
            return "error1";
        }
        if(!password.equals(user.getPassword())){
            return "error2";
        }
        return user.getType().toUpperCase();

    }

}

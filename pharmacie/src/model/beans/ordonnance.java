package model.beans;

public class ordonnance {
    private int Id_ordonnance ;
    private int Idclient;
    private int id_medicament;
    private int qte;

    public ordonnance() {
    }

    public ordonnance(int id_ordonnance, int idclient) {
        super();
        Id_ordonnance = id_ordonnance;
        Idclient = idclient;
    }
    public int getId_ordonnance() {
        return Id_ordonnance;
    }
    public void setId_ordonnance(int id_ordonnance) {
        Id_ordonnance = id_ordonnance;
    }
    public int getIdclient() {
        return Idclient;
    }
    public void setIdclient(int idclient) {
        Idclient = idclient;
    }

    public int getId_medicament() {
        return id_medicament;
    }

    public int getQte() {
        return qte;
    }
}

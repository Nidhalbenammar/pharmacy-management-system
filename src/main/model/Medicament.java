
package Models;

public class Medicament {
    private int id;
    private String nom;
    private int qte;
    private String date;

    public Medicament(int id, String nom, int qte, String date) {
        this.id = id;
        this.nom = nom;
        this.qte = qte;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getQte() {
        return qte;
    }

    public void setQte(int qte) {
        this.qte = qte;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
    
    
}

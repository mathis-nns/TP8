package champollion;

import java.time.LocalDate;

public class Intervention {
    private LocalDate debut;
    private int heureDebut;
    private int duree;
    private boolean annulee = false;
    private final Salle lieu;
    private final UE matiere;
    private final Enseignant intervenant;
    private final TypeIntervention type;

     public Intervention(Salle lieu,UE matiere,Enseignant intervenant,LocalDate debut,int heureDebut,int duree,TypeIntervention type){
        this.lieu = lieu;
        this.matiere = matiere;
        this.intervenant = intervenant;
        this.debut = debut;
        this.heureDebut = heureDebut;
        this.duree = duree;
        this.type = type;
    }

     public LocalDate getDebut() {
         return debut;
     }

     public void setDebut(LocalDate debut) {
         this.debut = debut;
     }

     public int getHeureDebut() {
         return heureDebut;
     }

     public void setHeureDebut(int heureDebut) {
         this.heureDebut = heureDebut;
     }

     public int getDuree() {
         return duree;
     }

     public void setDuree(int duree) {
         this.duree = duree;
     }

     public boolean isAnnulee() {
         return annulee;
     }

     public void setAnnulee(boolean annulee) {
         this.annulee = annulee;
     }

     public Salle getLieu() {
         return lieu;
     }

     public UE getMatiere() {
         return matiere;
     }

     public Enseignant getIntervenant() {
         return intervenant;
     }

     public TypeIntervention getType() {
         return type;
     }

    
}

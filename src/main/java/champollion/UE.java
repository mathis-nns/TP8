package champollion;

public class UE {
    private final String myIntitule;
    private int heuresCM;
    private int heuresTD;
    private int heuresTP;

    public UE(String intitule) {
        this(intitule, 0, 0, 0);
    }

    public UE(String intitule, int heuresCM, int heuresTD, int heuresTP) {
        this.heuresCM=heuresCM;
        this.heuresTD=heuresTD;
        this.heuresTP=heuresTP;
        myIntitule = intitule;
    }

    public String getIntitule() {
        return myIntitule;
    }

    public int getHeuresCM() {
        return heuresCM;
    }

    public void setHeuresCM(int heuresCM) {
        this.heuresCM = heuresCM;
    }

    public int getHeuresTD() {
        return heuresTD;
    }

    public void setHeuresTD(int heuresTD) {
        this.heuresTD = heuresTD;
    }

    public int getHeuresTP() {
        return heuresTP;
    }

    public void setHeuresTP(int heuresTP) {
        this.heuresTP = heuresTP;
    }
}

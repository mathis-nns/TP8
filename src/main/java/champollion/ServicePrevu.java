package champollion;

public class ServicePrevu {
	private final Enseignant enseignant;
    private final UE ue;
	public int VolumeCM;
	public int VolumeTD;
	public int VolumeTP;
	
	public ServicePrevu(Enseignant enseignant, UE ue, int VolumeCM, int VolumeTD, int VolumeTP) {
		this.enseignant = enseignant;
        this.ue = ue;
        this.VolumeCM = VolumeCM;
        this.VolumeTD = VolumeTD;
        this.VolumeTP = VolumeTP;
    }
	public void ajouterHeures(int volumeCM, int volumeTD, int volumeTP) {
    this.VolumeCM += volumeCM;
    this.VolumeTD += volumeTD;
    this.VolumeTP += volumeTP;
}
	public Enseignant getEnseignant() {
		return enseignant;
	}
	public UE getUe() {
		return ue;
	}
	public int getVolumeCM() {
		return VolumeCM;
	}
	public void setVolumeCM(int volumeCM) {
		VolumeCM = volumeCM;
	}
	public int getVolumeTD() {
		return VolumeTD;
	}
	public void setVolumeTD(int volumeTD) {
		VolumeTD = volumeTD;
	}
	public int getVolumeTP() {
		return VolumeTP;
	}
	public void setVolumeTP(int volumeTP) {
		VolumeTP = volumeTP;
	}
	public int getVolumePour(TypeIntervention type) {
    if (type == TypeIntervention.CM) {
        return VolumeCM;
    } else if (type == TypeIntervention.TD) {
        return VolumeTD;
    } else {
        return VolumeTP;
    }
	}
	public double heuresEquivalentTD() {
        return VolumeCM * 1.5 + VolumeTD + VolumeTP * 0.75;
    }
}

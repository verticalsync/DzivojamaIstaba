package cc.vsync.dzivojamaistaba;

public class Playstation extends Konsole {
	private boolean vrAtbalsts;
	private boolean plusAbonements;
	private boolean dualSenseEdgePults;

	Playstation(String modelis, double cena, int atminasApjomsGB, boolean vrAtbalsts, boolean plusAbonements, boolean dualSenseEdgePults) {
		super(modelis, cena, atminasApjomsGB);
		this.vrAtbalsts = vrAtbalsts;
		this.plusAbonements = plusAbonements;
		this.dualSenseEdgePults = dualSenseEdgePults;
	}

	public String aprakstit() {
		return super.aprakstit() + "\nVR atbalsts: " + (vrAtbalsts ? "Jā" : "Nē")
				+ "\nPlayStation Plus abonements: " + (plusAbonements ? "Jā" : "Nē")
				+ "\nDualSense Edge pults: " + (dualSenseEdgePults ? "Jā" : "Nē");
	}

	public boolean atbalstaVR() {
		return vrAtbalsts;
	}

	public void iestatitVRAtbalstu(boolean vrAtbalsts) {
		this.vrAtbalsts = vrAtbalsts;
	}

	public boolean irPlusAbonements() {
		return plusAbonements;
	}

	public void iestatitPlusAbonementu(boolean plusAbonements) {
		this.plusAbonements = plusAbonements;
	}

	public boolean irDualSenseEdgePults() {
		return dualSenseEdgePults;
	}

	public void iestatitDualSenseEdgePulti(boolean dualSenseEdgePults) {
		this.dualSenseEdgePults = dualSenseEdgePults;
	}
}

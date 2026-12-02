package cc.vsync.dzivojamaistaba;

public class Xbox extends Konsole {
	private boolean gamePassAbonements;
	private boolean atraAtsaksana;
	private int papilduAtminaGB;

	Xbox(String modelis, double cena, int atminasApjomsGB, boolean gamePassAbonements, boolean atraAtsaksana, int papilduAtminaGB) {
		super(modelis, cena, atminasApjomsGB);
		this.gamePassAbonements = gamePassAbonements;
		this.atraAtsaksana = atraAtsaksana;
		this.papilduAtminaGB = papilduAtminaGB;
	}

	public boolean irGamePassAbonements() {
		return gamePassAbonements;
	}

	public void iestatitGamePassAbonementu(boolean gamePassAbonements) {
		this.gamePassAbonements = gamePassAbonements;
	}

	public boolean atbalstaAtruAtsaksanu() {
		return atraAtsaksana;
	}

	public void iestatitAtruAtsaksanu(boolean atraAtsaksana) {
		this.atraAtsaksana = atraAtsaksana;
	}

	public int noteiktPapilduAtminu() {
		return papilduAtminaGB;
	}

	public void iestatitPapilduAtminu(int papilduAtminaGB) {
		this.papilduAtminaGB = papilduAtminaGB;
	}
}

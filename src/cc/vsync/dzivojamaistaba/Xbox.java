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

	public boolean atbalstaAtruAtsaksanu() {
		return atraAtsaksana;
	}

	public int noteiktPapilduAtminu() {
		return papilduAtminaGB;
	}
}

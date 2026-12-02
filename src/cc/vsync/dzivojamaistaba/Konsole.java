package cc.vsync.dzivojamaistaba;

public class Konsole {
	private String modelis;
	private double cena;
	private int atminasApjomsGB;
	private boolean ieslegta;

	Konsole(String modelis, double cena, int atminasApjomsGB) {
		this.modelis = modelis;
		this.cena = cena;
		this.atminasApjomsGB = atminasApjomsGB;
	}

	public String noteiktModeli() {
		return modelis;
	}

	public double noteiktCenu() {
		return cena;
	}

	public int noteiktAtminasApjomu() {
		return atminasApjomsGB;
	}

	public boolean irIeslegta() {
		return ieslegta;
	}

	public void ieslegt() {
		ieslegta = true;
	}

	public void izslegt() {
		ieslegta = false;
	}
}

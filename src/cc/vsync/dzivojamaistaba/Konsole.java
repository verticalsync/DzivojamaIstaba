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

	public String aprakstit() {
		return String.format("Modelis: %s%nCena: %.2f EUR%nAtmiņa: %d GB%nStāvoklis: %s",
				modelis, cena, atminasApjomsGB, ieslegta ? "Ieslēgta" : "Izslēgta");
	}

	public String noteiktModeli() {
		return modelis;
	}

	public void iestatitModeli(String modelis) {
		this.modelis = modelis;
	}

	public double noteiktCenu() {
		return cena;
	}

	public void iestatitCenu(double cena) {
		this.cena = cena;
	}

	public int noteiktAtminasApjomu() {
		return atminasApjomsGB;
	}

	public void iestatitAtminasApjomu(int atminasApjomsGB) {
		this.atminasApjomsGB = atminasApjomsGB;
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

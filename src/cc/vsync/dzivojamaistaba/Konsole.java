package cc.vsync.dzivojamaistaba;

import java.util.ArrayList;

public class Konsole {
	private String modelis;
	private double cena;
	private int atminasApjomsGB;
	private boolean ieslegta;
	private String aktivaSpele;
	private final ArrayList<String> speles = new ArrayList<String>();
	private final ArrayList<Integer> speluIzmeri = new ArrayList<Integer>();

	Konsole(String modelis, double cena, int atminasApjomsGB) {
		this.modelis = modelis;
		this.cena = cena;
		this.atminasApjomsGB = atminasApjomsGB;
	}

	public String aprakstit() {
		return String.format("Modelis: %s%nCena: %.2f EUR%nAtmiņa: %d GB%nBrīvā atmiņa: %d GB%nStāvoklis: %s%nAktīvā spēle: %s",
				modelis, cena, atminasApjomsGB, noteiktBrivoAtminu(), ieslegta ? "Ieslēgta" : "Izslēgta",
				aktivaSpele == null ? "Nav" : aktivaSpele);
	}

	public long noteiktBrivoAtminu() {
		long atmina = atminasApjomsGB;
		for (int izmers : speluIzmeri) {
			atmina -= izmers;
		}
		return atmina;
	}

	public String[] noteiktSpeles() {
		return speles.toArray(new String[speles.size()]);
	}

	public int noteiktSpelesIzmeru(int indekss) {
		return speluIzmeri.get(indekss);
	}

	public boolean instaletSpeli(String nosaukums, int izmers) {
		if (nosaukums.trim().isEmpty() || nosaukums.contains(";") || nosaukums.contains("\n") || nosaukums.contains("\r")) return false;
		if (speles.contains(nosaukums) || izmers < 1 || izmers > noteiktBrivoAtminu()) return false;

		speles.add(nosaukums);
		speluIzmeri.add(izmers);
		return true;
	}

	public boolean palaistSpeli(String nosaukums) {
		if (!ieslegta || irPalaistaSpele() || !speles.contains(nosaukums)) return false;

		aktivaSpele = nosaukums;
		return true;
	}

	public boolean irPalaistaSpele() {
		return aktivaSpele != null;
	}

	public void apturetSpeli() {
		aktivaSpele = null;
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
		apturetSpeli();
	}
}

package cc.vsync.dzivojamaistaba;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

class FailuApstrade {
	static void saglabat(ArrayList<Object> konsoles) throws IOException {
		Path fails = Paths.get("konsoles.txt");
		ArrayList<String> rindas = new ArrayList<String>();
		for (Object objekts : konsoles) {
			Konsole konsole = (Konsole)objekts;
			String dati = konsole.noteiktModeli() + ";" + konsole.noteiktCenu() + ";"
					+ konsole.noteiktAtminasApjomu() + ";" + konsole.irIeslegta();
			String speles = "";
			String[] nosaukumi = konsole.noteiktSpeles();
			for (int i = 0; i < nosaukumi.length; i++) {
				speles += ";" + nosaukumi[i] + ";" + konsole.noteiktSpelesIzmeru(i);
			}

			if (objekts instanceof Playstation) {
				Playstation playstation = (Playstation)objekts;
				rindas.add("PlayStation;" + dati + ";" + playstation.atbalstaVR() + ";"
						+ playstation.irPlusAbonements() + ";" + playstation.irDualSenseEdgePults() + speles);
			} else {
				Xbox xbox = (Xbox)objekts;
				rindas.add("XBOX;" + dati + ";" + xbox.irGamePassAbonements() + ";"
						+ xbox.atbalstaAtruAtsaksanu() + ";" + xbox.noteiktPapilduAtminu() + speles);
			}
		}
		Files.write(fails, rindas);
	}

	static ArrayList<Object> ieladet() throws IOException {
		Path fails = Paths.get("konsoles.txt");
		ArrayList<Object> konsoles = new ArrayList<Object>();
		List<String> rindas;
		try {
			rindas = Files.readAllLines(fails);
		} catch (NoSuchFileException e) {
			return konsoles;
		}

		for (String rinda : rindas) {
			String[] dati = rinda.split(";", -1);
			if (dati.length < 8 || dati.length % 2 != 0) continue;

			String modelis = dati[1];
			double cena = Double.parseDouble(dati[2]);
			int atmina = Integer.parseInt(dati[3]);
			if (modelis.trim().isEmpty() || !(cena >= 0 && cena <= Double.MAX_VALUE) || atmina < 1) {
				continue;
			}
			boolean ieslegta = nolasitAtbildi(dati[4]);
			boolean pirmaIpasiba = nolasitAtbildi(dati[5]);
			boolean otraIpasiba = nolasitAtbildi(dati[6]);

			Konsole konsole;
			switch (dati[0]) {
			case "PlayStation":
				konsole = new Playstation(modelis, cena, atmina, pirmaIpasiba, otraIpasiba, nolasitAtbildi(dati[7]));
				break;
			case "XBOX":
				int papilduAtmina = Integer.parseInt(dati[7]);
				konsole = new Xbox(modelis, cena, atmina, pirmaIpasiba, otraIpasiba, papilduAtmina);
				break;
			default:
				continue;
			}

			if (ieslegta) konsole.ieslegt();
			for (int i = 8; i < dati.length; i += 2) {
				konsole.instaletSpeli(dati[i], Integer.parseInt(dati[i + 1]));
			}
			konsoles.add(konsole);
		}
		return konsoles;
	}

	private static boolean nolasitAtbildi(String vertiba) {
		if (vertiba.equals("true")) return true;
		return false;
	}
}

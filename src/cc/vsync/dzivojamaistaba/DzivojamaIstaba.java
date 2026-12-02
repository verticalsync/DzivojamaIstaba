package cc.vsync.dzivojamaistaba;

import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class DzivojamaIstaba {
	public static void main(String[] args) {
		ArrayList<Object> konsoles;
		try {
			konsoles = FailuApstrade.ieladet();
		} catch (NumberFormatException kluda) {
			JOptionPane.showMessageDialog(null, "Neizdevās ielādēt saglabātos datus!", "Kļūda", JOptionPane.ERROR_MESSAGE);
			return;
		}
		String[] darbibas = {"Jauna konsole", "Izsaukt metodi", "Konsoļu saraksts", "Dzēst konsoli", "Aizvērt"};
		String izvelne;

		do {
			izvelne = (String)JOptionPane.showInputDialog(null, "Izvēlies darbību!", "Dzīvojamā istaba",
					JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);
			if (izvelne == null) break;

			switch (izvelne) {
			case "Jauna konsole":
				Object konsole = izveidotKonsoli();
				if (konsole != null) {
					konsoles.add(konsole);
					JOptionPane.showMessageDialog(null, "Konsole pievienota!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
				}
				break;
			case "Izsaukt metodi":
				izsauktMetodi(konsoles);
				break;
			case "Konsoļu saraksts":
				apskatitKonsoles(konsoles);
				break;
			case "Dzēst konsoli":
				dzestKonsoli(konsoles);
				break;
			}
		} while (!izvelne.equals("Aizvērt"));

		try {
			FailuApstrade.saglabat(konsoles);
		} catch (IOException kluda) {
			JOptionPane.showMessageDialog(null, "Neizdevās saglabāt konsoļa datus!", "Kļūda", JOptionPane.ERROR_MESSAGE);
		}
	}

	private static Object izveidotKonsoli() {
		String[] veidi = {"PlayStation", "XBOX"};
		String veids = (String)JOptionPane.showInputDialog(null, "Izvēlies konsoles veidu!", "Jauna konsole",
				JOptionPane.QUESTION_MESSAGE, null, veidi, veidi[0]);
		if (veids == null) return null;

		String modelis;
		do {
			modelis = jautat("Norādi konsoles modeli!", "Jauna konsole");
			if (modelis == null) return null;
			modelis = modelis.trim();
			if (!modelis.isEmpty() && !modelis.contains(";") && !modelis.contains("\n") && !modelis.contains("\r")) break;
			JOptionPane.showMessageDialog(null, "Ievadi modeļa nosaukumu vienā rindā bez semikola!",
					"Brīdinājums", JOptionPane.WARNING_MESSAGE);
		} while (true);

		double cena = ievaditCenu();
		if (cena < 0) return null;

		int atminasApjomsGB = ievaditAtminu("Norādi konsoles atmiņu GB!", 1);
		if (atminasApjomsGB < 0) return null;

		if (veids.equals("PlayStation")) {
			String vrAtbilde = jautat("Vai konsole atbalsta VR?");
			if (vrAtbilde == null) return null;
			String plusAtbilde = jautat("Vai ir PlayStation Plus abonements?");
			if (plusAtbilde == null) return null;
			String pultsAtbilde = jautat("Vai ir DualSense Edge pults?");
			if (pultsAtbilde == null) return null;

			boolean vrAtbalsts = vrAtbilde.equals("Jā");
			boolean plusAbonements = plusAtbilde.equals("Jā");
			boolean dualSenseEdgePults = pultsAtbilde.equals("Jā");
			return new Playstation(modelis, cena, atminasApjomsGB, vrAtbalsts, plusAbonements, dualSenseEdgePults);
		}

		String gamePassAtbilde = jautat("Vai ir Game Pass abonements?");
		if (gamePassAtbilde == null) return null;
		String atsaksanasAtbilde = jautat("Vai konsole atbalsta Quick Resume?");
		if (atsaksanasAtbilde == null) return null;
		int papilduAtminaGB = ievaditAtminu("Norādi papildu atmiņu GB! Ja tās nav, ievadi 0.", 0);
		if (papilduAtminaGB < 0) return null;

		boolean gamePassAbonements = gamePassAtbilde.equals("Jā");
		boolean atraAtsaksana = atsaksanasAtbilde.equals("Jā");
		return new Xbox(modelis, cena, atminasApjomsGB, gamePassAbonements, atraAtsaksana, papilduAtminaGB);
	}

	private static double ievaditCenu() {
		while (true) {
			String ievade = jautat("Norādi konsoles cenu EUR!", "Jauna konsole");
			if (ievade == null) return -1;

			try {
				double cena = Double.parseDouble(ievade.trim().replace(',', '.'));
				if (cena >= 0 && cena <= Double.MAX_VALUE) return cena;
			} catch (NumberFormatException kluda) {
			}

			JOptionPane.showMessageDialog(null, "Ievadi cenu, kas ir vismaz 0 EUR!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
		}
	}

	private static int ievaditAtminu(String jautajums, int minimums) {
		while (true) {
			String ievade = jautat(jautajums, "Jauna konsole");
			if (ievade == null) return -1;

			try {
				int atmina = Integer.parseInt(ievade.trim());
				if (atmina >= minimums) return atmina;
			} catch (NumberFormatException kluda) {
			}

			JOptionPane.showMessageDialog(null, "Ievadi veselu skaitli, kas ir vismaz " + minimums + "!",
					"Brīdinājums", JOptionPane.WARNING_MESSAGE);
		}
	}

	private static String jautat(String jautajums, String virsraksts) {
		return JOptionPane.showInputDialog(null, jautajums, virsraksts, JOptionPane.QUESTION_MESSAGE);
	}

	private static String jautat(String jautajums) {
		String[] atbildes = {"Jā", "Nē"};
		int atbilde = JOptionPane.showOptionDialog(null, jautajums, "Apstiprinājums",
				JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, atbildes, atbildes[0]);
		if (atbilde == JOptionPane.CLOSED_OPTION) return null;
		return atbildes[atbilde];
	}

	private static void apskatitKonsoles(ArrayList<Object> konsoles) {
		if (konsoles.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Sarakstā vēl nav konsoļu!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		String saraksts = "";
		for (Object objekts : konsoles) {
			saraksts += aprakstitKonsoli(objekts) + "\n";
		}

		JOptionPane.showMessageDialog(null, saraksts, "Konsoļu saraksts", JOptionPane.INFORMATION_MESSAGE);
	}

	private static void dzestKonsoli(ArrayList<Object> konsoles) {
		int indekss = izveletiesKonsoli(konsoles, "Dzēst konsoli");
		if (indekss < 0) return;

		String apraksts = aprakstitKonsoli(konsoles.get(indekss));
		String apstiprinajums = jautat("Vai dzēst izvēlēto konsoli?\n" + apraksts);
		if (!"Jā".equals(apstiprinajums)) return;

		konsoles.remove(indekss);
		JOptionPane.showMessageDialog(null, "Konsole dzēsta!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
	}

	private static void izsauktMetodi(ArrayList<Object> konsoles) {
		int indekss = izveletiesKonsoli(konsoles, "Izsaukt metodi");
		if (indekss < 0) return;

		Konsole konsole = (Konsole)konsoles.get(indekss);
		String[] metodes = {"Ieslēgt", "Izslēgt", "Pārbaudīt stāvokli"};
		String metode = (String)JOptionPane.showInputDialog(null, "Izvēlies metodi!", "Izsaukt metodi",
				JOptionPane.QUESTION_MESSAGE, null, metodes, metodes[0]);
		if (metode == null) return;

		switch (metode) {
		case "Ieslēgt":
			konsole.ieslegt();
			break;
		case "Izslēgt":
			konsole.izslegt();
			break;
		}

		String stavoklis = konsole.irIeslegta() ? "Konsole ir ieslēgta." : "Konsole ir izslēgta.";
		JOptionPane.showMessageDialog(null, konsole.noteiktModeli() + "\n" + stavoklis,
				"Konsoles stāvoklis", JOptionPane.INFORMATION_MESSAGE);
	}

	private static int izveletiesKonsoli(ArrayList<Object> konsoles, String virsraksts) {
		if (konsoles.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Sarakstā vēl nav konsoļu!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
			return -1;
		}

		ArrayList<String> izveles = new ArrayList<String>();
		for (int i = 0; i < konsoles.size(); i++) {
			izveles.add((i + 1) + ". " + aprakstitKonsoli(konsoles.get(i)));
		}

		String izvele = (String)JOptionPane.showInputDialog(null, "Izvēlies konsoli!", virsraksts,
				JOptionPane.QUESTION_MESSAGE, null, izveles.toArray(), izveles.get(0));
		return izveles.indexOf(izvele);
	}

	private static String aprakstitKonsoli(Object objekts) {
		Konsole konsole = (Konsole)objekts;
		String veids = objekts instanceof Playstation ? "PlayStation" : "XBOX";
		return String.format("%s %s, %.2f EUR, %d GB",
				veids, konsole.noteiktModeli(), konsole.noteiktCenu(), konsole.noteiktAtminasApjomu());
	}
}

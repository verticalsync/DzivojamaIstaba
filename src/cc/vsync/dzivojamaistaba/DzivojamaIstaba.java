package cc.vsync.dzivojamaistaba;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class DzivojamaIstaba {
	public static void main(String[] args) {
		ArrayList<Object> konsoles = new ArrayList<Object>();
		String[] darbibas = {"Jauna konsole", "Konsoļu saraksts", "Dzēst konsoli", "Aizvērt"};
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
			case "Konsoļu saraksts":
				apskatitKonsoles(konsoles);
				break;
			case "Dzēst konsoli":
				dzestKonsoli(konsoles);
				break;
			}
		} while (!izvelne.equals("Aizvērt"));
	}

	private static Object izveidotKonsoli() {
		String[] veidi = {"PlayStation", "Xbox"};
		String veids = (String)JOptionPane.showInputDialog(null, "Izvēlies konsoles veidu!", "Jauna konsole",
				JOptionPane.QUESTION_MESSAGE, null, veidi, veidi[0]);
		if (veids == null) return null;

		String modelis;
		do {
			modelis = jautat("Norādi konsoles modeli!", "Jauna konsole");
			if (modelis == null) return null;
			modelis = modelis.trim();
			if (modelis.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Ievadi modeļa nosaukumu!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
			}
		} while (modelis.isEmpty());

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
		if (konsoles.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Sarakstā vēl nav konsoļu!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		ArrayList<String> izveles = new ArrayList<String>();
		for (int i = 0; i < konsoles.size(); i++) {
			izveles.add((i + 1) + ". " + aprakstitKonsoli(konsoles.get(i)));
		}

		String izvele = (String)JOptionPane.showInputDialog(null, "Izvēlies konsoli, kuru dzēst!", "Dzēst konsoli",
				JOptionPane.QUESTION_MESSAGE, null, izveles.toArray(), izveles.get(0));
		if (izvele == null) return;
		String apstiprinajums = jautat("Vai dzēst izvēlēto konsoli?\n" + izvele);
		if (!"Jā".equals(apstiprinajums)) return;

		konsoles.remove(izveles.indexOf(izvele));
		JOptionPane.showMessageDialog(null, "Konsole dzēsta!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
	}

	private static String aprakstitKonsoli(Object objekts) {
		Konsole konsole = (Konsole)objekts;
		String veids = objekts instanceof Playstation ? "PlayStation" : "Xbox";
		return String.format("%s %s, %.2f EUR, %d GB",
				veids, konsole.noteiktModeli(), konsole.noteiktCenu(), konsole.noteiktAtminasApjomu());
	}
}

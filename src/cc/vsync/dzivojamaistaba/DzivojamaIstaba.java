package cc.vsync.dzivojamaistaba;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class DzivojamaIstaba {
	public static void main(String[] args) {
		ArrayList<Object> konsoles = new ArrayList<Object>();
		String[] darbibas = {"Jauna konsole", "Konsoļu saraksts", "Iziet"};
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
					JOptionPane.showMessageDialog(null, "Konsole pievienota!");
				}
				break;
			case "Konsoļu saraksts":
				apskatitKonsoles(konsoles);
				break;
			}
		} while (!izvelne.equals("Iziet"));
	}

	private static Object izveidotKonsoli() {
		String[] veidi = {"PlayStation", "Xbox"};
		String veids = (String)JOptionPane.showInputDialog(null, "Izvēlies konsoles veidu!", "Jauna konsole",
				JOptionPane.QUESTION_MESSAGE, null, veidi, veidi[0]);
		if (veids == null) return null;

		String modelis;
		do {
			modelis = JOptionPane.showInputDialog("Norādi konsoles modeli!");
			if (modelis == null) return null;
			modelis = modelis.trim();
			if (modelis.isEmpty()) JOptionPane.showMessageDialog(null, "Ievadi modeļa nosaukumu!");
		} while (modelis.isEmpty());

		double cena = ievaditCenu();
		if (cena < 0) return null;

		int atminasApjomsGB = ievaditAtminu("Norādi konsoles atmiņu GB!", 1);
		if (atminasApjomsGB < 0) return null;

		if (veids.equals("PlayStation")) {
			Boolean vrAtbalsts = jautat("Vai konsole atbalsta VR?");
			if (vrAtbalsts == null) return null;
			Boolean plusAbonements = jautat("Vai ir PlayStation Plus abonements?");
			if (plusAbonements == null) return null;
			Boolean dualSenseEdgePults = jautat("Vai ir DualSense Edge pults?");
			if (dualSenseEdgePults == null) return null;

			return new Playstation(modelis, cena, atminasApjomsGB, vrAtbalsts, plusAbonements, dualSenseEdgePults);
		}

		Boolean gamePassAbonements = jautat("Vai ir Game Pass abonements?");
		if (gamePassAbonements == null) return null;
		Boolean atraAtsaksana = jautat("Vai konsole atbalsta Quick Resume?");
		if (atraAtsaksana == null) return null;
		int papilduAtminaGB = ievaditAtminu("Norādi papildu atmiņu GB! Ja tās nav, ievadi 0.", 0);
		if (papilduAtminaGB < 0) return null;

		return new Xbox(modelis, cena, atminasApjomsGB, gamePassAbonements, atraAtsaksana, papilduAtminaGB);
	}

	private static double ievaditCenu() {
		while (true) {
			String ievade = JOptionPane.showInputDialog("Norādi konsoles cenu EUR!");
			if (ievade == null) return -1;

			try {
				double cena = Double.parseDouble(ievade.trim().replace(',', '.'));
				if (cena >= 0 && cena <= Double.MAX_VALUE) return cena;
			} catch (NumberFormatException kluda) {
			}

			JOptionPane.showMessageDialog(null, "Ievadi cenu, kas ir vismaz 0 EUR!");
		}
	}

	private static int ievaditAtminu(String jautajums, int minimums) {
		while (true) {
			String ievade = JOptionPane.showInputDialog(jautajums);
			if (ievade == null) return -1;

			try {
				int atmina = Integer.parseInt(ievade.trim());
				if (atmina >= minimums) return atmina;
			} catch (NumberFormatException kluda) {
			}

			JOptionPane.showMessageDialog(null, "Ievadi veselu skaitli, kas ir vismaz " + minimums + "!");
		}
	}

	private static Boolean jautat(String jautajums) {
		String[] atbildes = {"Jā", "Nē"};
		int atbilde = JOptionPane.showOptionDialog(null, jautajums, "Jauna konsole",
				JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, atbildes, atbildes[0]);
		if (atbilde == JOptionPane.CLOSED_OPTION) return null;
		return atbilde == JOptionPane.YES_OPTION;
	}

	private static void apskatitKonsoles(ArrayList<Object> konsoles) {
		if (konsoles.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Sarakstā vēl nav konsoļu!");
			return;
		}

		String saraksts = "";
		for (Object objekts : konsoles) {
			Konsole konsole = (Konsole)objekts;
			String veids = objekts instanceof Playstation ? "PlayStation" : "Xbox";
			saraksts += String.format("%s %s, %.2f EUR, %d GB\n",
					veids, konsole.noteiktModeli(), konsole.noteiktCenu(), konsole.noteiktAtminasApjomu());
		}

		JOptionPane.showMessageDialog(null, saraksts.toString(), "Konsoļu saraksts", JOptionPane.INFORMATION_MESSAGE);
	}
}

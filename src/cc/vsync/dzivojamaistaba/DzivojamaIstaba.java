package cc.vsync.dzivojamaistaba;

import javax.swing.JOptionPane;

public class DzivojamaIstaba {
	public static void main(String[] args) {
		String[] darbibas = {"Apskatīt konsoļu veidus", "Iziet"};
		String izvelne;

		do {
			izvelne = (String)JOptionPane.showInputDialog(null, "Izvēlies darbību!", "Dzīvojamā istaba",
					JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);
			if (izvelne == null) break;

			switch (izvelne) {
			case "Apskatīt konsoļu veidus":
				JOptionPane.showMessageDialog(null, "PlayStation\nXbox", "Konsoļu veidi", JOptionPane.INFORMATION_MESSAGE);
				break;
			}
		} while (!izvelne.equals("Iziet"));
	}
}

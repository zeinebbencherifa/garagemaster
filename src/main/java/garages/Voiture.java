package garages;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.io.PrintStream;
import java.util.*;

@RequiredArgsConstructor
@ToString
public class Voiture {

	@Getter
	@NonNull
	private final String immatriculation;
	@ToString.Exclude
	private final List<Stationnement> myStationnements = new LinkedList<>();

	public void entreAuGarage(Garage g) throws IllegalStateException {
		if (estDansUnGarage()) {
			throw new IllegalStateException("La voiture est déjà dans un garage");
		}
		myStationnements.add(new Stationnement(this, g));
	}

	public void sortDuGarage() throws IllegalStateException {
		if (!estDansUnGarage()) {
			throw new IllegalStateException("La voiture n'est pas dans un garage");
		}
		// Le dernier stationnement est forcément le stationnement en cours
		myStationnements.get(myStationnements.size() - 1).terminer();
	}

	public Set<Garage> garagesVisites() {
		// LinkedHashSet : pas de doublons, ordre de première visite conservé
		Set<Garage> garages = new LinkedHashSet<>();
		for (Stationnement s : myStationnements) {
			garages.add(s.getGarageVisite());
		}
		return garages;
	}

	public boolean estDansUnGarage() {
		return !myStationnements.isEmpty()
			&& myStationnements.get(myStationnements.size() - 1).estEnCours();
	}

	public void imprimeStationnements(PrintStream out) {
		for (Garage g : garagesVisites()) {
			out.println(g + ":");
			for (Stationnement s : myStationnements) {
				if (s.getGarageVisite() == g) {
					out.println("\t" + s);
				}
			}
		}
	}
}

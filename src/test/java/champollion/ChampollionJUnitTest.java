package champollion;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;

	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");
	}

	@Test
	public void testNouvelEnseignantSansService() {
		assertEquals(0, untel.heuresPrevues(),
				"Un nouvel enseignant doit avoir 0 heures prévues");
	}

	@Test
	public void testAjouteHeures() {
		// 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml),
				"L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

		// 20h TD pour UML
		untel.ajouteEnseignement(uml, 0, 20, 0);

		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
				"L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");
	}

	@Test
public void testEnseignant() {
	untel.ajouteEnseignement(uml, 2, 10, 4); // 2*1.5 + 10 + 4*0.75 = 16
	assertEquals(16, untel.heuresPrevues());
	assertEquals(0, untel.heuresPrevuesPourUE(java));
}

@Test
public void testSalle() {
	Salle s = new Salle("B101", 30);
	assertEquals("B101", s.getIntitule());
	assertEquals(30, s.getCapacite());
}

@Test
public void testUE() {
	UE bd = new UE("BD", 10, 20, 15);
	assertEquals("BD", bd.getIntitule());
	assertEquals(10, bd.getHeuresCM());
}

@Test
public void testServicePrevu() {
	ServicePrevu sp = new ServicePrevu(untel, uml, 10, 20, 12);
	assertEquals(uml, sp.getUe());
	assertEquals(44.0, sp.heuresEquivalentTD());
}

@Test
public void testIntervention() {
	Salle s = new Salle("B101", 30);
	Intervention i = new Intervention(s, uml, untel, LocalDate.of(2026, 12, 11), 10, 2, TypeIntervention.TD);
	assertEquals(2, i.getDuree());
	assertFalse(i.isAnnulee());
}
}
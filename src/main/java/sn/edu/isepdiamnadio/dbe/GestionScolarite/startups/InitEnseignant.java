package sn.edu.isepdiamnadio.dbe.GestionScolarite.startups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.entities.Enseignant;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.repositories.EnseignantRepository;

@Component
public class InitEnseignant implements CommandLineRunner {
    @Autowired
    private EnseignantRepository enseignantRepository;    

    @Override
    public void run(String... args) throws Exception {
        System.out.println("######## Initialisation des enseignants");

        // Vérifier si la base de données est déjà initialisée
        if (enseignantRepository.count() > 0) {
            System.out.println("Base de données déjà initialisée avec des enseignants");
            return;
        }

        Enseignant enseignant1 = new Enseignant("Mbaye", "Abdoulaye", "Mathématiques, Physique");
        enseignantRepository.save(enseignant1);

        Enseignant enseignant2 = new Enseignant("Koundoul", "Birane", "Informatique, Programmation");
        enseignantRepository.save(enseignant2);

        Enseignant enseignant3 = new Enseignant("Ndiaye", "Alamine", "Anglais, Communication");
        enseignantRepository.save(enseignant3);

        Enseignant enseignant4 = new Enseignant("Diop", "Fatou", "Gestion, Marketing");
        enseignantRepository.save(enseignant4);

        System.out.println("######## " + enseignantRepository.count() + " enseignants initialisés");
    }
}

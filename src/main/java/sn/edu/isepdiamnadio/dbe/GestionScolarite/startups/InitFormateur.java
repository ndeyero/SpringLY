package sn.edu.isepdiamnadio.dbe.GestionScolarite.startups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.entities.Formateurs;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.repositories.FormateurRepository;

@Component
public class InitFormateur implements CommandLineRunner {
    @Autowired
    private FormateurRepository formateurRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("######## Initialisation des formateurs");

        // Vérifier si la base de données est déjà initialisée
        if (formateurRepository.count() > 0) {
            System.out.println("Base de données déjà initialisée avec des formateurs");
            return;
        }

        Formateurs formateur1 = new Formateurs("Fam", "Assane");
        formateurRepository.save(formateur1);

        Formateurs formateur2 = new Formateurs("Mbengue", "Alamine");
        formateurRepository.save(formateur2);

        Formateurs formateur3 = new Formateurs("Der", "Mouhamed");
        formateurRepository.save(formateur3);

        Formateurs formateur4 = new Formateurs("Sall", "Aissatou");
        formateurRepository.save(formateur4);

        System.out.println("######## " + formateurRepository.count() + " formateurs initialisés");
    }
}

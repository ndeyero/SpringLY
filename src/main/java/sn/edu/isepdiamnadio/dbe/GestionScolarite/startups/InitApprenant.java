package sn.edu.isepdiamnadio.dbe.GestionScolarite.startups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.entities.Apprenant;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.repositories.ApprenantRepository;

@Component
public class InitApprenant implements CommandLineRunner {
    @Autowired
    private ApprenantRepository apprenantRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("######## Initialisation des apprenants");

        // Vérifier si la base de données est déjà initialisée
        if (apprenantRepository.count() > 0) {
            System.out.println("Base de données déjà initialisée avec des apprenants");
            return;
        }

        Apprenant apprenant1 = new Apprenant("Diop", "Aliou", 2024);
        apprenantRepository.save(apprenant1);

        Apprenant apprenant2 = new Apprenant("Keita", "Omar", 2024);
        apprenantRepository.save(apprenant2);

        Apprenant apprenant3 = new Apprenant("Dieng", "Bineta", 2023);
        apprenantRepository.save(apprenant3);

        Apprenant apprenant4 = new Apprenant("Ba", "Moussa", 2024);
        apprenantRepository.save(apprenant4);

        Apprenant apprenant5 = new Apprenant("Sow", "Fatou", 2023);
        apprenantRepository.save(apprenant5);

        System.out.println("######## " + apprenantRepository.count() + " apprenants initialisés");
    }
}

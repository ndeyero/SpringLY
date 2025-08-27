package sn.edu.isepdiamnadio.dbe.GestionScolarite.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.entities.Enseignant;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.services.EnseignantService;

import java.util.List;

@RestController
@RequestMapping("/enseignants")
@CrossOrigin(origins = "*")
public class EnseignantController {
    @Autowired
    private EnseignantService enseignantService;
    
    @GetMapping
    public List<Enseignant> findAll(){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return enseignantService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enseignant> findById(@PathVariable int id){
        try {
            Enseignant enseignant = enseignantService.findById(id);
            return ResponseEntity.ok(enseignant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<Enseignant> create(@RequestBody Enseignant enseignant){
        enseignantService.save(enseignant);
        return ResponseEntity.ok(enseignant);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Enseignant> update(@PathVariable int id, @RequestBody Enseignant enseignantDetails){
        try {
            Enseignant updatedEnseignant = enseignantService.updateEnseignant(id, enseignantDetails);
            return ResponseEntity.ok(updatedEnseignant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id){
        try {
            enseignantService.deleteEnseignantById(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

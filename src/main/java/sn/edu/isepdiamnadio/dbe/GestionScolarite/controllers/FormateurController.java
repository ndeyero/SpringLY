package sn.edu.isepdiamnadio.dbe.GestionScolarite.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.entities.Formateurs;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.services.FormateurService;

import java.util.List;

@RestController
@RequestMapping("/formateurs")
@CrossOrigin(origins = "*")
public class FormateurController {
    @Autowired
    private FormateurService formateurService;
    
    @GetMapping
    public List<Formateurs> findAll(){
        return formateurService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Formateurs> findById(@PathVariable int id){
        try {
            Formateurs formateur = formateurService.findById(id);
            return ResponseEntity.ok(formateur);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<Formateurs> create(@RequestBody Formateurs formateurs){
        formateurService.save(formateurs);
        return ResponseEntity.ok(formateurs);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Formateurs> update(@PathVariable int id, @RequestBody Formateurs formateurDetails){
        try {
            Formateurs updatedFormateur = formateurService.updateFormateur(id, formateurDetails);
            return ResponseEntity.ok(updatedFormateur);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id){
        try {
            formateurService.deleteFormateurById(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
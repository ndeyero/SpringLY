package sn.edu.isepdiamnadio.dbe.GestionScolarite.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.entities.Apprenant;
import sn.edu.isepdiamnadio.dbe.GestionScolarite.services.ApprenantService;

import java.util.List;

@RestController
@RequestMapping("/apprenants")
<<<<<<< HEAD
@CrossOrigin("http://localhost:4200")
=======
@CrossOrigin(origins = "*")
>>>>>>> e849848 (Spring)
public class ApprenantController {
    @Autowired
    private ApprenantService apprenantService;
    
    @GetMapping
    public List<Apprenant> findAll(){

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return apprenantService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Apprenant> findById(@PathVariable int id){
        try {
            Apprenant apprenant = apprenantService.findById(id);
            return ResponseEntity.ok(apprenant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<Apprenant> create(@RequestBody Apprenant apprenant){
        apprenantService.save(apprenant);
        return ResponseEntity.ok(apprenant);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Apprenant> update(@PathVariable int id, @RequestBody Apprenant apprenantDetails){
        try {
            Apprenant updatedApprenant = apprenantService.updateApprenant(id, apprenantDetails);
            return ResponseEntity.ok(updatedApprenant);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id){
        try {
            apprenantService.deleteApprenantById(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

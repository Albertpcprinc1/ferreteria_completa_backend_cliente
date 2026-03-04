package com.gestion.ferreteria_completa.ferreteria_completa.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gestion.ferreteria_completa.ferreteria_completa.exception.resourcenotfoundexception;
import com.gestion.ferreteria_completa.ferreteria_completa.model.Cliente;
import com.gestion.ferreteria_completa.ferreteria_completa.repository.clienterepository;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/v1")
public class clientecontroller {


    @Autowired
    private clienterepository clienterepository;

    @GetMapping("/clientes")
    public List<Cliente> listarclientes(){
        return clienterepository.findAll();

    }

    @PostMapping("/clientes")
    public Cliente guardarcliente(@RequestBody Cliente cliente){
        return clienterepository.save(cliente); 

    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<Cliente> listarclienteporid(@PathVariable Long id){
        Cliente cliente = clienterepository.findById(id)
        .orElseThrow(() -> new resourcenotfoundexception("El CLiente con ese ID no existe :" + id));
        return ResponseEntity.ok(cliente);

    }
    @PutMapping("clientes/{id}")
    public ResponseEntity<Cliente> actualizarcliente(@PathVariable Long id, @RequestBody Cliente clienterequest){
        Cliente cliente = clienterepository.findById(id)
        .orElseThrow(() -> new resourcenotfoundexception("El CLiente con ese ID no existe :" + id));
        
        cliente.setNombre(clienterequest.getNombre());
        cliente.setApellido(clienterequest.getApellido());
        cliente.setEmail(clienterequest.getEmail());

        Cliente clienteactualizado = clienterepository.save(cliente);
        return ResponseEntity.ok(clienteactualizado);
    }

    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<Map<String,Boolean>> eliminarcliente(@PathVariable Long id){
            Cliente cliente = clienterepository.findById(id)
            .orElseThrow(() -> new resourcenotfoundexception("El CLiente con ese ID no existe :" + id));

            clienterepository.delete(cliente);
            Map<String,Boolean> response = new HashMap<>();
            response.put("deleted",Boolean.TRUE);
            return ResponseEntity.ok(response);

    }












}

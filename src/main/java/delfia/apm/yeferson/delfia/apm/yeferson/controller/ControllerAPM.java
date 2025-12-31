package delfia.apm.yeferson.delfia.apm.yeferson.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import delfia.apm.yeferson.delfia.apm.yeferson.model.ModelAPM;
import delfia.apm.yeferson.delfia.apm.yeferson.service.ServiceAPM;  // Asegúrate de tener el paquete correcto para tu servicio

@RestController
@RequestMapping("/api")
public class ControllerAPM {

    @Autowired
    private ServiceAPM myService;

    @GetMapping("/data")
    public ResponseEntity<ModelAPM> getData() {
        ModelAPM data = myService.getData();
        return ResponseEntity.ok(data);
    }

    @PostMapping("/data")
    public ResponseEntity<ModelAPM> createData(@RequestBody ModelAPM model) {
        ModelAPM createdData = myService.createData(model);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdData);
    }
}

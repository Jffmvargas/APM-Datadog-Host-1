package delfia.apm.yeferson.delfia.apm.yeferson.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import delfia.apm.yeferson.delfia.apm.yeferson.Repository.APMRepository;
import delfia.apm.yeferson.delfia.apm.yeferson.model.ModelAPM;

@Service
public class ServiceAPM {

    @Autowired
    private APMRepository myRepository;

    public ModelAPM getData() {
        return myRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Data not found"));
    }

    public ModelAPM createData(ModelAPM model) {
        return myRepository.save(model);
    }
}

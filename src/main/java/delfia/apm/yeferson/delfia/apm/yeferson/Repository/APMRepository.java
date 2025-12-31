package delfia.apm.yeferson.delfia.apm.yeferson.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import delfia.apm.yeferson.delfia.apm.yeferson.model.ModelAPM;

@Repository
public class APMRepository {

    private final Map<Long, ModelAPM> database = new HashMap<>();

    public Optional<ModelAPM> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    public ModelAPM save(ModelAPM model) {
        database.put(model.getId(), model);
        return model;
    }
}

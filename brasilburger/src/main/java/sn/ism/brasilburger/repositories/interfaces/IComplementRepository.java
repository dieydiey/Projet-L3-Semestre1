package sn.ism.brasilburger.repositories.interfaces;

import sn.ism.brasilburger.entity.Complement;
import java.util.List;

public interface IComplementRepository extends IRepository<Complement, Integer> {
    List<Complement> findByType(String type);
    boolean toggleArchive(Integer id);
    List<Complement> findActifs();
}
package sn.ism.brasilburger.services.interfaces;

import sn.ism.brasilburger.entity.Burger;
import java.util.List;

public interface IBurgerService {
    boolean creerBurger(String nom, double prix, String image);
    public boolean existeNom(String nom);
    Burger obtenirBurger(int id);
    List<Burger> listerTousBurgers();
    List<Burger> listerBurgersActifs();
    public Burger rechercherBurger(String nom);
    boolean modifierBurger(int id, String nom, double prix, String image);
    boolean archiverBurger(int id);
    boolean restaurerBurger(int id);
}


package dao;

import beans.CentroForense;

import java.util.ArrayList;

public abstract class AbstractDAO<C> {
    public abstract void delete(int id);

    public abstract CentroForense find(int id);

    public abstract ArrayList<CentroForense> findAll();

    public abstract ArrayList<CentroForense> findByGenero(String genero);

    public abstract ArrayList<CentroForense> findByDirector(String director);

    public abstract void findDetallePeliculaByPelicula(int idCentroforense);
}

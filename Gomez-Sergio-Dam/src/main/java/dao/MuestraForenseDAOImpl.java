package dao;

import beans.CentroForense;
import beans.MuestraForense;
import motores.MotorSQL;

import java.sql.ResultSet;
import java.util.ArrayList;

public class MuestraForenseDAOImpl extends AbstractDAO<MuestraForense> {

    @Override
    public void delete(int id) {

    }

    @Override
    public CentroForense find(int id) {
        return null;
    }

    @Override
    public ArrayList<CentroForense> findAll() {
        return null;
    }

    @Override
    public ArrayList<CentroForense> findByGenero(String genero) {
        return null;
    }

    @Override
    public ArrayList<CentroForense> findByDirector(String director) {
        return null;
    }

    @Override
    public void findDetallePeliculaByPelicula(int idPelicula) {

    }
}

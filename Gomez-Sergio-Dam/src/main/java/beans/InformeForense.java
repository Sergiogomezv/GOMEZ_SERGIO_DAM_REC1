package beans;

public class InformeForense {
private long id;
private String adnPositivo;
private String nivelRiesgo;
private String conculsion;
private int muestraID;
private String autorExamen;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getAdnPositivo() {
        return adnPositivo;
    }

    public void setAdnPositivo(String adnPositivo) {
        this.adnPositivo = adnPositivo;
    }

    public String getNivelRiesgo() {
        return nivelRiesgo;
    }

    public void setNivelRiesgo(String nivelRiesgo) {
        this.nivelRiesgo = nivelRiesgo;
    }

    public String getConculsion() {
        return conculsion;
    }

    public void setConculsion(String conculsion) {
        this.conculsion = conculsion;
    }

    public int getMuestraID() {
        return muestraID;
    }

    public void setMuestraID(int muestraID) {
        this.muestraID = muestraID;
    }

    public String getAutorExamen() {
        return autorExamen;
    }

    public void setAutorExamen(String autorExamen) {
        this.autorExamen = autorExamen;
    }
}

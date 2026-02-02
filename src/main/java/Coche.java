import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collation = "coches")
public class Coche {
    @Id
    private String id;
    private String marca;
    private String modelo;
    private int cv;
    private boolean electrico;

    public Coche(){

    }
    @Override
    public String toString(){
        return String.format("Coche [Marca=%s, Modelo=%s, CV=%d, Eléctrico=%s]",
                marca,modelo,cv,electrico);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCv() {
        return cv;
    }

    public void setCv(int cv) {
        this.cv = cv;
    }

    public boolean isElectrico() {
        return electrico;
    }

    public void setElectrico(boolean electrico) {
        this.electrico = electrico;
    }
}

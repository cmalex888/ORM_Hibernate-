
package orm_hibernate_productos;

import jakarta.persistence.*;

@Entity
@Table(name="productos")    
public class productos {
    
    @Id
    @Column(name="iditem")
    private int iditem;
    
    @Column(name="Referencia")
    private String referencia;
    
    @Column(name="Descripcion")
    private String descripcion;
        
    @Column(name="Unidad_medida")
    private String unidad_medida;
    
    @Column(name="Valor_uni")
    private int valor;

    public productos(String referencia, String descripcion, String unidad_medida, int valor) {
        this.referencia = referencia;
        this.descripcion = descripcion;
        this.unidad_medida = unidad_medida;
        this.valor = valor;
    }
    
    

    public productos() {
    }

    public int getIditem() {
        return iditem;
    }

    public void setIditem(int iditem) {
        this.iditem = iditem;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUnidad_medida() {
        return unidad_medida;
    }

    public void setUnidad_medida(String unidad_medida) {
        this.unidad_medida = unidad_medida;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "productos{" + "iditem=" + iditem + ", referencia=" + referencia + ", descripcion=" + descripcion + ", unidad_medida=" + unidad_medida + ", valor=" + valor + '}';
    }
    
    
    
    
    
    
    
}

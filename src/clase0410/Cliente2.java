/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase0410;

/**
 *
 * @author juanh
 */
public class Cliente2 {
    private Integer codigo;
    private Integer nohabitacion;
    private Integer precio;

    public Cliente2(Integer codigo, Integer nohabitacion, Integer precio) {
        this.codigo = codigo;
        this.nohabitacion = nohabitacion;
        this.precio = precio;
    }

    /**
     * @return the codigo
     */
    public Integer getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    /**
     * @return the nohabitacion
     */
    public Integer getNohabitacion() {
        return nohabitacion;
    }

    /**
     * @param nohabitacion the nohabitacion to set
     */
    public void setNohabitacion(Integer nohabitacion) {
        this.nohabitacion = nohabitacion;
    }

    /**
     * @return the precio
     */
    public Integer getPrecio() {
        return precio;
    }

    /**
     * @param precio the precio to set
     */
    public void setPrecio(Integer precio) {
        this.precio = precio;
    }
}

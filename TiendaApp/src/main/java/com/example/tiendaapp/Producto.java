package com.example.tiendaapp;

import javafx.beans.property.*;
import java.io.Serializable;



public class Producto implements Serializable {
    private static final long serialVersionUID = 1L; // Recomendado
    // Tus atributos, constructor, getters y setters aquí...



    private StringProperty tipo; // Pantalón, Playera, Vestido, Zapatos, Zapatillas
    private StringProperty marca;
    private StringProperty color;
    private StringProperty talla;
    private DoubleProperty precio;
    private IntegerProperty cantidad;
    private StringProperty detalleEspecifico; // Bolsas, Cuello, Diseño, etc.

    public Producto(String tipo, String marca, String color, String talla, double precio, int cantidad, String detalleEspecifico) {
        this.tipo = new SimpleStringProperty(tipo);
        this.marca = new SimpleStringProperty(marca);
        this.color = new SimpleStringProperty(color);
        this.talla = new SimpleStringProperty(talla);
        this.precio = new SimpleDoubleProperty(precio);
        this.cantidad = new SimpleIntegerProperty(cantidad);
        this.detalleEspecifico = new SimpleStringProperty(detalleEspecifico);
    }

    // Getters y Properties necesarios para TableView
    public String getTipo() { return tipo.get(); }
    public StringProperty tipoProperty() { return tipo; }
    public String getMarca() { return marca.get(); }
    public StringProperty marcaProperty() { return marca; }
    public String getColor() { return color.get(); }
    public StringProperty colorProperty() { return color; }
    public String getTalla() { return talla.get(); }
    public StringProperty tallaProperty() { return talla; }
    public double getPrecio() { return precio.get(); }
    public DoubleProperty precioProperty() { return precio; }
    public int getCantidad() { return cantidad.get(); }
    public IntegerProperty cantidadProperty() { return cantidad; }
    public String getDetalleEspecifico() { return detalleEspecifico.get(); }
    public StringProperty detalleEspecificoProperty() { return detalleEspecifico; }

    // Método útil para obtener el subtotal de este producto específico
    public double getSubtotal() {
        return getPrecio() * getCantidad();
    }

}

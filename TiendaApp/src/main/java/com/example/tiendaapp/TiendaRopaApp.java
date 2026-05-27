package com.example.tiendaapp;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class TiendaRopaApp extends Application {


    public void cargarDatos(String archivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            ArrayList<Producto> listaCargada = (ArrayList<Producto>) ois.readObject();
            data.clear();
            data.addAll(listaCargada);
            System.out.println("Datos cargados exitosamente.");
        } catch (Exception e) {
            System.out.println("No se encontró archivo previo o está vacío.");
        }
    }


    public void guardarDatos(String archivo) {
        // Convertimos el ObservableList a un ArrayList estándar para serializarlo
        ArrayList<Producto> listaGuardar = new ArrayList<>(data);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(listaGuardar);
            System.out.println("Datos guardados exitosamente.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }






    private TableView<Producto> table = new TableView<>();
    private ObservableList<Producto> data = FXCollections.observableArrayList();






    private void actualizarTotal(Label lbl) {
        double total = 0;
        for (Producto p : data) {
            total += p.getPrecio() * p.getCantidad();
        }
        lbl.setText(String.format("Total General: $%.2f", total));
    }

    @Override
    public void start(Stage stage) {
        
        stage.setTitle("Gestión Tienda de Ropa - Femenina/Masculina");

        // --- Configuración de la Tabla ---
        TableColumn<Producto, String> tipoCol = new TableColumn<>("Tipo");
        tipoCol.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        TableColumn<Producto, String> marcaCol = new TableColumn<>("Marca");
        marcaCol.setCellValueFactory(new PropertyValueFactory<>("marca"));

        TableColumn<Producto, String> colorCol = new TableColumn<>("Color");
        colorCol.setCellValueFactory(new PropertyValueFactory<>("color"));

        TableColumn<Producto, String> tallaCol = new TableColumn<>("Talla");
        tallaCol.setCellValueFactory(new PropertyValueFactory<>("talla"));

        TableColumn<Producto, Double> precioCol = new TableColumn<>("Precio");
        precioCol.setCellValueFactory(new PropertyValueFactory<>("precio"));

        TableColumn<Producto, Integer> cantCol = new TableColumn<>("Cant.");
        cantCol.setCellValueFactory(new PropertyValueFactory<>("cantidad"));

        TableColumn<Producto, String> detalleCol = new TableColumn<>("Detalles (Bolsas/Cuello/Diseño)");
        detalleCol.setCellValueFactory(new PropertyValueFactory<>("detalleEspecifico"));

        table.getColumns().addAll(tipoCol, marcaCol, colorCol, tallaCol, precioCol, cantCol, detalleCol);
        table.setItems(data);

        // --- Formulario de Entrada ---
        ComboBox<String> comboTipo = new ComboBox<>();
        comboTipo.getItems().addAll("Pantalón", "Playera", "Vestido", "Zapatos", "Zapatillas");
        comboTipo.setPromptText("Tipo");

        TextField txtMarca = new TextField(); txtMarca.setPromptText("Marca");
        TextField txtColor = new TextField(); txtColor.setPromptText("Color");
        TextField txtTalla = new TextField(); txtTalla.setPromptText("Talla");
        TextField txtPrecio = new TextField(); txtPrecio.setPromptText("Precio");
        TextField txtCant = new TextField(); txtCant.setPromptText("Cantidad");
        TextField txtDetalle = new TextField(); txtDetalle.setPromptText("Detalle (ej. 4 bolsas)");

        Button btnAgregar = new Button("Agregar Producto");
        Label lblTotal = new Label();
        btnAgregar.setOnAction(e -> {
            data.add(new Producto(
                    comboTipo.getValue(),
                    txtMarca.getText(),
                    txtColor.getText(),
                    txtTalla.getText(),
                    Double.parseDouble(txtPrecio.getText()),
                    Integer.parseInt(txtCant.getText()),
                    txtDetalle.getText()
            ));


            // --- AGREGAR ESTO PARA ACTUALIZAR EL TOTAL ---
            actualizarTotal(lblTotal);

            // Limpiar campos
            txtMarca.clear(); txtColor.clear(); txtTalla.clear();
            txtPrecio.clear(); txtCant.clear(); txtDetalle.clear();

        });



        HBox form = new HBox(10);
        form.setPadding(new Insets(10));
        form.getChildren().addAll(comboTipo, txtMarca, txtColor, txtTalla, txtPrecio, txtCant, txtDetalle, btnAgregar);

        // --- Layout Principal ---
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        vbox.getChildren().addAll(new Label("Inventario de Ropa"), table, form, lblTotal);

        Scene scene = new Scene(vbox, 1000, 600);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

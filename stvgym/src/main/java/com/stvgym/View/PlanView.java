package com.stvgym.View;



import com.stvgym.model.Cliente;
import com.stvgym.model.Plan;
import com.stvgym.model.PlanEstandar;
import com.stvgym.model.PlanPremium;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class PlanView {
    
    private planController controller;
    private TableView<Plan> tablaPlanes;
    private TableView<Cliente> tablaCliente;



    private ComboBox<String> cmbTipo;
    private TextField txtPrecio;
    private TextField txtCodigo;
    private TextField txtMeses;
    private ComboBox<String> cmbEstado;

    private TextField txtRutCliente;
    private TextField txtNombreCliente;
    private TextField txtCorreoCliente;
    private TextField txtTelefonoCliente;

    private VBox panelEstandar;
    private CheckBox chkAccesoZumba;
    private CheckBox chkAccesoTinaja;

    private VBox panelPremium;
    private CheckBox chkHayEntrenador;
    private CheckBox chkAccesoChancha;
     private TextField txtRut;
     private TextField txtNombre;
     private TextField txtTelefono;
private TextField txtCorreo;
    private Label lblEstado;

    private int idPlanSeleccionado = -1;
    private int idClienteSeleccionado = -1;

    public PlanView(){
        controller = new planController();

    }
    public Scene crearEscena(){

        VBox panelFormulario = crearPanelFormulario();

        VBox panelTablas = crearPanelTablas();

        HBox.setHgrow(panelTablas, Priority.ALWAYS);
        
        HBox raiz = new HBox(20,panelFormulario,panelTablas);
        raiz.setPadding(new Insets(20));

        cargarDatosEnTablas();

        return new Scene(raiz,1120,650);

    }
    private VBox crearPanelFormulario(){
        Label lblTitulo = new Label("STVGym - Gestion de Suscripciones");
        lblTitulo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");

        //datos cliente

        Label lblSeccionCliente = new Label("Datos del cliente");
        lblSeccionCliente.setStyle("-fx-font-weight: bold;");

        txtRut = new TextField();
        txtRut.setPromptText("Ej: 11.111.111-1");

        txtNombre = new TextField();
        txtNombre.setPromptText("Ej: Esteban");

        txtTelefono = new TextField();
        txtTelefono.setPromptText("Ej: +56012345678");

        txtCorreo = new TextField();
        txtCorreo.setPromptText("Ej: correo@gmail.com");

        GridPane gridCliente = new GridPane();
        gridCliente.setHgap(8);
        gridCliente.setVgap(6);
        gridCliente.add(new Label("Rut: "), 0, 0);
        gridCliente.add(txtRut, 0, 1);
        gridCliente.add(new Label("Nombre: "), 1, 0);
        gridCliente.add(txtNombre, 1,1 );
        gridCliente.add(new Label("Telefono: "), 0,2);
        gridCliente.add(txtTelefono, 0 ,3 );
        gridCliente.add(new Label("Correo: "),1 ,3);
        gridCliente.add(txtCorreo, 1, 3);

        //datos plan
        Label lblSeccionPlan = new Label("Datos del plan");
        lblSeccionPlan.setStyle("-fx-font-weeight: bold;");

        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("ESTANDAR", "PREMIUM");
        cmbTipo.setValue("ESTANDAR");
        cmbTipo.setMaxWidth(Double.MAX_VALUE);

        txtCodigo = new TextField();
        txtCodigo.setPromptText("Ej: USR-001"); 

        txtPrecio = new TextField();
        txtPrecio.setPromptText("Ej: 20000");

        txtMeses = new TextField();
        txtMeses.setPromptText("Ej: 3");

        cmbEstado = new ComboBox<>();
        cmbEstado.getItems().addAll("Pagado", "Renovado", "Por pagar");
        cmbEstado.setValue("Pagado");
        cmbEstado.setMaxWidth(Double.MAX_VALUE);

        GridPane gridPlan = new GridPane();
        gridPlan.setHgap(8);
        gridPlan.setVgap(6);
        gridPlan.add(new Label("Tipo de plan: "), 0, 0);
        gridPlan.add(cmbTipo, 0,1 );
        gridPlan.add(new Label("Codigo: "), 1, 0);
        gridPlan.add(txtCodigo, 1, 1);
        gridPlan.add(new Label("Precio base ($): "), 0,2 );
        gridPlan.add(txtPrecio, 0 ,3);
        gridPlan.add(new Label("Meses: ") , 1, 2);
        gridPlan.add(txtMeses, 1 ,3);

        //subpanel estandar
        chkAccesoZumba = new CheckBox("Accesoa Zumba (+$20.000)");
        chkAccesoTinaja = new CheckBox("Acceso a Tinaja (+$15.000)");
        panelEstandar = new VBox(6, chkAccesoZumba, chkAccesoTinaja);

        //subpanel premium
        chkHayEntrenador = new CheckBox("Incluye Entrendaor (+$40.000)");
        chkAccesoChancha = new CheckBox("Acceso a Cancha (+$15.000)");
        panelPremium = new VBox(6, chkHayEntrenador, chkAccesoChancha);

        actualizarVisibilidadTipo();
        cmbTipo.setOnAction(e -> { actualizarVisibilidadTipo();});
        
        Button btnGuardar = new Button("Guardar");
        Button btnActualizar = new Button("Actualizar"); 
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");
        Button btnBoleta = new Button("Boleta");
        
        btnGuardar.setOnAction(e -> accionGuardar());
        btnActualizar.setOnAction(e -> accionActualizar());
        btnEliminar.setOnAction(e -> accionEliminar());
        btnLimpiar.setOnAction(e -> limpiarFormulario());
        btnBoleta.setOnAction(e -> accionMostrarBoleta());

        HBox filaBotones = new HBox(6, btnGuardar, btnActualizar, btnEliminar, btnEliminar, btnBoleta);

        lblEstado = new Label("listo. ");
        lblEstado.setWrapText(true);

        VBox panel = new VBox(8, lblTitulo, lblSeccionCliente, gridCliente, new Separator(), lblSeccionPlan, gridPlan, new Label("Estado del pago: "), cmbEstado, panelEstandar, panelPremium, filaBotones);
        panel.setPrefWidth(360);
        return panel;

    }

    private VBox crearPanelTablas(){


    }

    private void seleccionarClienteEnTabla(){
        for (Cliente c : TablaClientes.getItems()) {
            if (c.getId() == idCliente) {
                tablaCliente.getSelectionModel().select(c);
                txtRut.setText(c.getRut());

            }
        }


    }
    private void actualizarVisibilidadTipo(){


    }
    private void accionGuardar(){


    }
    private void accionActualizar(){
        if (idPlanSeleccionado == -1) {
            lblEstado.setText("Selecciona primero una suscripcion en la tabla");
            return ;
        }
        try {
            Cliente cliente = construirClienteDesdeFormulario();
            cliente.setId(idClienteSeleccionado);
            
            Plan plan = construirPlanDesdeFormulario();
            plan.setId(idPlanSeleccionado);
            plan.setId(idClienteSeleccionado);

            controller.actualizarSuscripcion(cliente, plan);
            cargarDatosEnTablas();
            lblEstado.setText("Listo para actualizar");
        } catch (Exception e) {
            lblEstado.setText("Error al actualizar: " + e.getMessage());
        }


    }
    private void accionEliminar(){
        if (idPlanSeleccionado == -1) {
            lblEstado.setText("Selecciona primero una suscripcion en la tabla");
            return ;
        }
        controller.eliminarPlan(idPlanSeleccionado);
        cargarDatosEnTablas();
        lblEstado.setText("listo para eliminar");


    }
    private void accionMostrarBoleta(){
        Plan seleccionado = tablaPlanes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblEstado.setText("Selecciona una suscripcion para ver su boleta");
            return;
            
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Boleta STVgym");
        alert.setHeaderText("Detalle suscripcion - " + seleccionado.getCodigo());
        alert.setContentText(seleccionado.BoletaDelGym() + "\nTotal a pagar: $" + seleccionado.calcularCostofinal());
        alert.showAndWait();

    }
    private Cliente construirClienteDesdeFormulario(){
        if (txtRut.getText().isBlank() || txtNombre.getText().isBlank() || txtTelefono.getText().isBlank() || txtCorreo.getText().isBlank()) {
            throw new IllegalArgumentException("Completa todos los campos del cliente");

        }
        return new Cliente(txtRut.getText().trim(), txtNombre.getText().trim(), txtTelefono.getText().trim(), txtCorreo.getText().trim());



    }
    private Plan construirPlanDesdeFormulario(){
        if (txtCodigo.getText().isBlank() || txtPrecio.getText().isBlank() || txtMeses.getText().isBlank()) {
            throw new IllegalArgumentException("Completa el codigo, precio y meses del plan");
            
        }
        int precio = Integer.parseInt(txtPrecio.getText().trim());
        int meses = Integer.parseInt(txtMeses.getText().trim());
        String estado = cmbEstado.getValue();
        String codigo = txtCodigo.getText().trim();

        Plan plan;
        if ("ESTANDAR".equals(cmbTipo.getValue())) {
            plan = new PlanEstandar(precio, estado, 0, codigo, chkAccesoZumba.isSelected(), chkAccesoTinaja.isSelected());
            
        } else {
            plan = new PlanPremium(precio, estado, 0, codigo, chkHayEntrenador.isSelected(), chkAccesoChancha.isSelected()); 
        }
        plan.setMeses(meses);
        return plan;


    }
    private void cargarDatosEnTablas(){
        



    }
    private void limpiarFormulario(){
        idPlanSeleccionado = -1;
        idClienteSeleccionado = -1;
        txtRut.clear();
        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        cmbTipo.setValue("ESTANDAR");
        actualizarVisibilidadTipo();
        txtCodigo.clear();
        txtPrecio.clear();
        txtMeses.clear();
        cmbEstado.setValue("Pagado");
        chkAccesoZumba.setSelected(false);
        chkAccesoTinaja.setSelected(false);
        chkHayEntrenador.setSelected(false);
        chkAccesoChancha.setSelected(false);
        tablaPlanes.getSelectionModel().clearSelection();
        tablaCliente.getSelectionModel().clearSelection();
        lblEstado.setText("Formulario limpio");


    }






    


    
    


    
}

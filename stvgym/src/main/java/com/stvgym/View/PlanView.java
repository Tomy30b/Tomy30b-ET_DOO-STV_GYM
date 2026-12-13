package com.stvgym.View;



import java.sql.SQLException;

import com.stvgym.controller.planController;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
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
        gridCliente.add(new Label("Correo: "),1 ,2);
        gridCliente.add(txtCorreo, 1, 3);

        //datos plan
        Label lblSeccionPlan = new Label("Datos del plan");
        lblSeccionPlan.setStyle("-fx-font-weight: bold;");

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
        btnEliminar.setOnAction(e -> {try {accionEliminar();} catch (SQLException e1) {e1.printStackTrace();}});
        btnLimpiar.setOnAction(e -> limpiarFormulario());
        btnBoleta.setOnAction(e -> accionMostrarBoleta());

        HBox filaBotones = new HBox(6, btnGuardar, btnActualizar, btnEliminar,btnLimpiar, btnBoleta);

        lblEstado = new Label("listo. ");
        lblEstado.setWrapText(true);

        VBox panel = new VBox(8, lblTitulo, lblSeccionCliente, gridCliente, new Separator(), lblSeccionPlan, gridPlan, new Label("Estado del pago: "), cmbEstado, panelEstandar, panelPremium, filaBotones,lblEstado);
        panel.setPrefWidth(360);
        return panel;

    }

    private VBox crearPanelTablas(){
        Label lblPlanes = new Label("Suscripciones Registradas (PLANES)");
        lblPlanes.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");

        tablaPlanes = new TableView<>();

        TableColumn<Plan, Integer> colIdPlan = new TableColumn<>("ID");
        colIdPlan.setCellValueFactory(new PropertyValueFactory<>("id"));
        colIdPlan.setPrefWidth(45);

        TableColumn<Plan, String> colCodigo = new TableColumn<>("Codigo");
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colCodigo.setPrefWidth(85);

        TableColumn<Plan, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colTipo.setPrefWidth(95);

        TableColumn<Plan, Integer> colPrecio = new TableColumn<>("Precio ($)");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colPrecio.setPrefWidth(85);

        TableColumn<Plan, Integer> colMeses = new TableColumn<>("Meses");
        colMeses.setCellValueFactory(new PropertyValueFactory<>("meses"));
        colMeses.setPrefWidth(60);

        TableColumn<Plan, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colEstado.setPrefWidth(90);

        TableColumn<Plan, Integer> colClienteFk = new TableColumn<>("ID Cliente");
        colClienteFk.setCellValueFactory(new PropertyValueFactory<>("idCliente"));
        colClienteFk.setPrefWidth(75);

        TableColumn<Plan, Integer> colTotal = new TableColumn<>("Total ($)");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("costoFinal"));
        colTotal.setPrefWidth(90);

        tablaPlanes.getColumns().addAll(
            colIdPlan, colCodigo, colTipo, colPrecio, colMeses, colEstado, colClienteFk, colTotal
        );

        Label lblClientes = new Label("Clientes asociados (CLIENTES)");
        lblClientes.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");

        tablaCliente = new TableView<>();
        tablaCliente.setPrefHeight(220);

        TableColumn<Cliente, Integer> colIdCli = new TableColumn<>("ID");
        colIdCli.setCellValueFactory(new PropertyValueFactory<>("id"));
        colIdCli.setPrefWidth(45);

        TableColumn<Cliente, String> colRut = new TableColumn<>("RUT");
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colRut.setPrefWidth(110);

        TableColumn<Cliente, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colNombre.setPrefWidth(130);

        TableColumn<Cliente, String> colTelefono = new TableColumn<>("Telefono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colTelefono.setPrefWidth(120);

        TableColumn<Cliente, String> colCorreo = new TableColumn<>("Correo Electronico");
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        colCorreo.setPrefWidth(200);

        tablaCliente.getColumns().addAll(colIdCli, colRut, colNombre, colTelefono, colCorreo);

        tablaPlanes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, selecionado) -> {
            if (selecionado != null) {
                idPlanSeleccionado = selecionado.getId();
                idClienteSeleccionado = selecionado.getIdCliente();

                cmbTipo.setValue(selecionado.getTipo());
                actualizarVisibilidadTipo();

                txtCodigo.setText(selecionado.getCodigo());
                txtPrecio.setText(String.valueOf(selecionado.getPrecio()));
                txtMeses.setText(String.valueOf(selecionado.getMeses()));
                cmbEstado.setValue(selecionado.getEstado());

                if (selecionado instanceof PlanEstandar estandar){
                    chkAccesoZumba.setSelected(estandar.getaccesoZumba());
                    chkAccesoTinaja.setSelected(estandar.getAccesoTinaja());
                    chkHayEntrenador.setSelected(false);
                    chkAccesoChancha.setSelected(false);
                }
                else if (selecionado instanceof PlanPremium premium){
                    chkHayEntrenador.setSelected(premium.getHayentrenador());
                    chkAccesoChancha.setSelected(premium.getAccesocancha());
                    chkAccesoTinaja.setSelected(false);
                    chkAccesoZumba.setSelected(false);   
                }

                seleccionarClienteEnTabla(selecionado.getIdCliente());
                lblEstado.setText("Editando suscripcion ID #" + idPlanSeleccionado);
            }
        });
        VBox.setVgrow(tablaPlanes, Priority.ALWAYS);
        return new VBox(10, lblPlanes, tablaPlanes, lblClientes, tablaCliente);
    }

    private void seleccionarClienteEnTabla(int idCliente){
        for (Cliente c : tablaCliente.getItems()) {
            if (c.getId() == idCliente) {
                tablaCliente.getSelectionModel().select(c);
                txtRut.setText(c.getRut());
                txtNombre.setText(c.getNombre());
                txtTelefono.setText(c.getTelefono());
                txtCorreo.setText(c.getCorreo());
                break;
            }
        }
    }

    private void actualizarVisibilidadTipo(){
        boolean esEstandar = "ESTANDAR".equalsIgnoreCase(cmbTipo.getValue());
        panelEstandar.setVisible(esEstandar);
        panelEstandar.setManaged(esEstandar);
        panelPremium.setVisible(!esEstandar);
        panelPremium.setManaged(!esEstandar);
    }

    private void accionGuardar(){
        try {
            Cliente cliente = construirClienteDesdeFormulario();
            Plan plan = construirPlanDesdeFormulario();
            controller.guardarSuscripcion(cliente,plan);
            cargarDatosEnTablas();
            limpiarFormulario();
            lblEstado.setText("Guardados correctamente");

        

            lblEstado.setText("Listo para conectar con el controlador y guardar suscripcion (cliente, plan).");
        } catch (NumberFormatException e) {lblEstado.setText("Error: Precios y Meses deben ser valores numericos. ");}
        catch (IllegalArgumentException e) {lblEstado.setText(e.getMessage());

        }catch(SQLException e ){

            lblEstado.setText("Error en el oracle" + e.getMessage());
        }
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
            plan.setidCliente(idClienteSeleccionado);


            controller.actualizarSuscripcion(cliente, plan);
            cargarDatosEnTablas();
            limpiarFormulario();
            lblEstado.setText("Listo para actualizar");
        } catch (Exception e) {
            lblEstado.setText("Error al actualizar: " + e.getMessage());
        
        }
        
    


    }
    private void accionEliminar() throws SQLException {
        if (idPlanSeleccionado == -1) {
            lblEstado.setText("Selecciona primero una suscripcion en la tabla");
            return ;
        }
        try {
            controller.eliminarPlan(idPlanSeleccionado, idClienteSeleccionado);
            cargarDatosEnTablas();
            limpiarFormulario();
            lblEstado.setText("listo para eliminar");
        } catch (IllegalArgumentException e) {
            lblEstado.setText(e.getMessage());
        }catch (SQLException e){

            lblEstado.setText("Error al eliminar"+ e.getMessage());
        }
        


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
            plan = new PlanEstandar(precio, meses, estado, 0, codigo, chkAccesoZumba.isSelected(), chkAccesoTinaja.isSelected());
        } else {
            plan = new PlanPremium(precio, meses, estado, 0, codigo, chkHayEntrenador.isSelected(), chkAccesoChancha.isSelected());
        }
        plan.setMeses(meses);
        return plan;


    }
    private void cargarDatosEnTablas(){

        try {

            tablaPlanes.setItems(FXCollections.observableArrayList(controller.listarPlanes()));
            tablaCliente.setItems(FXCollections.observableArrayList(controller.listarClientes()));

            
        } catch (SQLException e) {
            lblEstado.setText("Error al cargar los datos de las tablas" + e.getMessage());
        
        }
        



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

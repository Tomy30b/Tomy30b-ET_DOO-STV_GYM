package com.stvgym.View;



import java.sql.SQLException;

import com.stvgym.model.Cliente;
import com.stvgym.model.Plan;
import com.stvgym.model.PlanEstandar;
import com.stvgym.model.PlanPremium;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class PlanView {
    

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

    private Label lblEstado;

    private int idPlanSeleccionado = -1;
    private int idClienteSeleccionado = -1;

    public PlanView(){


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




    }

    private VBox crearPanelTablas(){
      Label lblPlanes = new Label("Suscripciones registradas en oracle (PLANES");
      lblPlanes.setStyle("-fx-font-size: 15px -fx-font-weight: bold;");

      tablaPlanes = new TableView<>();

      TableColumn<Plan,Integer> colIdPlan = new TableColumn<>("ID");
      colIdPlan.setCellValueFactory(new PropertyValueFactory<>("id"));
      colIdPlan.setPrefWidth(45);

      TableColumn<Plan,String> colCodigoPlan = new TableColumn<>("Codigo");
      colCodigoPlan.setCellValueFactory(new PropertyValueFactory<>("codigo"));
      colCodigoPlan.setPrefWidth(85);
      TableColumn<Plan,String> colTipoPlan = new TableColumn<>("Tipo");
      colTipoPlan.setCellValueFactory(new PropertyValueFactory<>("tipo"));
      colTipoPlan.setPrefWidth(95);

      TableColumn<Plan,Integer> colPrecio = new TableColumn<>("$$ Precio");
      colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
      colPrecio.setPrefWidth(85);


      TableColumn<Plan,String> colMeses = new TableColumn<>();
      colMeses.setCellValueFactory(new PropertyValueFactory<>("meses"));
      colMeses.setPrefWidth(60);

      TableColumn<Plan,String> colEstado = new TableColumn<>("Estado");
      colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
      colEstado.setPrefWidth(90);

      TableColumn<Plan,Integer> colIdCliente = new TableColumn<>("ID Cliente");
      colIdCliente.setCellValueFactory(new PropertyValueFactory<>("idCliente"));
      colIdCliente.setPrefWidth(75);

      TableColumn<Plan,Integer> colCostoFinal = new TableColumn<>("$ Total");
      colCostoFinal = new TableColumn<>("costoFinal");
      colCostoFinal.setPrefWidth(90);

      tablaPlanes.getColumns().add(colIdPlan);
      tablaPlanes.getColumns().add(colCodigoPlan);
      tablaPlanes.getColumns().add(colTipoPlan);
      tablaPlanes.getColumns().add(colPrecio);
      tablaPlanes.getColumns().add(colMeses);
      tablaPlanes.getColumns().add(colEstado);
      tablaPlanes.getColumns().add(colIdCliente);
      tablaPlanes.getColumns().add(colCostoFinal);

      Label lblClientes = new Label("Clientes asociados en oracle (CLIENTES");
      lblClientes.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;" );

      tablaCliente = new TableView<>();
      tablaCliente.setPrefHeight(220);

      TableColumn<Cliente,Integer> colIdCli = new TableColumn<>("ID");
      colIdCli.setCellValueFactory(new PropertyValueFactory<>("id"));
      colIdCli.setPrefWidth(45);

      TableColumn<Cliente,String> colRutCliente = new TableColumn<>("RUT");
      colRutCliente.setCellValueFactory(new PropertyValueFactory<>("rut"));
      colRutCliente.setPrefWidth(115);

      TableColumn<Cliente,String> colNombreCliente = new TableColumn<>("Nombre");
      colNombreCliente.setCellValueFactory(new PropertyValueFactory<>("nombre"));
      colNombreCliente.setPrefWidth(130);

      TableColumn<Cliente,String> colTelefono = new TableColumn<>("Telefono");
      colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
      colTelefono.setPrefWidth(120);

      TableColumn<Cliente,String> colCorreo = new TableColumn<>("Correo");
      colTelefono.setCellValueFactory(new PropertyValueFactory<>("correo"));
      colCorreo.setPrefWidth(135);

      tablaCliente.getColumns().add(colIdCli);
      tablaCliente.getColumns().add(colRutCliente);
      tablaCliente.getColumns().add(colNombreCliente);
      tablaCliente.getColumns().add(colTelefono);
      tablaCliente.getColumns().add(colCorreo);

      tablaPlanes.getSelectionModel().selectedItemProperty().addListener((obs,anterior,seleccionado) -> {

        if (seleccionado != null){

            idPlanSeleccionado = seleccionado.getId();
            idClienteSeleccionado = seleccionado.getIdCliente();

            cmbTipo.setValue(seleccionado.getTipo());
            actualizarVisibilidadTipo();

            txtCodigo.setText((seleccionado.getCodigo()));
            txtPrecio.setText(String.valueOf(seleccionado.getPrecio()));
            txtMeses.setText(String.valueOf(seleccionado.getEstado()));

            cmbEstado.setValue(seleccionado.getEstado());

            if (seleccionado instanceof PlanEstandar estandar){

                chkAccesoZumba.setSelected(estandar.getaccesoZumba());
                chkAccesoTinaja.setSelected(estandar.getAccesoTinaja());
                chkHayEntrenador.setSelected(false);
                chkAccesoChancha.setSelected(false);

            }else if (seleccionado instanceof PlanPremium premium){
                chkHayEntrenador.setSelected(premium.getHayentrenador());
                chkAccesoChancha.setSelected(premium.getAccesocancha());
                chkAccesoZumba.setSelected(false);
                chkAccesoTinaja.setSelected(false);
                
            }
            seleccionarClienteEnTabla(seleccionado.getIdCliente());
            lblEstado.setText("Editando suscripcion #ID" + idPlanSeleccionado);

        }
      });
      VBox.setVgrow(tablaPlanes, Priority.ALWAYS);
      return new VBox(10,lblPlanes,tablaPlanes,lblClientes,tablaCliente);
        
      

    }



    

    private void seleccionarClienteEnTabla(int idCliente){

        for (Cliente c : tablaCliente.getItems()){
            if(c.getId() == idCliente){

                tablaCliente.getSelectionModel().select(c);
                txtRutCliente.setText(c.getRut());
                txtNombreCliente.setText(c.getNombre());
                txtTelefonoCliente.setText(c.getTelefono());
                txtCorreoCliente.setText(c.getCorreo());
                break;


            }


        }


    }
    private void actualizarVisibilidadTipo(){

        boolean esEstandar = "ESTANDAR".equals(cmbTipo.getValue());

        panelEstandar.setVisible(esEstandar);
        panelEstandar.setManaged(esEstandar);
        panelPremium.setVisible(!esEstandar);
        panelPremium.setManaged(!esEstandar);
        


    }
    private void accionGuardar(){


    }
    private void accionActualizar(){


    }
    private void accionEliminar(){


    }
    private void accionMostrarBoleta(){


    }
    private void construirClienteDesdeFormulario(){


    }
    private void construirPlanDesdeFormulario(){


    }
    private void cargarDatosEnTablas(){
        try {
            tablaPlanes.setItems(FXCollections.observableArrayList(controller.listarPlanes()));
            tablaCliente.setItems(FXCollections.obserbableArrayList(controller.listarPlanes()));
        } catch (SQLException e) {

            lblEstado.setText("Error al cargar las tablas en oracle" + e.getMessage());
            
        }
        


    }
    private void limpiarFormulario(){


    }






    


    
    


    
}

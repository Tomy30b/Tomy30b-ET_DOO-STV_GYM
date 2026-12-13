package com.stvgym.View;

import java.lang.classfile.Label;

import com.stvgym.model.Cliente;
import com.stvgym.model.Plan;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
<<<<<<< HEAD
import javafx.scene.layout.Priority;
=======
>>>>>>> 2add8e71aa7e0d18e8e98a68a6ba0fea4cb10cf0
import javafx.scene.layout.VBox;


public class PlanView extends HBox {
    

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

<<<<<<< HEAD
        cargarDatosEnTabla();
=======
        cargarDatosEnTablas();
>>>>>>> dc1ef5a6f0875802e755de6fe2e843571ab13531

        return new Scene(raiz,1120,650);

    }
    private VBox crearPanelFormulario(){


    }

    private VBox crearPanelTablas(){


    }

    private void seleccionarClienteEnTabla(){


    }
    private void actualizarVisibilidadTipo(){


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


    }
    private void limpiarFormulario(){


    }






    


    
    


    
}

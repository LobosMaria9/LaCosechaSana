package com.example.lacosechasana;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CajaBasica;
import model.CajaNavidenia;
import model.CajaNormal;
import model.CajaTropical;
import model.Cliente;
import repository.CajaRepository;

public class HelloController {

    @FXML private ComboBox<String> cmbTipoCaja;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtPrecioBase;
    @FXML private TextField txtNivelMaduracion;
    @FXML private TextField txtClienteId;
    @FXML private CheckBox chkEnvaseRetornable;

    @FXML private TextField txtEmpaqueFestivo;
    @FXML private TextField txtRecargoFestivo;

    @FXML private TextField txtPaisOrigen;
    @FXML private CheckBox chkRequiereRefrigeracion;

    @FXML private TextField txtBuscarCodigo;
    @FXML private TableView<CajaNormal> tablaCajas;
    @FXML private TableColumn<CajaNormal, String> colCodigo;
    @FXML private TableColumn<CajaNormal, Double> colPrecioBase;
    @FXML private TableColumn<CajaNormal, String> colMaduracion;
    @FXML private TableColumn<CajaNormal, Boolean> colRetornable;
    @FXML private Label lblEstado;

    private final CajaRepository repository = new CajaRepository();
    private final ObservableList<CajaNormal> datosTabla = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cmbTipoCaja.setItems(FXCollections.observableArrayList("NORMAL", "NAVIDENIA", "TROPICAL"));
        cmbTipoCaja.getSelectionModel().selectFirst();

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colPrecioBase.setCellValueFactory(new PropertyValueFactory<>("precioBase"));
        colMaduracion.setCellValueFactory(new PropertyValueFactory<>("nivelMaduracion"));
        colRetornable.setCellValueFactory(new PropertyValueFactory<>("envaseRetornable"));

        tablaCajas.setItems(datosTabla);
        actualizarCamposPorTipo();
        cmbTipoCaja.setOnAction(e -> actualizarCamposPorTipo());

        refrescarTabla();
    }

    private void actualizarCamposPorTipo() {
        String tipo = cmbTipoCaja.getValue();
        boolean esNavidena = "NAVIDENIA".equalsIgnoreCase(tipo);
        boolean esTropical = "TROPICAL".equalsIgnoreCase(tipo);


        txtEmpaqueFestivo.setDisable(!esNavidena);
        txtRecargoFestivo.setDisable(!esNavidena);

        txtPaisOrigen.setDisable(!esTropical);
        chkRequiereRefrigeracion.setDisable(!esTropical);
    }

    @FXML
    private void onGuardarCaja() {
        try {
            double precioBase = Double.parseDouble(txtPrecioBase.getText().trim());
            int clienteId = Integer.parseInt(txtClienteId.getText().trim());

            Cliente cliente = new Cliente();
            cliente.setId(clienteId);

            boolean guardada;
            if ("NORMAL".equalsIgnoreCase(cmbTipoCaja.getValue())) {
                CajaBasica normal = new CajaBasica();
                cargarComunes(normal, precioBase, cliente);

                guardada = repository.registrarCajaNormal(normal);
            } else if ("NAVIDENIA".equalsIgnoreCase(cmbTipoCaja.getValue())) {
                CajaNavidenia navidena = new CajaNavidenia();
                cargarComunes(navidena, precioBase, cliente);

                String empaque = txtEmpaqueFestivo.getText().trim();
                double recargo = Double.parseDouble(txtRecargoFestivo.getText().trim());
                navidena.setEmpaqueFestivo(empaque);
                navidena.setRecargoFestivo(recargo);

                guardada = repository.registrarCajaNavidenia(navidena, empaque, recargo);
            } else {
                CajaTropical tropical = new CajaTropical();
                cargarComunes(tropical, precioBase, cliente);
                tropical.setPaisOrigen(txtPaisOrigen.getText().trim());
                tropical.setRequiereRefrigeracion(chkRequiereRefrigeracion.isSelected());

                guardada = repository.registrarCajaTropical(tropical);
            }

            if (guardada) {
                lblEstado.setText("Caja guardada en la base de datos.");
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Caja guardada correctamente.");
                onLimpiarFormulario();
                refrescarTabla();
            } else {
                lblEstado.setText("No se pudo guardar la caja.");
                mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo guardar la caja.");
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Formato inválido", "Revisa que precio, recargo e ID de cliente sean números válidos.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Aviso", e.getMessage());
        }
    }

    @FXML
    private void onBuscarCaja() {
        try {
            CajaNormal encontrada = repository.buscarPorCodigo(txtBuscarCodigo.getText());
            if (encontrada != null) {
                datosTabla.setAll(encontrada);
                lblEstado.setText("Caja encontrada: " + encontrada.getCodigo());
            } else {
                datosTabla.clear();
                lblEstado.setText("Sin resultados para ese código.");
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sin resultados", "No se encontró ninguna caja con ese código.");
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Búsqueda", e.getMessage());
        }
    }

    @FXML
    private void onEliminarCaja() {
        try {
            String codigo = txtBuscarCodigo.getText();
            if ((codigo == null || codigo.isBlank()) && tablaCajas.getSelectionModel().getSelectedItem() != null) {
                codigo = tablaCajas.getSelectionModel().getSelectedItem().getCodigo();
            }

            boolean eliminada = repository.eliminarPorCodigo(codigo);
            if (eliminada) {
                lblEstado.setText("Caja eliminada.");
                txtBuscarCodigo.clear();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminada", "Caja eliminada correctamente.");
                refrescarTabla();
            } else {
                lblEstado.setText("No se encontró caja para eliminar.");
                mostrarAlerta(Alert.AlertType.INFORMATION, "No encontrada", "No existía una caja con ese código.");
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Eliminar", e.getMessage());
        }

    }


    @FXML
    private void onActualizarCaja(){
        try{
            CajaNormal caja = construirCajaDesdeFormulario();
            boolean actualizada = repository.actualizarCaja(caja);

            if(actualizada){
                lblEstado.setText("Caja actualizada en la BD");
                mostrarAlerta(Alert.AlertType.INFORMATION, "ACTUALIZADA", "Caja actualizada correctamente");
                onLimpiarFormulario();
                refrescarTabla();
            }else{
                lblEstado.setText("No se encontro caja para actualizar");
                mostrarAlerta(Alert.AlertType.WARNING, "Sin cambios", "No existia una caja con ese codigo para actualizar");
            }
        }catch (NumberFormatException e){
            mostrarAlerta(Alert.AlertType.WARNING, "Formato invalido", "Revisa que precio, recargo e Id cliente sean numeros validos");
        }catch (Exception e){
            mostrarAlerta(Alert.AlertType.WARNING, "Aviso", e.getMessage());
        }
    }

    @FXML
    private void onListarTodo() {
        txtBuscarCodigo.clear();
        refrescarTabla();
        lblEstado.setText("Listado actualizado.");
    }

    @FXML
    private void onLimpiarFormulario() {
        txtCodigo.clear();
        txtPrecioBase.clear();
        txtNivelMaduracion.clear();
        txtClienteId.clear();
        chkEnvaseRetornable.setSelected(false);
        txtEmpaqueFestivo.clear();
        txtRecargoFestivo.clear();
        txtPaisOrigen.clear();
        chkRequiereRefrigeracion.setSelected(false);
    }

    private void refrescarTabla() {
        try{
            datosTabla.setAll(repository.obtenerTodas());
        }catch (Exception e){
            lblEstado.setText("Error al cargar cajas: " + e.getMessage());
        }
    }

    private void cargarComunes(CajaNormal caja, double precioBase, Cliente cliente) {
        caja.setCodigo(txtCodigo.getText().trim());
        caja.setPrecioBase(precioBase);
        caja.setNivelMaduracion(txtNivelMaduracion.getText().trim());
        caja.setEnvaseRetornable(chkEnvaseRetornable.isSelected());
        caja.setCliente(cliente);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    private CajaNormal construirCajaDesdeFormulario(){
        double precioBase = Double.parseDouble(txtPrecioBase.getText().trim());
        int clienteId = Integer.parseInt(txtClienteId.getText().trim());

        Cliente cliente = new Cliente();
        cliente.setId(clienteId);

        if("NORMAL".equalsIgnoreCase(cmbTipoCaja.getValue())){
            CajaBasica normal = new CajaBasica();
            cargarComunes(normal, precioBase, cliente);
            return normal;
        }else if("Navidenia".equalsIgnoreCase(cmbTipoCaja.getValue())){
            CajaNavidenia navidenia = new CajaNavidenia();
            cargarComunes(navidenia, precioBase, cliente);

            String empaque = txtEmpaqueFestivo.getText().trim();
            double recargo = Double.parseDouble(txtRecargoFestivo.getText().trim());
            navidenia.setEmpaqueFestivo(empaque);
            navidenia.setRecargoFestivo(recargo);
            return navidenia;
        }else{
            CajaTropical tropical = new CajaTropical();
            cargarComunes(tropical, precioBase, cliente);
            tropical.setPaisOrigen(txtPaisOrigen.getText().trim());
            tropical.setRequiereRefrigeracion(chkRequiereRefrigeracion.isSelected());
            return tropical;
        }
    }
}
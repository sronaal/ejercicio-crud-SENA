package controllers;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import models.Producto;
import models.ProductoDAO;
import views.viewPrincipal;

public class ControllerProducto implements ActionListener {

    Producto producto = new Producto();
    ProductoDAO productoDAO = new ProductoDAO();
    viewPrincipal vista = new viewPrincipal();
    DefaultTableModel modeloTabla = new DefaultTableModel();

    private int codigo;
    private String nombreProducto;
    private double precio;
    private int inventario;

    public ControllerProducto(viewPrincipal vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregarEventos();
        listarTabla();
    }

    private void agregarEventos() {
        vista.getBtnAgregar().addActionListener(this);
        vista.getBtnActualizar().addActionListener(this);
        vista.getBtnBorrar().addActionListener(this);
        vista.getBtnLimpiar().addActionListener(this);
        vista.getTbTabla().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                llenarCampos(e);

            }
        });
    }

    private void listarTabla() {
        String[] titulos = new String[]{"Codigo", "Nombre", "Precio", "Inventario"};
        modeloTabla = new DefaultTableModel(titulos, 0);
        List<Producto> listaProductos = productoDAO.listar();

        for (Producto producto : listaProductos) {
            modeloTabla.addRow(new Object[]{
                producto.getCodigo(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getInventario()});
        }
        vista.getTbTabla().setModel(modeloTabla);
        vista.getTbTabla().setPreferredSize(new Dimension(350, modeloTabla.getRowCount() * 16));

    }

    private void llenarCampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        vista.getTxtNombreProducto().setText(vista.getTbTabla().getModel().getValueAt(target.getSelectedRow(), 1).toString());
        vista.getTxtPrecio().setText(vista.getTbTabla().getModel().getValueAt(target.getSelectedRow(), 2).toString());
        vista.getTxtInventario().setText(vista.getTbTabla().getModel().getValueAt(target.getSelectedRow(), 3).toString());
    }

    private boolean validarDatos() {

        if ("".equals(vista.getTxtNombreProducto().getText())
                || "".equals(vista.getTxtInventario().getText())
                || "".equals(vista.getTxtPrecio().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios");

            return false;
        }

        return true;
    }

    private boolean cargarDatos() {
        try {
            this.nombreProducto = vista.getTxtNombreProducto().getText();
            this.precio = Double.parseDouble(vista.getTxtPrecio().getText());
            this.inventario = Integer.parseInt(vista.getTxtPrecio().getText());

            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Los datos debe ser numericos");
            System.out.println("Error al cargar datos: " + e);
            return false;
        }

    }

    private void agregarProducto() {

        try {
            if (validarDatos()) {
                if (cargarDatos()) {
                    Producto producto = new Producto(nombreProducto, precio, inventario);
                    productoDAO.agregar(producto);
                    JOptionPane.showMessageDialog(null, "Producto agregado correctamente");
                    this.limparCampos();
                }
            }
        } catch (Exception e) {
            System.out.println("Error al agregar producto: " + e);
        } finally {
            listarTabla();
        }
    }

    private void limparCampos() {
        vista.getTxtNombreProducto().setText("");
        vista.getTxtInventario().setText("");
        vista.getTxtPrecio().setText("");
        this.codigo = 0;
        this.nombreProducto = "";
        this.inventario = 0;
        this.precio = 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.getBtnAgregar())
        {
            agregarProducto();
        }
        
        if (e.getSource() == vista.getBtnLimpiar()){
            limparCampos();
        }

    }

}

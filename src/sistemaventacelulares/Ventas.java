package sistemaventacelulares;

public class Ventas extends javax.swing.JFrame {

    public Ventas() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeaderVenta = new javax.swing.JPanel();
        lblTituloVenta = new javax.swing.JLabel();
        panelDatosVenta = new javax.swing.JPanel();
        lblNroFactura = new javax.swing.JLabel();
        txtNroFactura = new javax.swing.JTextField();
        lblFechaVenta = new javax.swing.JLabel();
        txtFechaVenta = new javax.swing.JTextField();
        lblClienteVenta = new javax.swing.JLabel();
        cmbClienteVenta = new javax.swing.JComboBox<>();
        lblProductoVenta = new javax.swing.JLabel();
        cmbProductoVenta = new javax.swing.JComboBox<>();
        lblCantidad = new javax.swing.JLabel();
        spnCantidad = new javax.swing.JSpinner();
        btnAgregarItem = new javax.swing.JButton();
        btnQuitarItem = new javax.swing.JButton();
        panelTablaVenta = new javax.swing.JPanel();
        scrollDetalleVenta = new javax.swing.JScrollPane();
        tblDetalleVenta = new javax.swing.JTable();
        panelTotalVenta = new javax.swing.JPanel();
        lblSubtotalLabel = new javax.swing.JLabel();
        lblSubtotalValor = new javax.swing.JLabel();
        lblIvaLabel = new javax.swing.JLabel();
        lblIvaValor = new javax.swing.JLabel();
        lblTotalLabel = new javax.swing.JLabel();
        lblTotalValor = new javax.swing.JLabel();
        btnFinalizarVenta = new javax.swing.JButton();
        btnCancelarVenta = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registrar Nueva Venta");
        setPreferredSize(new java.awt.Dimension(850, 650));

        panelHeaderVenta.setBackground(new java.awt.Color(0, 153, 76));
        panelHeaderVenta.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        lblTituloVenta.setFont(new java.awt.Font("Arial", 1, 18));
        lblTituloVenta.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloVenta.setText("  Registrar Nueva Venta");
        panelHeaderVenta.add(lblTituloVenta);

        panelDatosVenta.setBackground(new java.awt.Color(245, 255, 245));
        panelDatosVenta.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos de la Venta"));

        lblNroFactura.setFont(new java.awt.Font("Arial", 1, 11)); lblNroFactura.setText("Nro. Factura:");
        txtNroFactura.setFont(new java.awt.Font("Arial", 0, 12)); txtNroFactura.setEditable(false);
        txtNroFactura.setBackground(new java.awt.Color(220,220,220)); txtNroFactura.setText("001-001-00000001");
        lblFechaVenta.setFont(new java.awt.Font("Arial", 1, 11)); lblFechaVenta.setText("Fecha:");
        txtFechaVenta.setFont(new java.awt.Font("Arial", 0, 12));
        lblClienteVenta.setFont(new java.awt.Font("Arial", 1, 11)); lblClienteVenta.setText("Cliente:");
        cmbClienteVenta.setFont(new java.awt.Font("Arial", 0, 12));
        lblProductoVenta.setFont(new java.awt.Font("Arial", 1, 11)); lblProductoVenta.setText("Producto:");
        cmbProductoVenta.setFont(new java.awt.Font("Arial", 0, 12));
        lblCantidad.setFont(new java.awt.Font("Arial", 1, 11)); lblCantidad.setText("Cantidad:");
        spnCantidad.setFont(new java.awt.Font("Arial", 0, 12));

        btnAgregarItem.setBackground(new java.awt.Color(0, 102, 204));
        btnAgregarItem.setFont(new java.awt.Font("Arial", 1, 11));
        btnAgregarItem.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregarItem.setText("+ Agregar");
        btnAgregarItem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnQuitarItem.setBackground(new java.awt.Color(204, 0, 0));
        btnQuitarItem.setFont(new java.awt.Font("Arial", 1, 11));
        btnQuitarItem.setForeground(new java.awt.Color(255, 255, 255));
        btnQuitarItem.setText("- Quitar");
        btnQuitarItem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelDatosVentaLayout = new javax.swing.GroupLayout(panelDatosVenta);
        panelDatosVenta.setLayout(panelDatosVentaLayout);
        panelDatosVentaLayout.setHorizontalGroup(
            panelDatosVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDatosVentaLayout.createSequentialGroup().addGap(15)
                .addGroup(panelDatosVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(lblNroFactura).addComponent(txtNroFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(15)
                .addGroup(panelDatosVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(lblFechaVenta).addComponent(txtFechaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(15)
                .addGroup(panelDatosVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(lblClienteVenta).addComponent(cmbClienteVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(15)
                .addGroup(panelDatosVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(lblProductoVenta).addComponent(cmbProductoVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(15)
                .addGroup(panelDatosVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(lblCantidad).addComponent(spnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(15)
                .addComponent(btnAgregarItem, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(10)
                .addComponent(btnQuitarItem, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelDatosVentaLayout.setVerticalGroup(
            panelDatosVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDatosVentaLayout.createSequentialGroup().addGap(15)
                .addGroup(panelDatosVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelDatosVentaLayout.createSequentialGroup().addComponent(lblNroFactura).addGap(5).addComponent(txtNroFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDatosVentaLayout.createSequentialGroup().addComponent(lblFechaVenta).addGap(5).addComponent(txtFechaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDatosVentaLayout.createSequentialGroup().addComponent(lblClienteVenta).addGap(5).addComponent(cmbClienteVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDatosVentaLayout.createSequentialGroup().addComponent(lblProductoVenta).addGap(5).addComponent(cmbProductoVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelDatosVentaLayout.createSequentialGroup().addComponent(lblCantidad).addGap(5).addComponent(spnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnAgregarItem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitarItem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelTablaVenta.setBackground(new java.awt.Color(255, 255, 255));
        panelTablaVenta.setBorder(javax.swing.BorderFactory.createTitledBorder("Detalle de la Venta"));
        tblDetalleVenta.setFont(new java.awt.Font("Arial", 0, 12));
        tblDetalleVenta.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Cod. Producto","Nombre","Cantidad","Precio Unit.","Subtotal"}){ public boolean isCellEditable(int r, int c){return false;}});
        tblDetalleVenta.setRowHeight(25);
        tblDetalleVenta.setSelectionBackground(new java.awt.Color(0, 153, 76));
        tblDetalleVenta.setSelectionForeground(new java.awt.Color(255, 255, 255));
        scrollDetalleVenta.setViewportView(tblDetalleVenta);

        javax.swing.GroupLayout panelTablaVentaLayout = new javax.swing.GroupLayout(panelTablaVenta);
        panelTablaVenta.setLayout(panelTablaVentaLayout);
        panelTablaVentaLayout.setHorizontalGroup(panelTablaVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(panelTablaVentaLayout.createSequentialGroup().addGap(10).addComponent(scrollDetalleVenta).addGap(10)));
        panelTablaVentaLayout.setVerticalGroup(panelTablaVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(panelTablaVentaLayout.createSequentialGroup().addGap(5).addComponent(scrollDetalleVenta).addGap(5)));

        panelTotalVenta.setBackground(new java.awt.Color(0, 51, 102));
        panelTotalVenta.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 15, 20));

        lblSubtotalLabel.setFont(new java.awt.Font("Arial", 1, 12)); lblSubtotalLabel.setForeground(new java.awt.Color(255,255,255)); lblSubtotalLabel.setText("Subtotal: $");
        lblSubtotalValor.setFont(new java.awt.Font("Arial", 1, 14)); lblSubtotalValor.setForeground(new java.awt.Color(0,255,128)); lblSubtotalValor.setText("0.00     ");
        lblIvaLabel.setFont(new java.awt.Font("Arial", 1, 12)); lblIvaLabel.setForeground(new java.awt.Color(255,255,255)); lblIvaLabel.setText("IVA (15%): $");
        lblIvaValor.setFont(new java.awt.Font("Arial", 1, 14)); lblIvaValor.setForeground(new java.awt.Color(0,255,128)); lblIvaValor.setText("0.00     ");
        lblTotalLabel.setFont(new java.awt.Font("Arial", 1, 14)); lblTotalLabel.setForeground(new java.awt.Color(255,255,255)); lblTotalLabel.setText("TOTAL: $");
        lblTotalValor.setFont(new java.awt.Font("Arial", 1, 18)); lblTotalValor.setForeground(new java.awt.Color(255,255,0)); lblTotalValor.setText("0.00     ");

        btnFinalizarVenta.setBackground(new java.awt.Color(0, 153, 76));
        btnFinalizarVenta.setFont(new java.awt.Font("Arial", 1, 13));
        btnFinalizarVenta.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalizarVenta.setText("FINALIZAR VENTA");
        btnFinalizarVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnFinalizarVenta.setPreferredSize(new java.awt.Dimension(160, 40));

        btnCancelarVenta.setBackground(new java.awt.Color(204, 0, 0));
        btnCancelarVenta.setFont(new java.awt.Font("Arial", 1, 13));
        btnCancelarVenta.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelarVenta.setText("CANCELAR");
        btnCancelarVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelarVenta.setPreferredSize(new java.awt.Dimension(130, 40));

        panelTotalVenta.add(lblSubtotalLabel); panelTotalVenta.add(lblSubtotalValor);
        panelTotalVenta.add(lblIvaLabel); panelTotalVenta.add(lblIvaValor);
        panelTotalVenta.add(lblTotalLabel); panelTotalVenta.add(lblTotalValor);
        panelTotalVenta.add(btnFinalizarVenta); panelTotalVenta.add(btnCancelarVenta);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelHeaderVenta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelDatosVenta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelTablaVenta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelTotalVenta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelHeaderVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(panelDatosVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(panelTablaVenta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelTotalVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarItem;
    private javax.swing.JButton btnCancelarVenta;
    private javax.swing.JButton btnFinalizarVenta;
    private javax.swing.JButton btnQuitarItem;
    private javax.swing.JComboBox<String> cmbClienteVenta;
    private javax.swing.JComboBox<String> cmbProductoVenta;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblClienteVenta;
    private javax.swing.JLabel lblFechaVenta;
    private javax.swing.JLabel lblIvaLabel;
    private javax.swing.JLabel lblIvaValor;
    private javax.swing.JLabel lblNroFactura;
    private javax.swing.JLabel lblProductoVenta;
    private javax.swing.JLabel lblSubtotalLabel;
    private javax.swing.JLabel lblSubtotalValor;
    private javax.swing.JLabel lblTotalLabel;
    private javax.swing.JLabel lblTotalValor;
    private javax.swing.JLabel lblTituloVenta;
    private javax.swing.JPanel panelDatosVenta;
    private javax.swing.JPanel panelHeaderVenta;
    private javax.swing.JPanel panelTablaVenta;
    private javax.swing.JPanel panelTotalVenta;
    private javax.swing.JScrollPane scrollDetalleVenta;
    private javax.swing.JSpinner spnCantidad;
    private javax.swing.JTable tblDetalleVenta;
    private javax.swing.JTextField txtFechaVenta;
    private javax.swing.JTextField txtNroFactura;
    // End of variables declaration//GEN-END:variables
}

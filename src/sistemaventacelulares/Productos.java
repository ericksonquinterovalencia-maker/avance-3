package sistemaventacelulares;

public class Productos extends javax.swing.JFrame {

    public Productos() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeaderProd = new javax.swing.JPanel();
        lblTituloProd = new javax.swing.JLabel();
        panelFormProd = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblMarca = new javax.swing.JLabel();
        cmbMarca = new javax.swing.JComboBox<>();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblStock = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        btnGuardarProd = new javax.swing.JButton();
        btnEditarProd = new javax.swing.JButton();
        btnEliminarProd = new javax.swing.JButton();
        btnLimpiarProd = new javax.swing.JButton();
        panelTablaProd = new javax.swing.JPanel();
        scrollTabla = new javax.swing.JScrollPane();
        tblProductos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Productos - Celulares");
        setPreferredSize(new java.awt.Dimension(900, 600));

        panelHeaderProd.setBackground(new java.awt.Color(0, 102, 204));
        lblTituloProd.setFont(new java.awt.Font("Arial", 1, 18));
        lblTituloProd.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloProd.setText("Gestión de Productos - Celulares");

        javax.swing.GroupLayout panelHeaderProdLayout = new javax.swing.GroupLayout(panelHeaderProd);
        panelHeaderProd.setLayout(panelHeaderProdLayout);
        panelHeaderProdLayout.setHorizontalGroup(
            panelHeaderProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderProdLayout.createSequentialGroup()
                .addGap(20).addComponent(lblTituloProd).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelHeaderProdLayout.setVerticalGroup(
            panelHeaderProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(panelHeaderProdLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTituloProd).addContainerGap())
        );

        panelFormProd.setBackground(new java.awt.Color(245, 248, 255));
        panelFormProd.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Producto"));

        lblCodigo.setFont(new java.awt.Font("Arial", 1, 11)); lblCodigo.setText("Código:");
        txtCodigo.setFont(new java.awt.Font("Arial", 0, 12));
        lblNombre.setFont(new java.awt.Font("Arial", 1, 11)); lblNombre.setText("Nombre Celular:");
        txtNombre.setFont(new java.awt.Font("Arial", 0, 12));
        lblMarca.setFont(new java.awt.Font("Arial", 1, 11)); lblMarca.setText("Marca:");
        cmbMarca.setFont(new java.awt.Font("Arial", 0, 12));
        cmbMarca.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Samsung","Apple","Xiaomi","Huawei","Motorola","Otra"}));
        lblPrecio.setFont(new java.awt.Font("Arial", 1, 11)); lblPrecio.setText("Precio ($):");
        txtPrecio.setFont(new java.awt.Font("Arial", 0, 12));
        lblStock.setFont(new java.awt.Font("Arial", 1, 11)); lblStock.setText("Stock:");
        txtStock.setFont(new java.awt.Font("Arial", 0, 12));

        btnGuardarProd.setBackground(new java.awt.Color(0, 153, 76));
        btnGuardarProd.setFont(new java.awt.Font("Arial", 1, 11));
        btnGuardarProd.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarProd.setText("Guardar");
        btnGuardarProd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnEditarProd.setBackground(new java.awt.Color(204, 102, 0));
        btnEditarProd.setFont(new java.awt.Font("Arial", 1, 11));
        btnEditarProd.setForeground(new java.awt.Color(255, 255, 255));
        btnEditarProd.setText("Editar");
        btnEditarProd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnEliminarProd.setBackground(new java.awt.Color(204, 0, 0));
        btnEliminarProd.setFont(new java.awt.Font("Arial", 1, 11));
        btnEliminarProd.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminarProd.setText("Eliminar");
        btnEliminarProd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnLimpiarProd.setBackground(new java.awt.Color(102, 102, 102));
        btnLimpiarProd.setFont(new java.awt.Font("Arial", 1, 11));
        btnLimpiarProd.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarProd.setText("Limpiar");
        btnLimpiarProd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelFormProdLayout = new javax.swing.GroupLayout(panelFormProd);
        panelFormProd.setLayout(panelFormProdLayout);
        panelFormProdLayout.setHorizontalGroup(
            panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormProdLayout.createSequentialGroup()
                .addGap(20)
                .addGroup(panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCodigo).addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20)
                .addGroup(panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombre).addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20)
                .addGroup(panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMarca).addComponent(cmbMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20)
                .addGroup(panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPrecio).addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20)
                .addGroup(panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblStock).addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelFormProdLayout.createSequentialGroup()
                .addGap(20)
                .addComponent(btnGuardarProd, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10)
                .addComponent(btnEditarProd, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10)
                .addComponent(btnEliminarProd, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10)
                .addComponent(btnLimpiarProd, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelFormProdLayout.setVerticalGroup(
            panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormProdLayout.createSequentialGroup()
                .addGap(15)
                .addGroup(panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFormProdLayout.createSequentialGroup().addComponent(lblCodigo).addGap(5).addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormProdLayout.createSequentialGroup().addComponent(lblNombre).addGap(5).addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormProdLayout.createSequentialGroup().addComponent(lblMarca).addGap(5).addComponent(cmbMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormProdLayout.createSequentialGroup().addComponent(lblPrecio).addGap(5).addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormProdLayout.createSequentialGroup().addComponent(lblStock).addGap(5).addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20)
                .addGroup(panelFormProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardarProd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditarProd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminarProd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiarProd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelTablaProd.setBackground(new java.awt.Color(255, 255, 255));
        tblProductos.setFont(new java.awt.Font("Arial", 0, 12));
        tblProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {},
            new String[]{"Código","Nombre","Marca","Precio ($)","Stock","Estado"}
        ) { public boolean isCellEditable(int r, int c){ return false; } });
        tblProductos.setRowHeight(25);
        tblProductos.setSelectionBackground(new java.awt.Color(0, 102, 204));
        tblProductos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        scrollTabla.setViewportView(tblProductos);

        javax.swing.GroupLayout panelTablaProdLayout = new javax.swing.GroupLayout(panelTablaProd);
        panelTablaProd.setLayout(panelTablaProdLayout);
        panelTablaProdLayout.setHorizontalGroup(
            panelTablaProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTablaProdLayout.createSequentialGroup().addGap(10).addComponent(scrollTabla).addGap(10))
        );
        panelTablaProdLayout.setVerticalGroup(
            panelTablaProdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTablaProdLayout.createSequentialGroup().addGap(10).addComponent(scrollTabla).addGap(10))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelHeaderProd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelFormProd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelTablaProd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelHeaderProd, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(panelFormProd, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(panelTablaProd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditarProd;
    private javax.swing.JButton btnEliminarProd;
    private javax.swing.JButton btnGuardarProd;
    private javax.swing.JButton btnLimpiarProd;
    private javax.swing.JComboBox<String> cmbMarca;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblStock;
    private javax.swing.JLabel lblTituloProd;
    private javax.swing.JPanel panelFormProd;
    private javax.swing.JPanel panelHeaderProd;
    private javax.swing.JPanel panelTablaProd;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tblProductos;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtStock;
    // End of variables declaration//GEN-END:variables
}

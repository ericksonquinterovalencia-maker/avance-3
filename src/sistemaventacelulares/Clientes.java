package sistemaventacelulares;

public class Clientes extends javax.swing.JFrame {

    public Clientes() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeaderCliente = new javax.swing.JPanel();
        lblTituloCliente = new javax.swing.JLabel();
        panelFormCliente = new javax.swing.JPanel();
        lblCedula = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        lblNombresCliente = new javax.swing.JLabel();
        txtNombresCliente = new javax.swing.JTextField();
        lblApellidosCliente = new javax.swing.JLabel();
        txtApellidosCliente = new javax.swing.JTextField();
        lblTelefonoCliente = new javax.swing.JLabel();
        txtTelefonoCliente = new javax.swing.JTextField();
        lblEmailCliente = new javax.swing.JLabel();
        txtEmailCliente = new javax.swing.JTextField();
        lblDireccionCliente = new javax.swing.JLabel();
        txtDireccionCliente = new javax.swing.JTextField();
        btnGuardarCliente = new javax.swing.JButton();
        btnEditarCliente = new javax.swing.JButton();
        btnEliminarCliente = new javax.swing.JButton();
        btnLimpiarCliente = new javax.swing.JButton();
        panelTablaCliente = new javax.swing.JPanel();
        scrollTablaCliente = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Clientes");
        setPreferredSize(new java.awt.Dimension(850, 580));

        panelHeaderCliente.setBackground(new java.awt.Color(153, 0, 153));
        panelHeaderCliente.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        lblTituloCliente.setFont(new java.awt.Font("Arial", 1, 18));
        lblTituloCliente.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloCliente.setText("  Gestión de Clientes");
        panelHeaderCliente.add(lblTituloCliente);

        panelFormCliente.setBackground(new java.awt.Color(255, 245, 255));
        panelFormCliente.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Cliente"));
        panelFormCliente.setLayout(new java.awt.GridLayout(0, 4, 15, 10));

        lblCedula.setFont(new java.awt.Font("Arial", 1, 11)); lblCedula.setText("Cédula / RUC:");
        txtCedula.setFont(new java.awt.Font("Arial", 0, 12));
        lblNombresCliente.setFont(new java.awt.Font("Arial", 1, 11)); lblNombresCliente.setText("Nombres:");
        txtNombresCliente.setFont(new java.awt.Font("Arial", 0, 12));
        lblApellidosCliente.setFont(new java.awt.Font("Arial", 1, 11)); lblApellidosCliente.setText("Apellidos:");
        txtApellidosCliente.setFont(new java.awt.Font("Arial", 0, 12));
        lblTelefonoCliente.setFont(new java.awt.Font("Arial", 1, 11)); lblTelefonoCliente.setText("Teléfono:");
        txtTelefonoCliente.setFont(new java.awt.Font("Arial", 0, 12));
        lblEmailCliente.setFont(new java.awt.Font("Arial", 1, 11)); lblEmailCliente.setText("Email:");
        txtEmailCliente.setFont(new java.awt.Font("Arial", 0, 12));
        lblDireccionCliente.setFont(new java.awt.Font("Arial", 1, 11)); lblDireccionCliente.setText("Dirección:");
        txtDireccionCliente.setFont(new java.awt.Font("Arial", 0, 12));

        btnGuardarCliente.setBackground(new java.awt.Color(0, 153, 76)); btnGuardarCliente.setFont(new java.awt.Font("Arial", 1, 11)); btnGuardarCliente.setForeground(new java.awt.Color(255,255,255)); btnGuardarCliente.setText("Guardar"); btnGuardarCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEditarCliente.setBackground(new java.awt.Color(153, 0, 153)); btnEditarCliente.setFont(new java.awt.Font("Arial", 1, 11)); btnEditarCliente.setForeground(new java.awt.Color(255,255,255)); btnEditarCliente.setText("Editar"); btnEditarCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEliminarCliente.setBackground(new java.awt.Color(204, 0, 0)); btnEliminarCliente.setFont(new java.awt.Font("Arial", 1, 11)); btnEliminarCliente.setForeground(new java.awt.Color(255,255,255)); btnEliminarCliente.setText("Eliminar"); btnEliminarCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiarCliente.setBackground(new java.awt.Color(102, 102, 102)); btnLimpiarCliente.setFont(new java.awt.Font("Arial", 1, 11)); btnLimpiarCliente.setForeground(new java.awt.Color(255,255,255)); btnLimpiarCliente.setText("Limpiar"); btnLimpiarCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        panelFormCliente.add(lblCedula); panelFormCliente.add(txtCedula);
        panelFormCliente.add(lblNombresCliente); panelFormCliente.add(txtNombresCliente);
        panelFormCliente.add(lblApellidosCliente); panelFormCliente.add(txtApellidosCliente);
        panelFormCliente.add(lblTelefonoCliente); panelFormCliente.add(txtTelefonoCliente);
        panelFormCliente.add(lblEmailCliente); panelFormCliente.add(txtEmailCliente);
        panelFormCliente.add(lblDireccionCliente); panelFormCliente.add(txtDireccionCliente);
        panelFormCliente.add(btnGuardarCliente); panelFormCliente.add(btnEditarCliente);
        panelFormCliente.add(btnEliminarCliente); panelFormCliente.add(btnLimpiarCliente);

        tblClientes.setFont(new java.awt.Font("Arial", 0, 12));
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"Cédula/RUC","Nombres","Apellidos","Teléfono","Email","Dirección"}){ public boolean isCellEditable(int r, int c){return false;}});
        tblClientes.setRowHeight(25);
        tblClientes.setSelectionBackground(new java.awt.Color(153, 0, 153));
        tblClientes.setSelectionForeground(new java.awt.Color(255, 255, 255));
        scrollTablaCliente.setViewportView(tblClientes);

        panelTablaCliente.setBackground(new java.awt.Color(255, 255, 255));
        javax.swing.GroupLayout panelTablaClienteLayout = new javax.swing.GroupLayout(panelTablaCliente);
        panelTablaCliente.setLayout(panelTablaClienteLayout);
        panelTablaClienteLayout.setHorizontalGroup(panelTablaClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(panelTablaClienteLayout.createSequentialGroup().addGap(10).addComponent(scrollTablaCliente).addGap(10)));
        panelTablaClienteLayout.setVerticalGroup(panelTablaClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(panelTablaClienteLayout.createSequentialGroup().addGap(10).addComponent(scrollTablaCliente).addGap(10)));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelHeaderCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelFormCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelTablaCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelHeaderCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(panelFormCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(panelTablaCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditarCliente;
    private javax.swing.JButton btnEliminarCliente;
    private javax.swing.JButton btnGuardarCliente;
    private javax.swing.JButton btnLimpiarCliente;
    private javax.swing.JLabel lblApellidosCliente;
    private javax.swing.JLabel lblCedula;
    private javax.swing.JLabel lblDireccionCliente;
    private javax.swing.JLabel lblEmailCliente;
    private javax.swing.JLabel lblNombresCliente;
    private javax.swing.JLabel lblTelefonoCliente;
    private javax.swing.JLabel lblTituloCliente;
    private javax.swing.JPanel panelFormCliente;
    private javax.swing.JPanel panelHeaderCliente;
    private javax.swing.JPanel panelTablaCliente;
    private javax.swing.JScrollPane scrollTablaCliente;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtApellidosCliente;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtDireccionCliente;
    private javax.swing.JTextField txtEmailCliente;
    private javax.swing.JTextField txtNombresCliente;
    private javax.swing.JTextField txtTelefonoCliente;
    // End of variables declaration//GEN-END:variables
}

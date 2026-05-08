package sistemaventacelulares;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.Image;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;



public class MenuPrincipal extends javax.swing.JFrame {
    
DefaultTableModel modeloVenta = new DefaultTableModel();

    public MenuPrincipal() {
        initComponents();
        
        
        // 2. Centrar la ventana en la pantalla
    this.setLocationRelativeTo(null);
    String[] titulos = {"Código", "Descripción", "Cantidad", "Precio", "Total"};
        modeloVenta.setColumnIdentifiers(titulos);
        tablaVenta.setModel(modeloVenta);
        
    // 3. PINTAR EL FONDO (Color oscuro como el del Login)
    // Usamos el "pote de pintura" que creamos en Estilos.java
    this.getContentPane().setBackground(Estilos.COLOR_FONDO_OSCURO);

    // 4. PINTAR LA CAJA DE PESTAÑAS (La que llamamos pestañasPrincipal)
    pestañasPrincipal.setBackground(Estilos.COLOR_FONDO_OSCURO);
    pestañasPrincipal.setForeground(java.awt.Color.WHITE); // Color de las letras de los Tabs

    // 5. PINTAR TUS BOTONES (Los que me mencionaste)
    // Vamos a darles el color morado elegante
    
    // Botón Productos
    btnProductos.setBackground(Estilos.COLOR_MORADO);
    btnProductos.setForeground(java.awt.Color.WHITE);
    btnProductos.setFocusPainted(false);
    btnProductos.setBorderPainted(false);

    // Botón Registrar Venta
    btnVentas.setBackground(Estilos.COLOR_MORADO);
    btnVentas.setForeground(java.awt.Color.WHITE);
    btnVentas.setFocusPainted(false);
    btnVentas.setBorderPainted(false);

    // Botón Clientes
    btnClientes.setBackground(Estilos.COLOR_MORADO);
    btnClientes.setForeground(java.awt.Color.WHITE);
    btnClientes.setFocusPainted(false);
   btnClientes.setBorderPainted(false);

    // Botón Proveedores
    btnProveedores.setBackground(Estilos.COLOR_MORADO);
    btnProveedores.setForeground(java.awt.Color.WHITE);
    btnProveedores.setFocusPainted(false);
    btnProveedores.setBorderPainted(false);

    // Botón Usuarios
    btnUsuarios.setBackground(Estilos.COLOR_MORADO);
    btnUsuarios.setForeground(java.awt.Color.WHITE);
    btnUsuarios.setFocusPainted(false);
    btnUsuarios.setBorderPainted(false);
    
    btnReportes.setBackground(Estilos.COLOR_MORADO);
    btnReportes.setForeground(java.awt.Color.WHITE);
    btnReportes.setFocusPainted(false);
    btnReportes.setBorderPainted(false);
    
    mostrarCelulares("Todos");
    
    
    
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        lblHeaderTitulo = new javax.swing.JLabel();
        lblBienvenido = new javax.swing.JLabel();
        btnCerrarSesion = new javax.swing.JButton();
        btnProductos = new javax.swing.JButton();
        btnVentas = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnProveedores = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        lblMenuTitulo = new javax.swing.JLabel();
        pestañasPrincipal = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        panelContenedor = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCedulaCliente = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNombreCliente = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaVenta = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        lblSubtotal = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnGenerarVenta = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblIva = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        cbxMarcas = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CelularShop - Menú Principal");
        setExtendedState(6);

        lblHeaderTitulo.setText("CelularShop - Sistema de Ventas");

        lblBienvenido.setText("Bienvenido, Administrador");

        btnCerrarSesion.setText("Cerrar Sesión");

        org.jdesktop.layout.GroupLayout panelHeaderLayout = new org.jdesktop.layout.GroupLayout(panelHeader);
        panelHeader.setLayout(panelHeaderLayout);
        panelHeaderLayout.setHorizontalGroup(
            panelHeaderLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(panelHeaderLayout.createSequentialGroup()
                .addContainerGap()
                .add(lblHeaderTitulo)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .add(lblBienvenido)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(btnCerrarSesion, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 120, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelHeaderLayout.setVerticalGroup(
            panelHeaderLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.BASELINE)
            .add(lblHeaderTitulo)
            .add(lblBienvenido)
            .add(btnCerrarSesion, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 35, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
        );

        btnProductos.setText("Productos / Celulares");
        btnProductos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProductosActionPerformed(evt);
            }
        });

        btnVentas.setText("Registrar Venta");
        btnVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVentasActionPerformed(evt);
            }
        });

        btnClientes.setText("Clientes");
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });

        btnProveedores.setText("Proveedores");
        btnProveedores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProveedoresActionPerformed(evt);
            }
        });

        btnReportes.setText("Reportes");
        btnReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportesActionPerformed(evt);
            }
        });

        btnUsuarios.setText("Usuarios");
        btnUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuariosActionPerformed(evt);
            }
        });

        lblMenuTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMenuTitulo.setText("¿Qué deseas gestionar hoy?");

        org.jdesktop.layout.GroupLayout panelContenedorLayout = new org.jdesktop.layout.GroupLayout(panelContenedor);
        panelContenedor.setLayout(panelContenedorLayout);
        panelContenedorLayout.setHorizontalGroup(
            panelContenedorLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 919, Short.MAX_VALUE)
        );
        panelContenedorLayout.setVerticalGroup(
            panelContenedorLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 496, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(panelContenedor);

        org.jdesktop.layout.GroupLayout jPanel1Layout = new org.jdesktop.layout.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .add(jScrollPane1)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .add(jScrollPane1)
                .addContainerGap())
        );

        pestañasPrincipal.addTab("Productos/Celulares", jPanel1);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Cédula/RNC:");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));
        jPanel2.add(txtCedulaCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 140, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Nombre:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, -1, -1));
        jPanel2.add(txtNombreCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 60, 140, -1));

        tablaVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Código", "Descripción", "Cantidad", "Precio", "Total"
            }
        ));
        jScrollPane2.setViewportView(tablaVenta);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 590, 400));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Subtotal:");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 110, 70, -1));

        lblSubtotal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSubtotal.setText("0.00");
        jPanel2.add(lblSubtotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 110, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Iva:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 150, -1, -1));

        btnGenerarVenta.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGenerarVenta.setText("Generar Venta");
        jPanel2.add(btnGenerarVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 20, -1, -1));

        btnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEliminar.setText("Eliminar Producto");
        jPanel2.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 20, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Total a Pagar:");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 190, -1, -1));

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(0, 0, 102));
        lblTotal.setText("0.00");
        jPanel2.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 190, -1, -1));

        lblIva.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblIva.setText("0.00");
        jPanel2.add(lblIva, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 150, -1, -1));

        pestañasPrincipal.addTab("Registrar Venta", jPanel2);

        org.jdesktop.layout.GroupLayout jPanel3Layout = new org.jdesktop.layout.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 933, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 510, Short.MAX_VALUE)
        );

        pestañasPrincipal.addTab("Clientes", jPanel3);

        org.jdesktop.layout.GroupLayout jPanel4Layout = new org.jdesktop.layout.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 933, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 510, Short.MAX_VALUE)
        );

        pestañasPrincipal.addTab("Proveedores", jPanel4);

        org.jdesktop.layout.GroupLayout jPanel5Layout = new org.jdesktop.layout.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 933, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 510, Short.MAX_VALUE)
        );

        pestañasPrincipal.addTab("Reportes", jPanel5);

        org.jdesktop.layout.GroupLayout jPanel6Layout = new org.jdesktop.layout.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 933, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 510, Short.MAX_VALUE)
        );

        pestañasPrincipal.addTab("Usuarios", jPanel6);

        cbxMarcas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Samsung", "iPhone", "Motorola", "Xiaomi", "Honor" }));
        cbxMarcas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxMarcasActionPerformed(evt);
            }
        });

        org.jdesktop.layout.GroupLayout layout = new org.jdesktop.layout.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(panelHeader, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .add(layout.createSequentialGroup()
                .add(layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(layout.createSequentialGroup()
                        .add(13, 13, 13)
                        .add(lblMenuTitulo)
                        .addPreferredGap(org.jdesktop.layout.LayoutStyle.UNRELATED)
                        .add(btnProductos)
                        .addPreferredGap(org.jdesktop.layout.LayoutStyle.UNRELATED)
                        .add(btnVentas)
                        .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                        .add(btnClientes)
                        .addPreferredGap(org.jdesktop.layout.LayoutStyle.UNRELATED)
                        .add(btnProveedores)
                        .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                        .add(btnReportes)
                        .add(18, 18, 18)
                        .add(btnUsuarios))
                    .add(layout.createSequentialGroup()
                        .add(27, 27, 27)
                        .add(layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                            .add(cbxMarcas, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                            .add(pestañasPrincipal, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 933, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(layout.createSequentialGroup()
                .add(panelHeader, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(layout.createParallelGroup(org.jdesktop.layout.GroupLayout.BASELINE)
                    .add(btnProductos)
                    .add(btnVentas)
                    .add(btnClientes)
                    .add(btnProveedores)
                    .add(btnReportes)
                    .add(btnUsuarios)
                    .add(lblMenuTitulo))
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(cbxMarcas, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(10, 10, 10)
                .add(pestañasPrincipal)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        Login login = new Login();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    private void btnVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVentasActionPerformed
        pestañasPrincipal.setSelectedIndex(1);
    }//GEN-LAST:event_btnVentasActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
       pestañasPrincipal.setSelectedIndex(2);
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProductosActionPerformed
    pestañasPrincipal.setSelectedIndex(0);      
    }//GEN-LAST:event_btnProductosActionPerformed

    private void btnProveedoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProveedoresActionPerformed
    pestañasPrincipal.setSelectedIndex(3);        // TODO add your handling code here:
    }//GEN-LAST:event_btnProveedoresActionPerformed

    private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
    pestañasPrincipal.setSelectedIndex(4);        // TODO add your handling code here:
    }//GEN-LAST:event_btnReportesActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
    pestañasPrincipal.setSelectedIndex(5);        // TODO add your handling code here:
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void cbxMarcasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxMarcasActionPerformed
    String marca = cbxMarcas.getSelectedItem().toString();
    mostrarCelulares(marca);        // TODO add your handling code here:
    }//GEN-LAST:event_cbxMarcasActionPerformed

    
    
   public JPanel crearTarjeta(String nombre, double precio, String imgNombre) {
    JPanel card = new JPanel();
    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
    card.setBackground(Color.WHITE);
    card.setBorder(new LineBorder(new Color(230, 230, 230), 1));

    // 1. Cargar la imagen con verificación de nulos
    try {
        // IMPORTANTE: .trim() elimina espacios invisibles que vienen de SQL
        java.net.URL imgURL = getClass().getResource("/imagenes/" + imgNombre.trim());
        
        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            Image img = icon.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);
            JLabel lblFoto = new JLabel(new ImageIcon(img));
            lblFoto.setAlignmentX(JLabel.CENTER_ALIGNMENT);
            card.add(lblFoto);
        } else {
            // Si entra aquí, es que el nombre en SQL no coincide con el archivo
            JLabel lblError = new JLabel("No existe: " + imgNombre);
            lblError.setAlignmentX(JLabel.CENTER_ALIGNMENT);
            card.add(lblError);
        }
    } catch (Exception e) {
        card.add(new JLabel("Error de carga"));
    }

    // 2. Nombre del Celular
    card.add(Box.createVerticalStrut(10)); // Espacio pequeño
    JLabel lblNom = new JLabel(nombre);
    lblNom.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
    lblNom.setAlignmentX(JLabel.CENTER_ALIGNMENT);
    card.add(lblNom);

    // 3. Precio
    JLabel lblPre = new JLabel("US$ " + precio);
    lblPre.setForeground(new Color(0, 102, 204));
    lblPre.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
    lblPre.setAlignmentX(JLabel.CENTER_ALIGNMENT);
    card.add(lblPre);
    // 4. Botón Seleccionar
    JButton btnSeleccionar = new JButton("Seleccionar");
    btnSeleccionar.setBackground(new Color(0, 153, 51)); // Verde éxito
    btnSeleccionar.setForeground(Color.WHITE);
    btnSeleccionar.setFocusPainted(false);
    btnSeleccionar.setAlignmentX(JButton.CENTER_ALIGNMENT);

    // Evento del botón
    btnSeleccionar.addActionListener(e -> {
        // Aquí es donde mandaremos los datos al carrito más adelante
        JOptionPane.showMessageDialog(null, "Agregado: " + nombre);
        agregarAlCarrito(nombre, precio); 
    });

    card.add(Box.createVerticalStrut(10)); // Espacio antes del botón
    card.add(btnSeleccionar);
    card.add(Box.createVerticalStrut(10)); // Espacio al final

    return card;
    
}
    
   
   
  public void agregarAlCarrito(String nombre, double precio) {
    int filaExiste = -1;

    // 1. Buscamos si el producto ya está en la tabla
    for (int i = 0; i < tablaVenta.getRowCount(); i++) {
        // Comparamos el nombre que está en la columna 1
        if (tablaVenta.getValueAt(i, 1).toString().equals(nombre)) {
            filaExiste = i; // Guardamos la posición si lo encuentra
            break;
        }
    }

    // 2. Si el producto YA EXISTE, sumamos cantidad
    if (filaExiste != -1) {
        int cantActual = Integer.parseInt(tablaVenta.getValueAt(filaExiste, 2).toString());
        int nuevaCant = cantActual + 1;
        double nuevoTotalFila = nuevaCant * precio;

        // Actualizamos la tabla en esa fila
        tablaVenta.setValueAt(nuevaCant, filaExiste, 2);
        tablaVenta.setValueAt(nuevoTotalFila, filaExiste, 4);
    } 
    // 3. Si es un producto NUEVO, creamos la fila
    else {
        Object[] fila = new Object[5];
        fila[0] = "CEL-" + (tablaVenta.getRowCount() + 1); // Genera un código simple
        fila[1] = nombre;
        fila[2] = 1;
        fila[3] = precio;
        fila[4] = precio; // El total es el mismo precio porque la cantidad es 1

        modeloVenta.addRow(fila);
    }

    // 4. Siempre recalculamos los totales generales (IVA 15%)
    calcularVenta();
    
    // Saltamos a la pestaña de ventas
    pestañasPrincipal.setSelectedIndex(1);
}
    
  
    
  public void mostrarCelulares(String marca) {
    // 1. Limpiamos el panel (tal cual lo hacías antes)
    panelContenedor.removeAll();
    
    // 2. Configuramos el Layout de nuevo
    panelContenedor.setLayout(new java.awt.GridLayout(0, 3, 15, 15));

    try {
        java.sql.Connection cn = Conexion.conectar();
        String sql;
        
        // Si la marca es "Todos", trae todo. Si no, filtra.
        if (marca.equals("Todos")) {
            sql = "SELECT * FROM productos";
        } else {
            sql = "SELECT * FROM productos WHERE categoria = '" + marca + "'";
        }

        java.sql.PreparedStatement pst = cn.prepareStatement(sql);
        java.sql.ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            String nom = rs.getString("nombre");
            double pre = rs.getDouble("precio");
            String img = rs.getString("imagen");
            
            // Usamos tu método crearTarjeta
            panelContenedor.add(crearTarjeta(nom, pre, img));
        }

        // 3. Refrescamos la pantalla
        panelContenedor.revalidate();
        panelContenedor.repaint();

    } catch (java.sql.SQLException e) {
        System.err.println("Error: " + e);
    }
}
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGenerarVenta;
    private javax.swing.JButton btnProductos;
    private javax.swing.JButton btnProveedores;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JButton btnVentas;
    private javax.swing.JComboBox<String> cbxMarcas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblHeaderTitulo;
    private javax.swing.JLabel lblIva;
    private javax.swing.JLabel lblMenuTitulo;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel panelContenedor;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JTabbedPane pestañasPrincipal;
    private javax.swing.JTable tablaVenta;
    private javax.swing.JTextField txtCedulaCliente;
    private javax.swing.JTextField txtNombreCliente;
    // End of variables declaration//GEN-END:variables


public void calcularVenta() {
    double subtotal = 0;
    
    for (int i = 0; i < tablaVenta.getRowCount(); i++) {
        // Sumamos la columna 4 (Total) de cada fila
        subtotal += Double.parseDouble(tablaVenta.getValueAt(i, 4).toString());
    }

    double iva = subtotal * 0.15;
    double totalFinal = subtotal + iva;

    // IMPORTANTE: Revisa que tus etiquetas se llamen exactamente así en el diseño:
    lblSubtotal.setText(String.format("%.2f", subtotal));
    lblIva.setText(String.format("%.2f", iva));
    lblTotal.setText(String.format("%.2f", totalFinal));
}

}

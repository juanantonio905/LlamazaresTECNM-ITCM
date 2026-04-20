package com.mycompany.almacenoxxo;


import java.awt.Toolkit;
import java.util.ArrayList; // <--- AGREGA ESTA LÍNEA
import javax.swing.table.DefaultTableModel;




public class TienditaOxxo extends javax.swing.JFrame {
    
    // AQUÍ VAN LAS CLASES QUE PIDEN EN LA IMAGEN 1
    ArrayList<Producto> inventario = new ArrayList<>();
    Movimiento movimientoActual = new Movimiento();
    
    // El logger que ya tienes se queda justo abajo
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TienditaOxxo.class.getName());

    public TienditaOxxo() {
        initComponents();
        this.setTitle("TIENDITA OXXO");
        this.setLocationRelativeTo(null);
        
        // Tu configuración de tabla (está perfecta)
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("PRODUCTO");
        modelo.addColumn("PRECIO");
        modelo.addColumn("CANTIDAD");
        modelo.addColumn("IMPORTE");
        modelo.addColumn("STATUS"); // Te sugiero agregar esta para lo de "Pendiente/Procesado"
        tblProductos.setModel(modelo);
    

}


 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnAgregar = new javax.swing.JButton();
        spnCantidad = new javax.swing.JSpinner();
        lblPrecio = new javax.swing.JLabel();
        lblImporte = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProductos = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        lblSubtotal = new javax.swing.JLabel();
        lblIVA = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        cboProducto = new javax.swing.JComboBox<>();
        cboTipoMovimiento = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("Producto");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setText("Cantidad");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("Precio");

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setText("Importe");

        btnAgregar.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        spnCantidad.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        spnCantidad.addChangeListener(this::spnCantidadStateChanged);

        lblPrecio.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblPrecio.setText("$ 0.00 mxn");

        lblImporte.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblImporte.setText("$ 0.00 mxn");

        tblProductos.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        tblProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblProductos);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel7.setText("Subtotal");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel8.setText("IVA");

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel9.setText("Total");

        lblSubtotal.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblSubtotal.setText("$ 0.00 mxn");

        lblIVA.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblIVA.setText("$ 0.00 mxn");

        lblTotal.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblTotal.setText("$ 0.00 mxn");

        jLabel13.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel13.setText("Tiendita");

        cboProducto.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        cboProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Seleccione un producto --", "Coca-Cola 600ml - $18.50", "Vikingo Clasico - $22.00", "Sabritas Sal 42g - $19.00", "Cafe Andatti Americano Gde - $24.00", "Sopa Maruchan Vaso - $18.00", "Agua Bonafont 1L - $15.00", "Gansito Bimbo - $16.00", "Doritos Nacho 58g - $20.50", "Sandwich Lonchibon - $38.00", "Chocolate Snickers - $22.00", "Pingüinos 2 pack - $21.50", "Monster Energy 473ml - $42.00", "Galletas Oreo 114g - $21.00", "Trident 12s - $14.50", "Burrito El Cazo - $25.00", "Cerveza Tecate Lata 473ml - $21.00", "Jugo del Valle 413ml - $17.00", "Leche Alpura 1L - $26.50", "Pan Blanco Bimbo Gde - $45.00", "Huevo 12 piezas - $38.00" }));
        cboProducto.addActionListener(this::cboProductoActionPerformed);

        cboTipoMovimiento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "--Seleccione --", "ENTRADA", "SALIDA" }));
        cboTipoMovimiento.addActionListener(this::cboTipoMovimientoActionPerformed);

        jButton1.setText("Procesar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGap(68, 68, 68)
                                .addComponent(jLabel13))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addGap(18, 18, 18)
                                        .addComponent(spnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addGap(18, 18, 18)
                                        .addComponent(cboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(103, 103, 103)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addGap(88, 88, 88)
                                        .addComponent(lblPrecio))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(cboTipoMovimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel4))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(0, 0, Short.MAX_VALUE)
                                                .addComponent(lblImporte))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jButton1)
                                                .addGap(0, 0, Short.MAX_VALUE)))))))
                        .addGap(37, 37, 37)
                        .addComponent(btnAgregar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(258, 258, 258)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblTotal))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblIVA))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(91, 91, 91)
                                .addComponent(lblSubtotal))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 813, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(76, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(cboTipoMovimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1))
                        .addGap(88, 88, 88)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(lblPrecio))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel4)
                                    .addComponent(lblImporte)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel1)
                                    .addComponent(cboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel2)
                                    .addComponent(spnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(124, 124, 124)
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(lblSubtotal))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(lblIVA))
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(lblTotal))
                .addGap(112, 112, 112))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
      String itemSeleccionado = cboProducto.getSelectedItem().toString();
    
    // 1. Validar selección
    if (itemSeleccionado.equals("-- Seleccione un producto --")) {
        return;
    }

    // 2. Extraer datos (Nombre y Precio)
    String nombre = itemSeleccionado.split(" - ")[0];
    double precio = Double.parseDouble(itemSeleccionado.substring(itemSeleccionado.lastIndexOf("$") + 1));
    int cant = Integer.parseInt(spnCantidad.getValue().toString());
    
    if (cant <= 0) return;

    // 3. Calcular Importe de esta fila
    double importeFila = precio * cant;

    // 4. Lógica de Objetos (POO para el PDF)
    Producto p = new Producto(nombre, 100); 
    Transaccion t = new Transaccion(p, cant);
    movimientoActual.agregarTransaccion(t);

    // 5. Agregar a la tabla (Producto, Precio, Cantidad, Importe, Status)
    DefaultTableModel modelo = (DefaultTableModel) tblProductos.getModel();
    modelo.addRow(new Object[]{nombre, precio, cant, importeFila, t.status}); 

    // 6. ACTUALIZAR TOTALES (Aquí estaba el fallo)
    double acumuladoSubtotal = 0;
    
    // Recorremos toda la tabla y sumamos la columna 3 (donde está el importe)
    for (int i = 0; i < modelo.getRowCount(); i++) {
        // Usamos Double.parseDouble para asegurar que el valor de la tabla se lea como número
        Object valorCelda = modelo.getValueAt(i, 3);
        acumuladoSubtotal += Double.parseDouble(valorCelda.toString());
    }

    double iva = acumuladoSubtotal * 0.16;
    double total = acumuladoSubtotal + iva;

    // 7. Mostrar en los Labels con formato de 2 decimales
    lblSubtotal.setText("$ " + String.format("%.2f", acumuladoSubtotal));
    lblIVA.setText("$ " + String.format("%.2f", iva));
    lblTotal.setText("$ " + String.format("%.2f", total));
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void cboProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProductoActionPerformed
        String seleccion = cboProducto.getSelectedItem().toString();
    
    if (seleccion.equals("-- Seleccione un producto --")) {
        lblPrecio.setText("$ 0.00");
        lblImporte.setText("$ 0.00 mxn");
    } else {
        // 1. Extraer precio
        double precio = Double.parseDouble(seleccion.substring(seleccion.lastIndexOf("$") + 1));
        lblPrecio.setText("$ " + precio);
        
        // 2. Calcular importe inmediato
        int cantidad = Integer.parseInt(spnCantidad.getValue().toString());
        double importe = precio * cantidad;
        lblImporte.setText("$ " + String.format("%.2f", importe) + " mxn");
    }
    }//GEN-LAST:event_cboProductoActionPerformed

    private void spnCantidadStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_spnCantidadStateChanged
        String seleccion = cboProducto.getSelectedItem().toString();
    
    if (!seleccion.equals("-- Seleccione un producto --")) {
        double precio = Double.parseDouble(seleccion.substring(seleccion.lastIndexOf("$") + 1));
        int cantidad = Integer.parseInt(spnCantidad.getValue().toString());
        double importe = precio * cantidad;
        
        lblImporte.setText("$ " + String.format("%.2f", importe) + " mxn");
    }
    }//GEN-LAST:event_spnCantidadStateChanged

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
     DefaultTableModel modelo = (DefaultTableModel) tblProductos.getModel();
    
    // Validamos que la tabla no esté vacía
    if (modelo.getRowCount() == 0) {
        javax.swing.JOptionPane.showMessageDialog(this, "No hay productos en la lista.");
        return;
    }

    // 1. Decirle al objeto Movimiento qué tipo es (Entrada o Salida)
    String tipo = cboTipoMovimiento.getSelectedItem().toString();
    movimientoActual.tipo = tipo; 
    
    // 2. Procesar la lógica (esto usa tus clases Producto y Transaccion)
    movimientoActual.procesarTransacciones();
    
    // 3. Actualizar la tabla visualmente
    for (int i = 0; i < modelo.getRowCount(); i++) {
        modelo.setValueAt("Procesado", i, 4); // La columna 4 es la de STATUS
    }

    javax.swing.JOptionPane.showMessageDialog(this, "Inventario actualizado como: " + tipo);      
    }//GEN-LAST:event_jButton1ActionPerformed

    private void cboTipoMovimientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoMovimientoActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) tblProductos.getModel();
    modelo.setRowCount(0); // Borra las filas de la tabla
    
    // Reiniciamos el objeto movimientoActual
    movimientoActual = new Movimiento(); 
    
    // Reiniciamos los labels de dinero
    lblSubtotal.setText("$ 0.00");
    lblIVA.setText("$ 0.00");
    lblTotal.setText("$ 0.00");
    
    System.out.println("Cambiado a: " + cboTipoMovimiento.getSelectedItem().toString());
    }//GEN-LAST:event_cboTipoMovimientoActionPerformed

    
    public static void main(String args[]) {
      
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(() -> new TienditaOxxo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JComboBox<String> cboProducto;
    private javax.swing.JComboBox<String> cboTipoMovimiento;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblIVA;
    private javax.swing.JLabel lblImporte;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JSpinner spnCantidad;
    private javax.swing.JTable tblProductos;
    // End of variables declaration//GEN-END:variables

    private void actualizarTotales() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

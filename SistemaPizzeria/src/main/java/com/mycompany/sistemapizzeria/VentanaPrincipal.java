package com.mycompany.sistemapizzeria;

import javax.swing.JOptionPane;
import java.time.LocalTime;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class VentanaPrincipal extends javax.swing.JFrame {


    // --- VARIABLES EXISTENTES ---
    double subtotal = 0.0;
    double descuentoPorcentaje = 10.0;
    java.time.LocalTime horaCreacion;

    // --- VARIABLES DE LÓGICA ---
    List<Pedido> historial = new ArrayList<>();
    Pedido pedidoActual = new Pedido(new Cliente("Cliente General", 10.0));

    public VentanaPrincipal() {
        initComponents();
        jTextArea2.setEditable(false);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jComboBox1 = new javax.swing.JComboBox<>();
        btnAnadir = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione un ingrediente", "Queso Extra $40.00", "Peperoni $30.00", "Jamón $20.00", "Tocino $35.00", "Piña $15.00", "Champiñones $15.00", "Carne Molida $45.00", "Pimiento $10.00", "Aceitunas $20.00", "Pollo $45.00" }));

        btnAnadir.setText("Añadir");
        btnAnadir.addActionListener(this::btnAnadirActionPerformed);

        jButton2.setText("Confirmar Pedido");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Cancelar Pedido");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jTextArea2.setEditable(false);
        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane2.setViewportView(jTextArea2);

        jLabel2.setText("Total (con desc):");

        jButton1.setText("Quitar ingrediente");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(btnAnadir)
                .addGap(0, 521, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1)
                    .addComponent(jButton3)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAnadir))
                        .addGap(31, 31, 31)
                        .addComponent(jButton1)
                        .addGap(86, 86, 86)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(59, 59, 59)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2)
                        .addGap(27, 27, 27)
                        .addComponent(jButton3)))
                .addContainerGap(114, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
 if (pedidoActual.productos.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "El pedido está vacío.");
        return;
    }

    // 1. Pedimos el nombre (como ya lo hacías)
    String nombre = javax.swing.JOptionPane.showInputDialog(this, "Nombre del Cliente:");
    if (nombre == null || nombre.trim().isEmpty()) nombre = "Cliente General";
    
    // 2. Seteamos los datos
    pedidoActual.cliente.nombre = nombre;
    pedidoActual.colocarPedido(); 
    
    // --- ESTA ES LA MAGIA ---
    pedidoActual.entregarPedido(); // Lo marcamos como entregado de una vez
    
    // 3. Lo guardamos en el historial
    historial.add(pedidoActual);
    
    // 4. LLAMAMOS A LA TABLA (Para que aparezca el nombre y el estado)
    actualizarTablaAdmin();
    
    // 5. Limpiamos la interfaz para el siguiente cliente
    jTextArea2.setText("");
    subtotal = 0.0;
    pedidoActual = new Pedido(new Cliente("General", 10.0));
    
    javax.swing.JOptionPane.showMessageDialog(this, "Pedido Registrado y Entregado con éxito.");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
    if (this.horaCreacion == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "No hay pedido para cancelar.");
        return;
    }

    long mins = java.time.Duration.between(this.horaCreacion, java.time.LocalTime.now()).toMinutes();

    if (mins < 5) {
        subtotal = 0;
        jTextArea2.setText("");
        jLabel2.setText("Total (con desc): $0.00");
        btnAnadir.setEnabled(true);
        this.horaCreacion = null;
        javax.swing.JOptionPane.showMessageDialog(this, "Pedido Cancelado.");
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Demasiado tarde. Han pasado " + mins + " minutos.");
    }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void btnAnadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnadirActionPerformed
   if (jComboBox1.getSelectedIndex() <= 0) return;

    String item = jComboBox1.getSelectedItem().toString();
    // Extraemos nombre y precio del texto del combo
    String nombre = item.split("\\$")[0].trim();
    double precio = Double.parseDouble(item.split("\\$")[1].trim());

    // USAMOS EL OBJETO QUE DABA ERROR
    pedidoActual.agregarIngrediente(new Ingrediente(nombre, precio));
    
    jTextArea2.append(nombre + " - $" + precio + "\n");
    jLabel2.setText("Total (con desc): $" + String.format("%.2f", pedidoActual.calcularTotal()));
    jComboBox1.setSelectedIndex(0);
    }//GEN-LAST:event_btnAnadirActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    // 1. Verificamos si hay algo que quitar en la lista lógica
    if (!pedidoActual.productos.isEmpty()) {
        
        // 2. Quitamos el último ingrediente de la lista interna
        int ultimoIndice = pedidoActual.productos.size() - 1;
        pedidoActual.productos.remove(ultimoIndice);
        
        // 3. Limpiamos el TextArea y volvemos a escribir todo lo que queda
        jTextArea2.setText(""); 
        for (Ingrediente ing : pedidoActual.productos) {
            jTextArea2.append(ing.nombre + " - $" + ing.precio + "\n");
        }
        
        // 4. Actualizamos el total en la etiqueta
        double totalConDesc = pedidoActual.calcularTotal();
        jLabel2.setText("Total (con desc): $" + String.format("%.2f", totalConDesc));
        
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "No hay ingredientes para quitar.");
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
     /* Establecer el look and feel (estética de la ventana) */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Crear y mostrar el formulario */
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        }); // <-- Aquí estaba el error, faltaba el paréntesis y sobraba el punto y coma de arriba
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnadir;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea2;
    // End of variables declaration//GEN-END:variables

        private void actualizarTablaAdmin() {
         // Importante: jTable1 debe ser el nombre de tu tabla en el diseño
    javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) jTable1.getModel();
    
    // Limpiamos filas viejas
    modelo.setRowCount(0); 
    
    // Si la tabla no tiene columnas definidas en el diseño, puedes forzarlas aquí
    if (modelo.getColumnCount() == 0) {
        modelo.addColumn("Cliente");
        modelo.addColumn("Estado");
        modelo.addColumn("Total");
    }

    // Llenamos con lo que hay en el historial
    for (Pedido p : historial) {
        modelo.addRow(new Object[]{
            p.cliente.nombre, 
            p.status,       // Aquí saldrá "entregado"
            "$" + p.calcularTotal()
        });
    }
        }

}
    // --- ESTO VA DESPUÉS DE LA ÚLTIMA LLAVE DE TU VENTANA ---

class Cliente {
    String nombre;
    double porcentajeDescuento;

    public Cliente(String nombre, double descuento) {
        this.nombre = nombre;
        this.porcentajeDescuento = descuento;
    }
}

class Pedido {
    java.util.List<Ingrediente> productos = new java.util.ArrayList<>();
    String status = "En proceso"; 
    java.time.LocalDateTime fechaCreacion;
    Cliente cliente;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void agregarIngrediente(Ingrediente ingrediente) {
        productos.add(ingrediente);
    }

    public double calcularTotal() {
        double subtotal = 0;
        for (Ingrediente i : productos) subtotal += i.precio;
        double descuento = subtotal * (cliente.porcentajeDescuento / 100.0);
        return subtotal - descuento;
    }

    public void colocarPedido() {
        this.status = "solicitado";
        this.fechaCreacion = java.time.LocalDateTime.now();
    }

    public void entregarPedido() {
        this.status = "entregado";
    }
}

class Ingrediente {
    String nombre;
    double precio;

    public Ingrediente(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
}

package views;

import controllers.ClienteController;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Cliente;
import model.Endereco;

public class ConsultarClienteForm extends javax.swing.JFrame {

    private int idCliente = 0;
    private ArrayList<Cliente> cliente;
    private ClienteController controller;
    public ConsultarClienteForm() 
    {
        initComponents();
        controller = new ClienteController();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lb_Titulo = new javax.swing.JLabel();
        btn_ConsultarClientes = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        btn_GerenciarClientes = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lb_Titulo.setFont(new java.awt.Font("Papyrus", 0, 24)); // NOI18N
        lb_Titulo.setForeground(new java.awt.Color(0, 0, 0));
        lb_Titulo.setText("Consulta de Clientes");

        btn_ConsultarClientes.setBackground(new java.awt.Color(51, 51, 51));
        btn_ConsultarClientes.setFont(new java.awt.Font("Papyrus", 0, 12)); // NOI18N
        btn_ConsultarClientes.setForeground(new java.awt.Color(255, 255, 255));
        btn_ConsultarClientes.setText("Buscar");
        btn_ConsultarClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ConsultarClientesActionPerformed(evt);
            }
        });

        tblClientes.setBackground(new java.awt.Color(255, 255, 255));
        tblClientes.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        tblClientes.setFont(new java.awt.Font("Papyrus", 0, 12)); // NOI18N
        tblClientes.setForeground(new java.awt.Color(0, 0, 0));
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "Nome", "Cpf", "Nascimento", "Cep", "Rua", "Numero", "Bairro", "Cidade", "UF", "Complemento"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblClientes.setToolTipText("");
        tblClientes.setGridColor(new java.awt.Color(255, 255, 255));
        tblClientes.setSelectionBackground(new java.awt.Color(204, 255, 255));
        tblClientes.setSelectionForeground(new java.awt.Color(30, 30, 30));
        tblClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblClientesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblClientes);

        btn_GerenciarClientes.setText("Gerenciar Clientes");
        btn_GerenciarClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_GerenciarClientesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1013, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(405, 405, 405)
                                .addComponent(btn_GerenciarClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(390, 390, 390)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lb_Titulo, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(btn_ConsultarClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(36, 36, 36)))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lb_Titulo)
                .addGap(18, 18, 18)
                .addComponent(btn_ConsultarClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_GerenciarClientes)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_ConsultarClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ConsultarClientesActionPerformed
    try {
        this.cliente = controller.buscarClientes();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage());
        Logger.getLogger(ConsultarClienteForm.class.getName()).log(Level.SEVERE, null, ex);
        return;
    }

    DefaultTableModel model = (DefaultTableModel) tblClientes.getModel();
    model.setRowCount(0);

    if (this.cliente != null) {
        for (Cliente cli : this.cliente) {
            Endereco end = cli.getEndereco();

            model.addRow(new Object[]{
                cli.getId(),
                cli.getNome(),
                cli.getCpf(),
                cli.getDataNascimento(),
                end != null ? end.getCep() : "",
                end != null ? end.getRua() : "",
                end != null ? end.getNumero() : "",
                end != null ? end.getBairro() : "",
                end != null ? end.getCidade() : "",
                end != null && end.getUf() != null ? end.getUf().toString() : "",
                end != null ? end.getComplemento() : ""
            });}
        }
    }//GEN-LAST:event_btn_ConsultarClientesActionPerformed

    private void btn_GerenciarClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_GerenciarClientesActionPerformed
    if (idCliente != 0 || this.cliente != null) {
        for (Cliente cli : this.cliente) {
            if (cli.getId() == idCliente) {
                GerenciarClienteForm gcf = new GerenciarClienteForm(cli);
                gcf.setVisible(true);
                gcf.setLocationRelativeTo(null);
                this.setVisible(false);
                break;
            }
        }
    }
        
    }//GEN-LAST:event_btn_GerenciarClientesActionPerformed

    private void tblClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblClientesMouseClicked
        int linha = tblClientes.getSelectedRow();
        if(linha != -1)
        {
            idCliente = (int)tblClientes.getValueAt(linha, 0);
        }
    }//GEN-LAST:event_tblClientesMouseClicked

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ConsultarClienteForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ConsultarClienteForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ConsultarClienteForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ConsultarClienteForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ConsultarClienteForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_ConsultarClientes;
    private javax.swing.JButton btn_GerenciarClientes;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lb_Titulo;
    private javax.swing.JTable tblClientes;
    // End of variables declaration//GEN-END:variables
}

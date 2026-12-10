/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package views;
public class HomeForm extends javax.swing.JFrame {
   
    public HomeForm() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menu_Bar = new javax.swing.JMenuBar();
        menu_Cadastro = new javax.swing.JMenu();
        mItem_CadatroProduto = new javax.swing.JMenuItem();
        mItem_ConsultarProduto = new javax.swing.JMenuItem();
        menu_Funcionarios = new javax.swing.JMenu();
        mItem_CadastroFuncionario = new javax.swing.JMenuItem();
        mItem_ConsultaFuncionario = new javax.swing.JMenuItem();
        menu_Venda = new javax.swing.JMenu();
        mItem_CadastroCliente = new javax.swing.JMenuItem();
        ClientesConsulta = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        menu_Cadastro.setText("Produtos");

        mItem_CadatroProduto.setText("Cadastro");
        mItem_CadatroProduto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mItem_CadatroProdutoActionPerformed(evt);
            }
        });
        menu_Cadastro.add(mItem_CadatroProduto);

        mItem_ConsultarProduto.setText("Consultar");
        mItem_ConsultarProduto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mItem_ConsultarProdutoActionPerformed(evt);
            }
        });
        menu_Cadastro.add(mItem_ConsultarProduto);

        menu_Bar.add(menu_Cadastro);

        menu_Funcionarios.setText("Funcionários");

        mItem_CadastroFuncionario.setText("Cadastro");
        mItem_CadastroFuncionario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mItem_CadastroFuncionarioActionPerformed(evt);
            }
        });
        menu_Funcionarios.add(mItem_CadastroFuncionario);

        mItem_ConsultaFuncionario.setText("Consulta");
        mItem_ConsultaFuncionario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mItem_ConsultaFuncionarioActionPerformed(evt);
            }
        });
        menu_Funcionarios.add(mItem_ConsultaFuncionario);

        menu_Bar.add(menu_Funcionarios);

        menu_Venda.setText("Clientes");

        mItem_CadastroCliente.setText("Cadastro");
        mItem_CadastroCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mItem_CadastroClienteActionPerformed(evt);
            }
        });
        menu_Venda.add(mItem_CadastroCliente);

        ClientesConsulta.setText("Consulta");
        ClientesConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClientesConsultaActionPerformed(evt);
            }
        });
        menu_Venda.add(ClientesConsulta);

        menu_Bar.add(menu_Venda);

        setJMenuBar(menu_Bar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 661, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 344, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mItem_CadatroProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mItem_CadatroProdutoActionPerformed
        CadastroProdutosForm cpf = new CadastroProdutosForm();
        cpf.setVisible(true);
        cpf.setLocationRelativeTo(null);
        this.setVisible(false);
    }//GEN-LAST:event_mItem_CadatroProdutoActionPerformed

    private void mItem_CadastroFuncionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mItem_CadastroFuncionarioActionPerformed
        CadastroFuncionarioForm cff = new CadastroFuncionarioForm();
        cff.setVisible(true);
        cff.setLocationRelativeTo(null);
        this.setVisible(false);
    }//GEN-LAST:event_mItem_CadastroFuncionarioActionPerformed

    private void mItem_CadastroClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mItem_CadastroClienteActionPerformed
        CadastroClienteForm cf = new CadastroClienteForm();
        cf.setVisible(true);
        cf.setLocationRelativeTo(null);
        this.setVisible(false);
    }//GEN-LAST:event_mItem_CadastroClienteActionPerformed

    private void mItem_ConsultarProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mItem_ConsultarProdutoActionPerformed
        ConsultarProdutosForm cp = new ConsultarProdutosForm();
        cp.setVisible(true);
        cp.setLocationRelativeTo(null);
    }//GEN-LAST:event_mItem_ConsultarProdutoActionPerformed

    private void ClientesConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClientesConsultaActionPerformed
        ConsultarClienteForm cp = new ConsultarClienteForm();
        cp.setVisible(true);
        cp.setLocationRelativeTo(null);
    }//GEN-LAST:event_ClientesConsultaActionPerformed

    private void mItem_ConsultaFuncionarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mItem_ConsultaFuncionarioActionPerformed
        ConsultarFuncionarioForm cof = new ConsultarFuncionarioForm();
        cof.setVisible(true);
        cof.setLocationRelativeTo(null);
        this.setVisible(false);
    }//GEN-LAST:event_mItem_ConsultaFuncionarioActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(HomeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HomeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HomeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HomeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HomeForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem ClientesConsulta;
    private javax.swing.JMenuItem mItem_CadastroCliente;
    private javax.swing.JMenuItem mItem_CadastroFuncionario;
    private javax.swing.JMenuItem mItem_CadatroProduto;
    private javax.swing.JMenuItem mItem_ConsultaFuncionario;
    private javax.swing.JMenuItem mItem_ConsultarProduto;
    private javax.swing.JMenuBar menu_Bar;
    private javax.swing.JMenu menu_Cadastro;
    private javax.swing.JMenu menu_Funcionarios;
    private javax.swing.JMenu menu_Venda;
    // End of variables declaration//GEN-END:variables
}

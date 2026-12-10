/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package views;

import controllers.ClienteController;
import java.awt.Component;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import model.Cliente;
import model.Endereco;
import model.enums.EUf;

public class GerenciarClienteForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GerenciarClienteForm.class.getName());
    private Endereco endereco = null;
    private Cliente cliente = null;
    private ClienteController controller;
    
    public GerenciarClienteForm() {
        initComponents();
    }
    public GerenciarClienteForm(Cliente cliente) {
        initComponents();
        this.cliente = cliente;
        
        controller = new ClienteController();
        
        cb_Endereco.setSelected(false);
        
        for(EUf uf : EUf.values()){
            cb_UF.addItem(uf.toString());
        }
        
        tf_Nome.setText(cliente.getNome());
        tf_Cpf.setText(cliente.getCpf());
        dp_DataNascimento.setDate(cliente.getDataNascimento());
        
        if(cliente.getEndereco() != null)
        {
            cb_Endereco.setSelected(true);
            tf_Rua.setText(cliente.getEndereco().getRua());
            tf_Bairro.setText(cliente.getEndereco().getBairro());
            tf_Cep.setText(cliente.getEndereco().getCep());
            tf_Numero.setText(cliente.getEndereco().getNumero());
            tf_Cidade.setText(cliente.getEndereco().getCidade());
            tf_Complemento.setText(cliente.getEndereco().getComplemento());
            cb_UF.setSelectedItem(cliente.getEndereco().getUf().toString());
        }
        
    }
    

 @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn_Salvar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        tf_Nome = new javax.swing.JTextField();
        lb_Nome = new javax.swing.JLabel();
        tf_Cpf = new javax.swing.JTextField();
        lb_Cpf = new javax.swing.JLabel();
        dp_DataNascimento = new com.github.lgooddatepicker.components.DatePicker();
        lb_DataNascimento = new javax.swing.JLabel();
        lb_Titulo = new javax.swing.JLabel();
        pn_Endereco = new javax.swing.JPanel();
        tf_Cep = new javax.swing.JTextField();
        lb_Nome1 = new javax.swing.JLabel();
        tf_Rua = new javax.swing.JTextField();
        lb_Nome2 = new javax.swing.JLabel();
        lb_Nome3 = new javax.swing.JLabel();
        tf_Bairro = new javax.swing.JTextField();
        tf_Numero = new javax.swing.JTextField();
        lb_Nome4 = new javax.swing.JLabel();
        tf_Cidade = new javax.swing.JTextField();
        lb_Nome5 = new javax.swing.JLabel();
        tf_Complemento = new javax.swing.JTextField();
        lb_Nome6 = new javax.swing.JLabel();
        lb_Nome7 = new javax.swing.JLabel();
        cb_UF = new javax.swing.JComboBox<>();
        cb_Endereco = new javax.swing.JCheckBox();
        btn_Excluir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        btn_Salvar.setText("Salvar");
        btn_Salvar.addActionListener(this::btn_SalvarActionPerformed);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados Pessoais"));

        lb_Nome.setText("Nome Completo");

        lb_Cpf.setText("CPF");

        lb_DataNascimento.setText("Data Nascimento");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tf_Nome, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Nome))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lb_Cpf)
                    .addComponent(tf_Cpf, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lb_DataNascimento)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(dp_DataNascimento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lb_DataNascimento)
                        .addGap(9, 9, 9)
                        .addComponent(dp_DataNascimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lb_Cpf)
                        .addGap(7, 7, 7)
                        .addComponent(tf_Cpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lb_Nome)
                        .addGap(7, 7, 7)
                        .addComponent(tf_Nome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        lb_Titulo.setText("Cadastro de Cliente");
        lb_Titulo.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        pn_Endereco.setBorder(javax.swing.BorderFactory.createTitledBorder("Endereço"));

        lb_Nome1.setText("CEP");

        lb_Nome2.setText("Rua");

        lb_Nome3.setText("Bairro");

        lb_Nome4.setText("Número");

        lb_Nome5.setText("Cidade");

        lb_Nome6.setText("Complemento");

        lb_Nome7.setText("UF");

        cb_Endereco.setSelected(true);
        cb_Endereco.addItemListener(this::cb_EnderecoItemStateChanged);

        javax.swing.GroupLayout pn_EnderecoLayout = new javax.swing.GroupLayout(pn_Endereco);
        pn_Endereco.setLayout(pn_EnderecoLayout);
        pn_EnderecoLayout.setHorizontalGroup(
            pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_EnderecoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_EnderecoLayout.createSequentialGroup()
                        .addComponent(tf_Numero, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tf_Cidade, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lb_Nome7)
                            .addComponent(cb_UF, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pn_EnderecoLayout.createSequentialGroup()
                                .addComponent(lb_Nome6)
                                .addContainerGap(153, Short.MAX_VALUE))
                            .addComponent(tf_Complemento)))
                    .addGroup(pn_EnderecoLayout.createSequentialGroup()
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lb_Nome1)
                            .addComponent(tf_Cep, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pn_EnderecoLayout.createSequentialGroup()
                                .addComponent(lb_Nome4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lb_Nome5)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tf_Rua, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lb_Nome2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pn_EnderecoLayout.createSequentialGroup()
                                .addComponent(lb_Nome3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cb_Endereco)
                                .addContainerGap())
                            .addComponent(tf_Bairro)))))
        );
        pn_EnderecoLayout.setVerticalGroup(
            pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_EnderecoLayout.createSequentialGroup()
                .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_EnderecoLayout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lb_Nome1)
                            .addComponent(lb_Nome2)
                            .addComponent(lb_Nome3)))
                    .addGroup(pn_EnderecoLayout.createSequentialGroup()
                        .addComponent(cb_Endereco)
                        .addGap(7, 7, 7)
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_Rua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_Bairro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_Cep, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(17, 17, 17)
                .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_EnderecoLayout.createSequentialGroup()
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pn_EnderecoLayout.createSequentialGroup()
                                .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lb_Nome4)
                                    .addComponent(lb_Nome5))
                                .addGap(7, 7, 7))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_EnderecoLayout.createSequentialGroup()
                                .addComponent(lb_Nome7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(pn_EnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_Numero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_Cidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_Complemento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cb_UF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lb_Nome6))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        btn_Excluir.setText("Exluir");
        btn_Excluir.addActionListener(this::btn_ExcluirActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pn_Endereco, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lb_Titulo)
                        .addGap(170, 170, 170))))
            .addGroup(layout.createSequentialGroup()
                .addGap(127, 127, 127)
                .addComponent(btn_Salvar, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(btn_Excluir, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lb_Titulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pn_Endereco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_Excluir)
                    .addComponent(btn_Salvar))
                .addContainerGap(44, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_SalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalvarActionPerformed
        
        try {
            if(cb_Endereco.isSelected()){
            String cep = tf_Cep.getText();
            String rua = tf_Rua.getText();
            String numero = tf_Numero.getText();
            String bairro = tf_Bairro.getText();
            String cidade = tf_Cidade.getText();
            EUf uf = EUf.valueOf(cb_UF.getSelectedItem().toString());
            String complemento = tf_Complemento.getText();
            
            Endereco endereco = new Endereco(cep, rua, bairro, numero, cidade, uf, complemento);
            }
            else
            {
                endereco = null;
            }
            
            cliente.setEndereco(endereco);
            
        controller.atualizarCliente(cliente);
        JOptionPane.showMessageDialog(this, "as informações do cliente " + cliente.getNome() +" foram atualizadas com sucesso");
        this.setVisible(false);  
        }
        catch(SQLException ex){
            System.getLogger(GerenciarClienteForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            JOptionPane.showMessageDialog(this, ex.getMessage());
        };
        
    }//GEN-LAST:event_btn_SalvarActionPerformed

    private void cb_EnderecoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cb_EnderecoItemStateChanged

        if (!cb_Endereco.isSelected()) {
            for (Component c : pn_Endereco.getComponents()) {
                if (c != cb_Endereco) {
                    c.setEnabled(false);
                }
            }
            endereco = null;
        } else {
            for (Component c : pn_Endereco.getComponents()) {
                c.setEnabled(true);
            }
        }
    }//GEN-LAST:event_cb_EnderecoItemStateChanged

    private void btn_ExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ExcluirActionPerformed
        
        try {
            controller.excluirCliente(cliente.getId());
            JOptionPane.showMessageDialog(this, "Cliente" + cliente.getNome() +" foi excluido com sucesso");
            this.setVisible(false);
            
        } catch (SQLException ex) {
            System.getLogger(GerenciarClienteForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
        
    }//GEN-LAST:event_btn_ExcluirActionPerformed

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        ConsultarClienteForm ccf = new ConsultarClienteForm();
        ccf.setLocationRelativeTo(null);
        ccf.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_formWindowClosed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new GerenciarClienteForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Excluir;
    private javax.swing.JButton btn_Salvar;
    private javax.swing.JCheckBox cb_Endereco;
    private javax.swing.JComboBox<String> cb_UF;
    private com.github.lgooddatepicker.components.DatePicker dp_DataNascimento;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lb_Cpf;
    private javax.swing.JLabel lb_DataNascimento;
    private javax.swing.JLabel lb_Nome;
    private javax.swing.JLabel lb_Nome1;
    private javax.swing.JLabel lb_Nome2;
    private javax.swing.JLabel lb_Nome3;
    private javax.swing.JLabel lb_Nome4;
    private javax.swing.JLabel lb_Nome5;
    private javax.swing.JLabel lb_Nome6;
    private javax.swing.JLabel lb_Nome7;
    private javax.swing.JLabel lb_Titulo;
    private javax.swing.JPanel pn_Endereco;
    private javax.swing.JTextField tf_Bairro;
    private javax.swing.JTextField tf_Cep;
    private javax.swing.JTextField tf_Cidade;
    private javax.swing.JTextField tf_Complemento;
    private javax.swing.JTextField tf_Cpf;
    private javax.swing.JTextField tf_Nome;
    private javax.swing.JTextField tf_Numero;
    private javax.swing.JTextField tf_Rua;
    // End of variables declaration//GEN-END:variables
}


package views;

import controllers.ProdutoController;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import model.Alimento;
import model.Bebida;
import model.Suprimento;
import model.enums.ETipoAlimento;
import model.enums.ETipoBebida;
import model.enums.EUnidadeMedida;


public class CadastroProdutosForm extends javax.swing.JFrame {
  
    private String categoria = "";
    
    public CadastroProdutosForm() {
        initComponents();
        radio_Suprimento.setSelected(true);
        
        for(Enum<ETipoAlimento> e : ETipoAlimento.values())
            cbox_TipoAlimento.addItem(e.toString());
        
        for(Enum<ETipoBebida> e : ETipoBebida.values())
            cbox_TipoBebida.addItem(e.toString());
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        group_Categoria = new javax.swing.ButtonGroup();
        group_Alcoolico = new javax.swing.ButtonGroup();
        lb_Alimento = new javax.swing.JLabel();
        lb_Bebidas = new javax.swing.JLabel();
        lb_Suprimento = new javax.swing.JLabel();
        lb_Titulo = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        tf_Descricao = new javax.swing.JTextField();
        tf_Preco = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        tf_Marca = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        tf_Tamanho = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cbx_UnidadeMedida = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        radio_Suprimento = new javax.swing.JRadioButton();
        radio_Alimento = new javax.swing.JRadioButton();
        radio_Bebida = new javax.swing.JRadioButton();
        pn_Bebida = new javax.swing.JPanel();
        lb_TipoAlimento = new javax.swing.JLabel();
        cbox_TipoBebida = new javax.swing.JComboBox<>();
        radio_Sim = new javax.swing.JRadioButton();
        radio_Nao = new javax.swing.JRadioButton();
        lb_TipoAlimento2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        tf_Sabor = new javax.swing.JTextField();
        pn_Alimento = new javax.swing.JPanel();
        lb_TipoAlimento1 = new javax.swing.JLabel();
        cbox_TipoAlimento = new javax.swing.JComboBox<>();
        btn_Cadastrar = new javax.swing.JButton();
        dp_Validade = new com.github.lgooddatepicker.components.DatePicker();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        lb_Titulo.setText("Cadastro de Produto");
        lb_Titulo.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jLabel2.setText("Descrição");

        jLabel3.setText("Preço");

        jLabel4.setText("Marca");

        jLabel5.setText("Validade");

        jLabel6.setText("Tamanho");

        cbx_UnidadeMedida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ml", "Litro", "Grama", "Kg" }));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Categoria"));

        group_Categoria.add(radio_Suprimento);
        radio_Suprimento.setText("Suprimento");
        radio_Suprimento.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radio_SuprimentoItemStateChanged(evt);
            }
        });

        group_Categoria.add(radio_Alimento);
        radio_Alimento.setText("Alimento");
        radio_Alimento.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radio_AlimentoItemStateChanged(evt);
            }
        });

        group_Categoria.add(radio_Bebida);
        radio_Bebida.setText("Bebida");
        radio_Bebida.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radio_BebidaItemStateChanged(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(radio_Suprimento)
                .addGap(18, 18, 18)
                .addComponent(radio_Alimento)
                .addGap(18, 18, 18)
                .addComponent(radio_Bebida)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(radio_Alimento)
                    .addComponent(radio_Bebida)
                    .addComponent(radio_Suprimento))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pn_Bebida.setBorder(javax.swing.BorderFactory.createTitledBorder("Bebida"));

        lb_TipoAlimento.setText("Tipo Bebida");

        radio_Sim.setText("Não");

        radio_Nao.setText("Sim");

        lb_TipoAlimento2.setText("Alcoólico");

        jLabel7.setText("Sabor");

        javax.swing.GroupLayout pn_BebidaLayout = new javax.swing.GroupLayout(pn_Bebida);
        pn_Bebida.setLayout(pn_BebidaLayout);
        pn_BebidaLayout.setHorizontalGroup(
            pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_BebidaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_BebidaLayout.createSequentialGroup()
                        .addGroup(pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pn_BebidaLayout.createSequentialGroup()
                                .addComponent(lb_TipoAlimento)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(cbox_TipoBebida, 0, 147, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lb_TipoAlimento2)
                            .addGroup(pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(radio_Nao)
                                .addComponent(radio_Sim)))
                        .addGap(14, 14, 14))
                    .addGroup(pn_BebidaLayout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pn_BebidaLayout.createSequentialGroup()
                        .addComponent(tf_Sabor)
                        .addContainerGap())))
        );
        pn_BebidaLayout.setVerticalGroup(
            pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_BebidaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lb_TipoAlimento2)
                    .addComponent(lb_TipoAlimento, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbox_TipoBebida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(radio_Sim))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pn_BebidaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(radio_Nao))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(tf_Sabor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pn_Alimento.setBorder(javax.swing.BorderFactory.createTitledBorder("Alimento"));

        lb_TipoAlimento1.setText("Tipo Alimento");

        javax.swing.GroupLayout pn_AlimentoLayout = new javax.swing.GroupLayout(pn_Alimento);
        pn_Alimento.setLayout(pn_AlimentoLayout);
        pn_AlimentoLayout.setHorizontalGroup(
            pn_AlimentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_AlimentoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pn_AlimentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lb_TipoAlimento1)
                    .addComponent(cbox_TipoAlimento, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(11, Short.MAX_VALUE))
        );
        pn_AlimentoLayout.setVerticalGroup(
            pn_AlimentoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_AlimentoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lb_TipoAlimento1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbox_TipoAlimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btn_Cadastrar.setText("Cadastrar");
        btn_Cadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_CadastrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tf_Descricao)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(pn_Alimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btn_Cadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(pn_Bebida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lb_Alimento)
                                .addGap(28, 28, 28)
                                .addComponent(lb_Bebidas)
                                .addGap(18, 18, 18)
                                .addComponent(lb_Suprimento)
                                .addGap(42, 42, 42)
                                .addComponent(lb_Titulo))
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(tf_Preco)
                                    .addComponent(jLabel4))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(tf_Tamanho)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(cbx_UnidadeMedida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel6)
                                                .addGap(0, 0, Short.MAX_VALUE))))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(38, 38, 38)
                                        .addComponent(jLabel5)
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(tf_Marca)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(dp_Validade, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lb_Suprimento)
                            .addComponent(lb_Bebidas)
                            .addComponent(lb_Alimento))
                        .addGap(15, 15, 15))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lb_Titulo)))
                .addGap(18, 18, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tf_Descricao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_Tamanho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbx_UnidadeMedida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(dp_Validade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_Marca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tf_Preco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pn_Alimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_Cadastrar))
                    .addComponent(pn_Bebida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void radio_SuprimentoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radio_SuprimentoItemStateChanged
       if(radio_Suprimento.isEnabled())
        {
            categoria = "Suprimento";
            
            pn_Alimento.setEnabled(false);   
            cbox_TipoAlimento.setEnabled(false);
            
            pn_Bebida.setEnabled(false);
            cbox_TipoBebida.setEnabled(false);
            tf_Sabor.setEnabled(false);
            radio_Sim.setEnabled(false);
            radio_Nao.setEnabled(false);
        }
    }//GEN-LAST:event_radio_SuprimentoItemStateChanged

    private void radio_AlimentoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radio_AlimentoItemStateChanged
        if(radio_Alimento.isEnabled())
        {
            categoria = "Alimento";
            pn_Alimento.setEnabled(true);
            cbox_TipoAlimento.setEnabled(true);
            
            pn_Bebida.setEnabled(false);
            cbox_TipoBebida.setEnabled(false);
            tf_Sabor.setEnabled(false);
            radio_Sim.setEnabled(false);
            radio_Nao.setEnabled(false);
        }
    }//GEN-LAST:event_radio_AlimentoItemStateChanged

    private void radio_BebidaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radio_BebidaItemStateChanged
        if(radio_Bebida.isEnabled())
        {
            categoria = "Bebida";
            pn_Alimento.setEnabled(false);
            cbox_TipoAlimento.setEnabled(false);
            
            pn_Bebida.setEnabled(true);
            cbox_TipoBebida.setEnabled(true);
            tf_Sabor.setEnabled(true);
            radio_Sim.setEnabled(true);
            radio_Nao.setEnabled(true);
        }
    }//GEN-LAST:event_radio_BebidaItemStateChanged

    private void btn_CadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CadastrarActionPerformed
        
        String marca = tf_Marca.getText();
        String descricao = tf_Descricao.getText();
        LocalDate validade = dp_Validade.getDate();
        double preco = 0;
        
        try {
            preco = Double.parseDouble(tf_Preco.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Preço Inválido");
            return;
        }
       
        short tamanho = 0;
        try {
            tamanho = Short.parseShort(tf_Tamanho.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Tamanho inválido");
            return;
        }        
        
        String um = cbx_UnidadeMedida.getSelectedItem().toString();        
        EUnidadeMedida unid = EUnidadeMedida.valueOf(um);
        
        ProdutoController controller = new ProdutoController();

        switch (categoria) {
            case "Alimento":
                String tipoA = cbox_TipoAlimento.getSelectedItem().toString();
                ETipoAlimento ta = ETipoAlimento.valueOf(tipoA);
                
                try {     
                    Alimento alimento = new Alimento(descricao, preco, marca, validade, tamanho, unid, ta);
                    controller.cadastrarProduto(alimento);
                    JOptionPane.showMessageDialog(this, alimento.getDescricao() + " cadastrado com sucesso!");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, e.getMessage());
                }               
                break;            

            case "Bebida":
                String sabor = tf_Sabor.getText();                                                
                boolean alcoolico = radio_Sim.isSelected();
                ETipoBebida tipoBebida = ETipoBebida.valueOf(cbox_TipoBebida.getSelectedItem().toString());                
                
                try {
                    Bebida bebida = new Bebida(descricao, preco, marca, validade, tamanho, unid, sabor, alcoolico, tipoBebida);                    
                    controller.cadastrarProduto(bebida);
                    JOptionPane.showMessageDialog(this, bebida.getDescricao() + " cadastrado com sucesso!");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, e.getMessage());
                    return;
                }                
                break;              

            default:                
                try {
                    Suprimento sup = new Suprimento(descricao, preco, marca, validade, tamanho, unid);                    
                    controller.cadastrarProduto(sup);
                    JOptionPane.showMessageDialog(this, sup.getDescricao() + " cadastrado com sucesso!");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, e.getMessage());
                    return;
                }                
                break;
        }

    }//GEN-LAST:event_btn_CadastrarActionPerformed

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        HomeForm hf = new HomeForm();
        hf.setVisible(true);
        hf.setLocationRelativeTo(null);
    }//GEN-LAST:event_formWindowClosed

   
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
            java.util.logging.Logger.getLogger(CadastroProdutosForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CadastroProdutosForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CadastroProdutosForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CadastroProdutosForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CadastroProdutosForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Cadastrar;
    private javax.swing.JComboBox<String> cbox_TipoAlimento;
    private javax.swing.JComboBox<String> cbox_TipoBebida;
    private javax.swing.JComboBox<String> cbx_UnidadeMedida;
    private com.github.lgooddatepicker.components.DatePicker dp_Validade;
    private javax.swing.ButtonGroup group_Alcoolico;
    private javax.swing.ButtonGroup group_Categoria;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lb_Alimento;
    private javax.swing.JLabel lb_Bebidas;
    private javax.swing.JLabel lb_Suprimento;
    private javax.swing.JLabel lb_TipoAlimento;
    private javax.swing.JLabel lb_TipoAlimento1;
    private javax.swing.JLabel lb_TipoAlimento2;
    private javax.swing.JLabel lb_Titulo;
    private javax.swing.JPanel pn_Alimento;
    private javax.swing.JPanel pn_Bebida;
    private javax.swing.JRadioButton radio_Alimento;
    private javax.swing.JRadioButton radio_Bebida;
    private javax.swing.JRadioButton radio_Nao;
    private javax.swing.JRadioButton radio_Sim;
    private javax.swing.JRadioButton radio_Suprimento;
    private javax.swing.JTextField tf_Descricao;
    private javax.swing.JTextField tf_Marca;
    private javax.swing.JTextField tf_Preco;
    private javax.swing.JTextField tf_Sabor;
    private javax.swing.JTextField tf_Tamanho;
    // End of variables declaration//GEN-END:variables

}

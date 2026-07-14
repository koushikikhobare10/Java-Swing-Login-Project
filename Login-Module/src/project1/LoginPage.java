/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package project1;

//import com.sun.jdi.connect.spi.Connection;
import javax.swing.JOptionPane;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JFrame;
import java.sql.*;

/**
 *
 * @author Koushiki
 */

class Myframe extends Frame
{

    Button btn1;
    Button btn2, btn3,btn4;
    TextField txt1, txt2, txt3, txt4;
    Label lbl1, lbl2, lbl3, lbl4;

    Myframe()
    {
        setLayout(null);
        setSize(600, 400);
        setBackground(new Color(153, 255, 255));
        setLocationRelativeTo(null);
        setUndecorated(true);
        addcomponents();
        setVisible(true);

    }

    public void addcomponents()
    {
        btn1 = new Button("Change UserName");
        btn1.setBounds(160, 120, 250, 50);
        btn1.setBackground(new Color(102, 255, 102));
        btn1.setFont(new Font("segoe", Font.BOLD, 18));
        Myframe temp = this;
        btn1.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                dispose();
                JFrame f = new JFrame();
                f.setSize(700, 450);
                f.setBackground(new Color(255, 102, 102));
                f.setLayout(null);
                f.setUndecorated(true);
                f.setLocationRelativeTo(null);
                f.setVisible(true);
                lbl1 = new Label("Old username");
                lbl1.setBounds(50, 50, 180, 40);
                lbl1.setBackground(new Color(204, 255, 255));
                lbl1.setFont(new Font("segoe", Font.BOLD, 18));
                lbl1.setAlignment(Label.CENTER);
                f.add(lbl1);
                txt1 = new TextField();
                txt1.setBounds(350, 50, 200, 40);
                txt1.setFont(new Font("segoe", Font.BOLD, 18));
                f.add(txt1);

                lbl2 = new Label("Password");
                lbl2.setBounds(50, 136, 180, 40);
                lbl2.setBackground(new Color(204, 255, 255));
                lbl2.setFont(new Font("segoe", Font.BOLD, 18));
                lbl2.setAlignment(Label.CENTER);
                f.add(lbl2);
                txt2 = new TextField();
                txt2.setBounds(350, 136, 200, 40);
                txt2.setFont(new Font("segoe", Font.BOLD, 18));
                txt2.setEchoChar('*');
                f.add(txt2);

                lbl3 = new Label("New username");
                lbl3.setBounds(50, 220, 180, 40);
                lbl3.setBackground(new Color(204, 255, 255));
                lbl3.setFont(new Font("segoe", Font.BOLD, 18));
                lbl3.setAlignment(Label.CENTER);
                f.add(lbl3);
                txt3 = new TextField();
                txt3.setBounds(350, 220, 200, 40);
                txt3.setFont(new Font("segoe", Font.BOLD, 18));
                f.add(txt3);

                lbl4 = new Label("Repeat username");
                lbl4.setBounds(50, 310, 180, 40);
                lbl4.setBackground(new Color(204, 255, 255));
                lbl4.setFont(new Font("segoe", Font.BOLD, 18));
                lbl4.setAlignment(Label.CENTER);
                f.add(lbl4);
                txt4 = new TextField();
                txt4.setBounds(350, 310, 200, 40);
                txt4.setFont(new Font("segoe", Font.BOLD, 18));
                f.add(txt4);
                
                btn4 = new Button("Go Back");
                btn4.setBounds(200, 380, 150, 50);
                btn4.setBackground(Color.BLUE);
                btn4.setForeground(Color.WHITE);
                btn4.setFont(new Font("seoge", Font.BOLD, 17));
                btn4.addActionListener(new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e)
                    {
                        f.dispose();
                        Myframe ref = new Myframe();
                    }
                    
                });
                f.add(btn4);
                
                btn3 = new Button("SAVE");
                btn3.setBounds(400, 380, 150, 50);
                btn3.setBackground(Color.BLUE);
                btn3.setForeground(Color.WHITE);
                btn3.setFont(new Font("seoge", Font.BOLD, 17));
                btn3.addActionListener(new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e)
                    {
                        if (txt1.getText().equals("") == true || txt2.getText().equals("") == true || txt3.getText().equals("") == true || txt4.getText().equals("") == true)
                        {
                            JOptionPane.showMessageDialog(f, "PLEASE FILL ALL DETAILS!!!");
                        } else
                        {
                            
                            if(txt3.getText().equals(txt4.getText())==true)
                            {
                                try
                                {
                                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login", "root", "sa123");
                                    Statement st = con.createStatement();
                                    String query;
                                    query = "select * from logindb where username = '"+txt1.getText()+"' and pass = '"+txt2.getText()+"'";
                                    ResultSet res;
                                    res = st.executeQuery(query);
                                    if(res.next()==true)
                                    {
                                        query = "UPDATE logindb SET `username` = '"+txt3.getText()+"', `pass` = '"+txt2.getText()+"' where (`username` = '"+txt1.getText()+"')";
                                        st.executeUpdate(query);
                                        JOptionPane.showMessageDialog(f, "Successfully saved!!");
                                        f.dispose();
                                        LoginPage.main(null);
                                    }
                                    else
                                    {
                                        JOptionPane.showMessageDialog(f, "Invalid username or password!!");
                                    }
                                }    
                                catch (Exception ae)
                                {
                                    JOptionPane.showMessageDialog(f, "Exception::" + ae);
                                }   

                                
                            }
                            else
                            {
                                JOptionPane.showMessageDialog(f, "You entered 2 different usernames");
                            }
                        }
                    }

                });
                f.add(btn3);
            }

        });
        add(btn1);

        btn2 = new Button("Change Password");
        btn2.setBounds(160, 250, 250, 50);
        btn2.setBackground(new Color(102, 255, 102));
        btn2.setFont(new Font("segoe", Font.BOLD, 18));
        btn2.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                dispose();
                JFrame f = new JFrame();
                f.setSize(700, 450);
                f.setBackground(new Color(255, 102, 102));
                f.setLayout(null);
                f.setUndecorated(true);
                f.setLocationRelativeTo(null);
                f.setVisible(true);
                lbl1 = new Label("Username");
                lbl1.setBounds(50, 50, 180, 40);
                lbl1.setBackground(new Color(204, 255, 255));
                lbl1.setFont(new Font("segoe", Font.BOLD, 18));
                lbl1.setAlignment(Label.CENTER);
                f.add(lbl1);
                txt1 = new TextField();
                txt1.setBounds(350, 50, 200, 40);
                txt1.setFont(new Font("segoe", Font.BOLD, 18));
                f.add(txt1);

                lbl2 = new Label("Old Password");
                lbl2.setBounds(50, 136, 180, 40);
                lbl2.setBackground(new Color(204, 255, 255));
                lbl2.setFont(new Font("segoe", Font.BOLD, 18));
                lbl2.setAlignment(Label.CENTER);
                f.add(lbl2);
                txt2 = new TextField();
                txt2.setBounds(350, 136, 200, 40);
                txt2.setFont(new Font("segoe", Font.BOLD, 18));
                txt2.setEchoChar('*');
                f.add(txt2);

                lbl3 = new Label("New Password");
                lbl3.setBounds(50, 220, 180, 40);
                lbl3.setBackground(new Color(204, 255, 255));
                lbl3.setFont(new Font("segoe", Font.BOLD, 18));
                lbl3.setAlignment(Label.CENTER);
                f.add(lbl3);
                txt3 = new TextField();
                txt3.setBounds(350, 220, 200, 40);
                txt3.setFont(new Font("segoe", Font.BOLD, 18));
                txt3.setEchoChar('*');
                f.add(txt3);

                lbl4 = new Label("Confirm Password");
                lbl4.setBounds(50, 310, 180, 40);
                lbl4.setBackground(new Color(204, 255, 255));
                lbl4.setFont(new Font("segoe", Font.BOLD, 18));
                lbl4.setAlignment(Label.CENTER);
                f.add(lbl4);
                txt4 = new TextField();
                txt4.setBounds(350, 310, 200, 40);
                txt4.setFont(new Font("segoe", Font.BOLD, 18));
                txt4.setEchoChar('*');
                f.add(txt4);

                btn4 = new Button("Go Back");
                btn4.setBounds(170, 380, 150, 50);
                btn4.setBackground(Color.BLUE);
                btn4.setForeground(Color.WHITE);
                btn4.setFont(new Font("seoge", Font.BOLD, 17));
                btn4.addActionListener(new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e)
                    {
                        f.dispose();
                        Myframe ref = new Myframe();
                    }
                    
                });
                f.add(btn4);                
                
                btn3 = new Button("SAVE");
                btn3.setBounds(350, 380, 150, 50);
                btn3.setBackground(Color.BLUE);
                btn3.setForeground(Color.WHITE);
                btn3.setFont(new Font("seoge", Font.BOLD, 17));
                btn3.addActionListener(new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e)
                    {
                        if (txt1.getText().equals("") == true || txt2.getText().equals("") == true || txt3.getText().equals("") == true || txt4.getText().equals("") == true)
                        {
                            JOptionPane.showMessageDialog(f, "PLEASE FILL ALL DETAILS!!!");
                        } else
                        {
                            
                            if(txt3.getText().equals(txt4.getText())==true)
                            {
                                try
                                {
                                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login", "root", "sa123");
                                    Statement st = con.createStatement();
                                    String query;
                                    query = "select * from logindb where username = '"+txt1.getText()+"' and pass = '"+txt2.getText()+"'";
                                    ResultSet res;
                                    res = st.executeQuery(query);
                                    if(res.next()==true)
                                    {
                                        query = "UPDATE logindb SET `pass` = '"+txt3.getText()+"', `username` = '"+txt1.getText()+"' where (`pass` = '"+txt2.getText()+"')";
                                        st.executeUpdate(query);
                                        JOptionPane.showMessageDialog(f, "Successfully saved!!");
                                        f.dispose();
                                        LoginPage.main(null);
                                    }
                                    else
                                    {
                                        JOptionPane.showMessageDialog(f, "Invalid username or password!!");
                                    }
                                }    
                                catch (Exception ae)
                                {
                                    JOptionPane.showMessageDialog(f, "Exception::" + ae);
                                }   

                                
                            }
                            else
                            {
                                JOptionPane.showMessageDialog(f, "You entered 2 different passwords");
                            }
                        }
                    }

                });
                f.add(btn3);
            }

        });
        add(btn2);
        
        btn4 = new Button("Go back");
        btn4.setBounds(70, 340, 150, 50);
        btn4.setBackground(Color.BLUE);
        btn4.setForeground(Color.WHITE);
        btn4.setFont(new Font("seoge", Font.BOLD, 17));
        add(btn4);
        btn4.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                dispose();
                LoginPage.main(null);
            }
            
        });
        
    }
}

public class LoginPage extends javax.swing.JFrame
{

    /**
     * Creates new form LoginPage
     */
    public LoginPage()
    {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        jButton3 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtname = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        txtpass = new javax.swing.JPasswordField();

        jButton3.setText("jButton3");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 153));

        jLabel1.setBackground(new java.awt.Color(51, 51, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("LOGIN HERE");
        jLabel1.setOpaque(true);

        jLabel2.setBackground(new java.awt.Color(255, 204, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("USERNAME");
        jLabel2.setOpaque(true);

        jLabel3.setBackground(new java.awt.Color(255, 204, 255));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("PASSWORD");
        jLabel3.setOpaque(true);

        txtname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtname.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                txtnameActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(0, 0, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("LOGIN");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jButton1MouseClicked(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 0, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("CHANGE?");
        jButton2.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton2ActionPerformed(evt);
            }
        });

        txtpass.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                txtpassActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(139, 139, 139)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(124, 124, 124)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtname)
                    .addComponent(txtpass, javax.swing.GroupLayout.DEFAULT_SIZE, 178, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(347, 347, 347)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(194, 194, 194))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtpass, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(55, 55, 55)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(96, Short.MAX_VALUE))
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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton1ActionPerformed
    {//GEN-HEADEREND:event_jButton1ActionPerformed
        // TODO add your handling code here:
        if (txtname.getText().equals("") == true || txtpass.getText().equals("") == true)
        {
            JOptionPane.showMessageDialog(this, "PLEASE FILL ALL DETAILS!!!");
        } else
        {
            try
            {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login", "root", "sa123");
                Statement st = con.createStatement();
                String query;
                query = "select * from logindb where username = '" + txtname.getText() + "' and pass = '" + txtpass.getText() + "'";
                ResultSet res;
                res = st.executeQuery(query);
                if (res.next() == true)
                {
                    JOptionPane.showMessageDialog(this, "Successfull login!!!");
                    dispose();
                    main(null);
                } else
                {
                    JOptionPane.showMessageDialog(this, "Invalid credentials!! Please Enter correct username and pssword");
                }
            } catch (Exception e)
            {
                JOptionPane.showMessageDialog(this, "Exception::" + e);
            }

        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton2ActionPerformed
    {//GEN-HEADEREND:event_jButton2ActionPerformed
        // TODO add your handling code here:
        dispose();
        Myframe frame;
        frame = new Myframe();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtpassActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_txtpassActionPerformed
    {//GEN-HEADEREND:event_txtpassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtpassActionPerformed

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton1MouseClicked
    {//GEN-HEADEREND:event_jButton1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseClicked

    private void txtnameActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_txtnameActionPerformed
    {//GEN-HEADEREND:event_txtnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnameActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[])
    {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try
        {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels())
            {
                if ("Nimbus".equals(info.getName()))
                {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex)
        {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex)
        {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex)
        {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex)
        {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                new LoginPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtname;
    private javax.swing.JPasswordField txtpass;
    // End of variables declaration//GEN-END:variables
}

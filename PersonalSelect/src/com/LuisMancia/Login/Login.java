package com.LuisMancia.Login;

import java.awt.Color;

public class Login extends javax.swing.JFrame {
    
    int xMouse, yMouse;
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Login.class.getName());

    public Login() {
        initComponents();
        
        
        //Si los label no son opacos no se les ve el color
        lblSalir.setOpaque(true);
        lblTextoBoton.setOpaque(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblNombreEmpresa = new javax.swing.JLabel();
        lblCiudad = new javax.swing.JLabel();
        lblFavicon = new javax.swing.JLabel();
        lblInicioSesion = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        sptSeparador = new javax.swing.JSeparator();
        lblContrasena = new javax.swing.JLabel();
        sptSeparador1 = new javax.swing.JSeparator();
        txtContrasena = new javax.swing.JPasswordField();
        pnlBoton = new javax.swing.JPanel();
        lblTextoBoton = new javax.swing.JLabel();
        pnlHerramientas = new javax.swing.JPanel();
        lblSalir = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(700, 500));
        setResizable(false);

        background.setBackground(new java.awt.Color(255, 255, 255));
        background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/LuisMancia/Imagenes/logo.png"))); // NOI18N
        background.add(lblLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 30, 160, 160));

        lblNombreEmpresa.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblNombreEmpresa.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreEmpresa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreEmpresa.setText("TALENT TECH");
        background.add(lblNombreEmpresa, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 190, 230, 40));

        lblCiudad.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/LuisMancia/Imagenes/city.png"))); // NOI18N
        lblCiudad.setMaximumSize(new java.awt.Dimension(300, 500));
        lblCiudad.setMinimumSize(new java.awt.Dimension(300, 500));
        lblCiudad.setPreferredSize(new java.awt.Dimension(300, 500));
        background.add(lblCiudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 0, 230, -1));

        lblFavicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/LuisMancia/Imagenes/favicon.png"))); // NOI18N
        background.add(lblFavicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 80, 70));

        lblInicioSesion.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblInicioSesion.setText("INICIAR SESION");
        background.add(lblInicioSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, -1, -1));

        lblUsuario.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblUsuario.setText("USUARIO");
        background.add(lblUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, -1, -1));

        txtUsuario.setForeground(new java.awt.Color(204, 204, 204));
        txtUsuario.setText("Ingrese su nombre de usuario");
        txtUsuario.setBorder(null);
        txtUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtUsuarioMousePressed(evt);
            }
        });
        background.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 380, 30));
        background.add(sptSeparador, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 380, 20));

        lblContrasena.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblContrasena.setText("CONTRASEÑA");
        background.add(lblContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, -1, -1));
        background.add(sptSeparador1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 380, 20));

        txtContrasena.setForeground(new java.awt.Color(204, 204, 204));
        txtContrasena.setText("********");
        txtContrasena.setBorder(null);
        txtContrasena.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtContrasenaMousePressed(evt);
            }
        });
        background.add(txtContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 390, 30));

        pnlBoton.setBackground(new java.awt.Color(0, 93, 139));

        lblTextoBoton.setBackground(new java.awt.Color(0, 93, 139));
        lblTextoBoton.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTextoBoton.setForeground(new java.awt.Color(255, 255, 255));
        lblTextoBoton.setText("ENTRAR");
        lblTextoBoton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblTextoBoton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTextoBotonMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblTextoBotonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblTextoBotonMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pnlBotonLayout = new javax.swing.GroupLayout(pnlBoton);
        pnlBoton.setLayout(pnlBotonLayout);
        pnlBotonLayout.setHorizontalGroup(
            pnlBotonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBotonLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblTextoBoton, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnlBotonLayout.setVerticalGroup(
            pnlBotonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBotonLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblTextoBoton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        background.add(pnlBoton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 90, 40));

        pnlHerramientas.setBackground(new java.awt.Color(255, 255, 255));
        pnlHerramientas.setForeground(new java.awt.Color(255, 255, 255));
        pnlHerramientas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlHerramientas.setPreferredSize(new java.awt.Dimension(30, 30));
        pnlHerramientas.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                pnlHerramientasMouseDragged(evt);
            }
        });
        pnlHerramientas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlHerramientasMousePressed(evt);
            }
        });

        lblSalir.setBackground(new java.awt.Color(255, 255, 255));
        lblSalir.setText("      X");
        lblSalir.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblSalirMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblSalirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblSalirMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pnlHerramientasLayout = new javax.swing.GroupLayout(pnlHerramientas);
        pnlHerramientas.setLayout(pnlHerramientasLayout);
        pnlHerramientasLayout.setHorizontalGroup(
            pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHerramientasLayout.createSequentialGroup()
                .addComponent(lblSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 660, Short.MAX_VALUE))
        );
        pnlHerramientasLayout.setVerticalGroup(
            pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHerramientasLayout.createSequentialGroup()
                .addComponent(lblSalir)
                .addGap(0, 14, Short.MAX_VALUE))
        );

        background.add(pnlHerramientas, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pnlHerramientasMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlHerramientasMousePressed
        
        //Aqui se obtienen las variables de pocision del mouse en la pantalla
        xMouse = evt.getX();
        yMouse = evt.getY();
    }//GEN-LAST:event_pnlHerramientasMousePressed

    private void pnlHerramientasMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlHerramientasMouseDragged
        
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        
        this.setLocation(x - xMouse,y - yMouse);
    }//GEN-LAST:event_pnlHerramientasMouseDragged

    private void lblSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalirMouseClicked
        System.exit(0);
    }//GEN-LAST:event_lblSalirMouseClicked

    private void lblSalirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalirMouseEntered
        lblSalir.setBackground(Color.red);
        lblSalir.setForeground(Color.white); 
    }//GEN-LAST:event_lblSalirMouseEntered

    private void lblSalirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalirMouseExited
        lblSalir.setBackground(Color.white);
        lblSalir.setForeground(Color.black); 
    }//GEN-LAST:event_lblSalirMouseExited

    private void lblTextoBotonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTextoBotonMouseEntered
        //el color por default es 0,93,139
        lblTextoBoton.setBackground(new Color(136, 212, 234));
    }//GEN-LAST:event_lblTextoBotonMouseEntered

    private void lblTextoBotonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTextoBotonMouseExited
        lblTextoBoton.setBackground(new Color(0,93,139));
    }//GEN-LAST:event_lblTextoBotonMouseExited

    private void txtUsuarioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsuarioMousePressed
        if(txtUsuario.getText().equals("Ingrese su nombre de usuario")){
            txtUsuario.setText("");
            txtUsuario.setForeground(Color.black);
        }
        
        if(String.valueOf(txtContrasena.getPassword()).isEmpty()){
            txtContrasena.setText("********");
            txtContrasena.setForeground(Color.gray);
        }  
    }//GEN-LAST:event_txtUsuarioMousePressed

    private void txtContrasenaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtContrasenaMousePressed
        if(String.valueOf(txtContrasena.getPassword()).equals("********")){
            txtContrasena.setText("");
            txtContrasena.setForeground(Color.black);
        } 
        
        if(String.valueOf(txtUsuario.getText()).isEmpty()){
            txtUsuario.setText("Ingrese su nombre de usuario");
            txtUsuario.setForeground(Color.gray);
        }    
    }//GEN-LAST:event_txtContrasenaMousePressed

    private void lblTextoBotonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTextoBotonMouseClicked
        javax.swing.JOptionPane.showMessageDialog(this, "Hola, " +txtUsuario.getText());
    }//GEN-LAST:event_lblTextoBotonMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JLabel lblCiudad;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JLabel lblFavicon;
    private javax.swing.JLabel lblInicioSesion;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNombreEmpresa;
    private javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblTextoBoton;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel pnlBoton;
    private javax.swing.JPanel pnlHerramientas;
    private javax.swing.JSeparator sptSeparador;
    private javax.swing.JSeparator sptSeparador1;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}

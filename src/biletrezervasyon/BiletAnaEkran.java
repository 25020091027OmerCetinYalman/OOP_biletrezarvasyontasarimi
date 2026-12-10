
package biletrezervasyon;


public class BiletAnaEkran extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BiletAnaEkran.class.getName());
private final java.awt.CardLayout cardLayout = new java.awt.CardLayout();
private final javax.swing.JPanel pnlKartlar = new javax.swing.JPanel(cardLayout);

private AramaPaneli aramaPaneli;
private KoltukSecimPaneli koltukSecimPaneli;
private YolcuBilgiPaneli yolcuBilgiPaneli;
private CheckInPaneli checkInPaneli;
private  Rezarvasyon rezervasyon = new Rezarvasyon();

public Rezarvasyon getRezarvasyon() {
    return rezervasyon;
}
    
    public BiletAnaEkran() {
        initComponents();
        kartlariHazirla();
    }
    
    private void kartlariHazirla() {
        aramaPaneli = new AramaPaneli(this);
        koltukSecimPaneli = new KoltukSecimPaneli(this);
        yolcuBilgiPaneli = new YolcuBilgiPaneli(this);
        checkInPaneli = new CheckInPaneli(this);

        pnlKartlar.add(aramaPaneli, "arama");
        pnlKartlar.add(koltukSecimPaneli, "koltuk");
        pnlKartlar.add(yolcuBilgiPaneli, "yolcu");
        pnlKartlar.add(checkInPaneli, "checkin");

        setContentPane(pnlKartlar);
        ekranGoster("arama");
    }

    public void ekranGoster(String kartAdi) {
        cardLayout.show(pnlKartlar, kartAdi);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new BiletAnaEkran().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

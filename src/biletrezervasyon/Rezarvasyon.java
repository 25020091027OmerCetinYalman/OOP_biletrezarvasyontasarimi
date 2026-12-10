
package biletrezervasyon;

import java.util.*;

public class Rezarvasyon {
    private String secilenUcus;
    private String nereden;
    private String nereye;
    private Date tarih;
    private String secilenKoltuk;
   
    
   private ArrayList<Yolcu>yolcular = new ArrayList<>();
    
    public Rezarvasyon(){
        
    }
    
    public Rezarvasyon(String secilenUcus, String nereden, String nereye, Date tarih){
        this.secilenUcus=secilenUcus;
        this.nereden=nereden;
        this.nereye=nereye;
        this.tarih=tarih;
        
    }

    public String getSecilenUcus() {
        return secilenUcus;
    }

    public void setSecilenUcus(String secilenUcus) {
        this.secilenUcus = secilenUcus;
    }

    public String getNereden() {
        return nereden;
    }

    public void setNereden(String nereden) {
        this.nereden = nereden;
    }

    public String getNereye() {
        return nereye;
    }

    public void setNereye(String nereye) {
        this.nereye = nereye;
    }

    public Date getTarih() {
        return tarih;
    }

    public void setTarih(Date tarih) {
        this.tarih = tarih;
    }
    
    public ArrayList<Yolcu> getYolcular() {
        return yolcular;
    }

    public void setYolcular(ArrayList<Yolcu> yolcular) {
        this.yolcular = yolcular;
    }

    public String getSecilenKoltuk() {
        return secilenKoltuk;
    }

    public void setSecilenKoltuk(String secilenKoltuk) {
        this.secilenKoltuk = secilenKoltuk;
    }
    
    public String getPnrUret() {
        String karakterler = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    Random rnd = new Random();
    StringBuilder sb = new StringBuilder("PNR");
    for (int i = 0; i < 6; i++) {
        sb.append(karakterler.charAt(rnd.nextInt(karakterler.length())));
    }
    return sb.toString();
    }

    public Yolcu yolcuEkle(String ad, String soyad, String tcNo, String koltukNo){
        Yolcu yeniYolcu = new Yolcu(ad, soyad, tcNo, koltukNo);
      yeniYolcu.setPnr(getPnrUret()); 
     yolcular.add(yeniYolcu);
     return yeniYolcu;
    }
    
    public Yolcu yolcuBul(String pnrVeyaTc) {
        if (pnrVeyaTc == null || pnrVeyaTc.trim().isEmpty()) {
            return null;
        }
        String aranan = pnrVeyaTc.trim();
        for (Yolcu y : yolcular) {
            boolean pnrEslesiyor = y.getPnr() != null && y.getPnr().equalsIgnoreCase(aranan);
            boolean tcEslesiyor = y.getTcNo() != null && y.getTcNo().equals(aranan);
            if (pnrEslesiyor || tcEslesiyor) {
                return y;
            }
        }
        return null;
    }

    public boolean checkInYap(String pnrVeyaTc) {
        Yolcu bulunan = yolcuBul(pnrVeyaTc);
        if (bulunan != null) {
            bulunan.setCheckInYapildi(true);
            return true;
        }
        return false;
    }
    
}

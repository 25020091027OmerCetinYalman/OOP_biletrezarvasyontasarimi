
package biletrezervasyon;


public class Yolcu {
    private String ad;
    private String soyad;
    private String tcNo;
    private String koltukNo;
    private String pnr;
    private boolean checkInYapildi;
    
    public Yolcu(){
        this.checkInYapildi=false;
    }
    
    public Yolcu(String ad, String soyad, String tcNo, String koltukNo ){
        this.ad=ad;
        this.soyad=soyad;
        this.tcNo=tcNo;
        this.koltukNo=koltukNo;
        this.checkInYapildi = false;
        
    }
    
    public String getAd(){
        return ad;
    }
    
    public void setAd(String ad){
        this.ad=ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public String getTcNo() {
        return tcNo;
    }

    public void setTcNo(String tcNo) {
        this.tcNo = tcNo;
    }

    public String getKoltukNo() {
        return koltukNo;
    }

    public void setKoltukNo(String koltukNo) {
        this.koltukNo = koltukNo;
    }

    public String getPnr() {
        return pnr;
    }

    public void setPnr(String pnr) {
        this.pnr = pnr;
    }

    public boolean getCheckInYapildi() {
        return checkInYapildi;
    }

    public void setCheckInYapildi(boolean checkInYapildi) {
        this.checkInYapildi = checkInYapildi;
    }
    
    
    public String toString(){
        String durum = checkInYapildi ? "Check-in Yapıldı" : "Check-in Yapılmadı";
        return ad + " " + soyad + " | TC: " + tcNo + " | Koltuk: " + koltukNo + " | PNR: " + pnr + " | " + durum;
        
    }
    
  
}

public class Listener implements ListenerInterface {
    // Known
    private String accountType;
    private int songs;
    //Unknow
//    private String playlistId;
//    private int duration;
    private PremiumAccountInterface premium;
    private FreeAccountInterface free;
    public Listener(){

    }
    public Listener(String accountType,int songs){
        this.accountType=accountType;
        this.songs=songs;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public int getSongs() {
        return songs;
    }

    public void setSongs(int songs) {
        this.songs = songs;
    }


    public PremiumAccountInterface getPremium() {
        return premium;
    }

    public void setPremium(PremiumAccountInterface premium) {
        this.premium = premium;
    }

    public FreeAccountInterface getFree() {
        return free;
    }

    public void setFree(FreeAccountInterface free) {
        this.free = free;
    }
}
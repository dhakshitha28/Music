public class PremiumAccount extends Account implements PremiumAccountInterface{
    public PremiumAccount(String playlistId,int duration,ListenerInterface listener){
        this.setPlaylistId(playlistId);
        this.setDuration(duration);
        this.setListener(listener);
    }


}
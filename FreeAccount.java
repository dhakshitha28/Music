public class FreeAccount extends Account implements FreeAccountInterface{

    public FreeAccount(String playlistId,int duration,ListenerInterface listener){
        this.setPlaylistId(playlistId);
        this.setDuration(duration);
        this.setListener(listener);
    }



}
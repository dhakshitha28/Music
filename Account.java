public abstract class Account implements AccountInterface{
    //Known
    private String playlistId;
    private int duration;
    //Unknown
    //private int songs;
    private ListenerInterface listener;

    public String getPlaylistId() {
        return playlistId;
    }

    public void setPlaylistId(String playlistId) {
        this.playlistId = playlistId;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
    public void setListener(ListenerInterface listener){
        this.listener=listener;
    }
    public ListenerInterface getListener(){
        return listener;
    }
    public void playSong(){
        this.duration=this.listener.getSongs()*this.duration;
        System.out.println("Song Duration:");
        System.out.println(duration);

    }
}
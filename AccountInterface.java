public interface AccountInterface {
    public String getPlaylistId();
    public void setPlaylistId(String playlistId);
    public int getDuration();
    public void setDuration(int duration);
    public void setListener(ListenerInterface listener);
    public ListenerInterface getListener();
    public void playSong();

}
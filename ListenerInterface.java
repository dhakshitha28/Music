public interface ListenerInterface {
    public String getAccountType();
    public void setAccountType(String accountType);
    public int getSongs();
    public void setSongs(int songs);
    public PremiumAccountInterface getPremium();
    public void setPremium(PremiumAccountInterface premium);
    public FreeAccountInterface getFree();
    public void setFree(FreeAccountInterface free);
}
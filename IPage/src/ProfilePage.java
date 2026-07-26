public class ProfilePage implements IPage {
    @Override
    public void open(){
        System.out.println("Profile Page Opened");
    }

    @Override
    public String getTitle(){
        return "Profile";
    }

    @Override
    public boolean isLoaded() {
        return true;
    }
}


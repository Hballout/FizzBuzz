public class LoginPage implements IPage{
    @Override
    public void open(){
        System.out.println("Login Page Opened");
    }

    @Override
    public String getTitle(){
        return "Login";
    }

    @Override
    public boolean isLoaded() {
        return true;
    }
}
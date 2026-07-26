public class HomePage implements IPage{
    @Override
    public void open(){
    System.out.println("Home Page Opened");
    }

    @Override
    public String getTitle(){
        return "Home";
    }

    @Override
    public boolean isLoaded() {
        return true;
    }
}

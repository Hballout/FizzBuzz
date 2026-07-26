public class Main{
    public static void main(String[] args) {
   IPage home = new HomePage();
   IPage login = new LoginPage();
   IPage profile = new ProfilePage();

   home.open();
   System.out.println(home.getTitle());
   System.out.println(home.isLoaded());

   login.open();
   System.out.println(login.getTitle());
   System.out.println(login.isLoaded());

   profile.open();
   System.out.println(profile.getTitle());
   System.out.println(profile.isLoaded());
}
}

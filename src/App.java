import Controller.ClaimController;
import View.View;

public class App {
    public static void main(String[] args) throws Exception {
        
        ClaimController controller = new ClaimController();
        View view = new View(controller);
        view.showCard("login");
        view.setVisible(true);
    }
}
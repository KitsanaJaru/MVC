package Controller;

import Model.Login;
import View.View;

public class LoginController {

    private View view;

    public LoginController(View view) {
        this.view = view;
    }

    public boolean ValidateLogin(String id, String password) {

        boolean isValid = new Login().validateLogin(id, password);

        if (isValid) {
            view.controller.start(view);
        }
        else {
            view.showMessage("Invalid ID or Password. Please try again.");
        }

        return isValid;
    }


}

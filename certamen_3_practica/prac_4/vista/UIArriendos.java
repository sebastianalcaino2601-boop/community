package vista;
import controlador.ControlArriendos;
import java.util.Scanner;

public class UIArriendos {
    private static UIArriendos instance = new UIArriendos();
    public static UIArriendos getInstance(){return instance;}
    private ControlArriendos control = ControlArriendos.getInstance();
    private Scanner s = new Scanner(System.in);
    private UIArriendos(){}


}

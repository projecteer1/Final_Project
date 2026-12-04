import javax.swing.*;
import java.awt.*;

public class UserGUI {
    private JFrame jFrame;
    private JPanel jPanel;
    private JButton tempButton;
    private JButton test;
    private Jbutton testnew;

    public UserGUI(){
        jFrame = new JFrame();
        jPanel = new JPanel();
        tempButton = new JButton();
        test = new JButton();
        testnew = new JButton();
    }

    public void initializeUI(){
        jPanel.setLayout(new FlowLayout());
        jPanel.add(tempButton);
        jPanel.add(test);
        jPanel.add(testnew);

        jFrame.setLayout(new BorderLayout()); //Border
        jFrame.add(jPanel, BorderLayout.CENTER);
        jFrame.setSize(300,500);
        jFrame.setVisible(true);
    }


}

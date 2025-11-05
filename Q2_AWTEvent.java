import java.awt.*;
import java.awt.event.*;

public class Q2_AWTEvent extends Frame implements ActionListener {
    TextField nameField;
    Button clickButton;

    Q2_AWTEvent() {
        setLayout(new FlowLayout());

        Label label = new Label("Enter your name:");
        nameField = new TextField(20);
        clickButton = new Button("Click Me");

        add(label);
        add(nameField);
        add(clickButton);

        clickButton.addActionListener(this);

        setTitle("AWT Event Handling Example");
        setSize(300, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        System.out.println("Hello, " + name + "!");
    }

    public static void main(String[] args) {
        new Q2_AWTEvent();
    }
}

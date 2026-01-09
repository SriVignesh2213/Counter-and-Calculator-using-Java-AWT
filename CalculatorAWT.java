import java.awt.*;
import java.awt.event.*;
public class CalculatorAWT extends Frame implements ActionListener {
    TextField t1, t2, t3;
    Button add, sub, mul, div;
    CalculatorAWT() {
        t1 = new TextField(10);
        t2 = new TextField(10);
        t3 = new TextField(10);
        t3.setEditable(false);
        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");
        setLayout(new FlowLayout());

        add(new Label("Num 1"));
        add(t1);
        add(new Label("Num 2"));
        add(t2);

        add(add);
        add(sub);
        add(mul);
        add(div);
        add(new Label("Result"));
        add(t3);
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        setSize(250, 250);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        double a = Double.parseDouble(t1.getText());
        double b = Double.parseDouble(t2.getText());
        double r = 0;

        if (e.getSource() == add) r = a + b;
        if (e.getSource() == sub) r = a - b;
        if (e.getSource() == mul) r = a * b;
        if (e.getSource() == div) r = a / b;

        t3.setText(String.valueOf(r));
    }
    public static void main(String[] args) {
        new CalculatorAWT();
    }
}

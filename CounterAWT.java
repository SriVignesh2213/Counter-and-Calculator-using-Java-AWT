import java.awt.*;
import java.awt.event.*;
public class CounterAWT extends Frame implements ActionListener {
    int count = 0;
    Label lbl;
    Button inc, dec;
    CounterAWT() {
        lbl = new Label("0", Label.CENTER);
        inc = new Button("+");
        dec = new Button("-");
        lbl.setFont(new Font("Arial", Font.BOLD, 30));
        setLayout(new FlowLayout());
        add(dec);
        add(lbl);
        add(inc);
        inc.addActionListener(this);
        dec.addActionListener(this);
        setSize(400, 250);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == inc) count++;
        if (e.getSource() == dec) count--;
        lbl.setText(String.valueOf(count));
    }
    public static void main(String[] args) {
        new CounterAWT();
    }
}

import java.applet.Applet;
import java.awt.Graphics;

public class BankApplet extends Applet {
    private String accountHolder;
    private String bankName;

    @Override
    public void init() {
        accountHolder = getParameter("accountHolder");
        bankName = getParameter("bankName");
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            accountHolder = "Not provided";
        }
        if (bankName == null || bankName.trim().isEmpty()) {
            bankName = "Not provided";
        }
    }

    @Override
    public void start() {
        repaint();
    }

    @Override
    public void stop() {
    }

    @Override
    public void destroy() {
    }

    @Override
    public void paint(Graphics graphics) {
        graphics.drawString("Account holder: " + accountHolder, 20, 30);
        graphics.drawString("Bank: " + bankName, 20, 55);
    }
}

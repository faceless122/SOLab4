package camel;

/**
 * Authors: Frank Kofi Awen (original), extended for Lab 3
 * Date: 2024
 * Purpose: Provides the main window with a drawing panel and a GUI control panel.
 *          GUI elements (ColorButton, DayNightButton, HumpButton, SizeSlider) are
 *          defined in their own separate classes.
 * Public methods:
 *   - main(String[]): launches the application
 *   - actionPerformed(ActionEvent): handles button events
 *   - stateChanged(ChangeEvent): handles slider events
 */

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.Graphics;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@SuppressWarnings("serial")
public class Canvas extends JFrame implements ActionListener, ChangeListener {

    public static Graphics PEN;
    private CanvasPanel canvasPanel;
    private Application myApp;

    private ColorButton colorButton;
    private DayNightButton dayNightButton;
    private HumpButton humpButton;
    private SizeSlider sizeSlider;

    private class CanvasPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics pen) {
            super.paintComponent(pen);
            PEN = pen;
            myApp.draw();
        }
    }

    public Canvas(String title) {
        super(title);
        setLayout(new BorderLayout());
        myApp = new Application();
        add(canvasPanel = new CanvasPanel(), BorderLayout.CENTER);
        initGui();
        Dimension screenSize = getToolkit().getScreenSize();
        setBounds(0, 0, screenSize.width, screenSize.height);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void initGui() {
        colorButton = new ColorButton();
        dayNightButton = new DayNightButton();
        humpButton = new HumpButton();
        sizeSlider = new SizeSlider();

        colorButton.getButton().addActionListener(this);
        dayNightButton.getButton().addActionListener(this);
        humpButton.getButton().addActionListener(this);
        sizeSlider.getSlider().addChangeListener(this);

        JPanel controlPanel = new JPanel(new GridLayout(8, 1, 5, 5));
        controlPanel.add(colorButton.getLabel());
        controlPanel.add(colorButton.getButton());
        controlPanel.add(dayNightButton.getLabel());
        controlPanel.add(dayNightButton.getButton());
        controlPanel.add(humpButton.getLabel());
        controlPanel.add(humpButton.getButton());
        controlPanel.add(sizeSlider.getLabel());
        controlPanel.add(sizeSlider.getSlider());

        add(controlPanel, BorderLayout.WEST);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == colorButton.getButton()) {
            myApp.nextCamelColor();
        } else if (e.getSource() == dayNightButton.getButton()) {
            myApp.toggleDayNight();
        } else if (e.getSource() == humpButton.getButton()) {
            myApp.toggleHumpSize();
        }
        canvasPanel.repaint();
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        if (e.getSource() == sizeSlider.getSlider()) {
            myApp.setCamelScale(sizeSlider.getSlider().getValue());
            canvasPanel.repaint();
        }
    }

    public static void main(String[] args) {
        new Canvas("Camel Scene - Lab 3");
    }
}

import javax.swing.*;
import java.awt.*;

public class MachineEnvironment extends JFrame {

    private SlotMachine machine = new SlotMachine();
    private Player player = new Player(1000);
    private JLabel[][] labelGrid = new JLabel[3][3];
    private JButton spinButton;
    private JLabel matchLabel;
    private JLabel balanceLabel;
    private JLabel winLabel;

    public static void main(String[] args) {
        MachineEnvironment gui = new MachineEnvironment();
    }

    public MachineEnvironment() {
        setTitle("Slot Machine");
        setSize(600, 400);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Creates a layeredPane so Jlabels can stack on top of eachother
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(600, 400));
        setContentPane(layeredPane);

        // Background is an AI generated interpretation of Pittsburgh
        ImageIcon backgroundIcon = new ImageIcon(getClass().getResource("background.png"));
        Image backgroundImage = backgroundIcon.getImage();

        // Background panel
        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };

        background.setBounds(0, 0, 600, 400);
        background.setLayout(null);
        // Adds background to the back layer
        layeredPane.add(background, Integer.valueOf(0));

        // Builds the UI components 
        createGridPanel(layeredPane);
        createButtonPanel(layeredPane);
        matchDisplay(layeredPane);
        balanceDisplay(layeredPane);
        winDisplay(layeredPane);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Creates a 3x3 label grid where the symbols would appear
    private void createGridPanel(JLayeredPane layeredPane) {
        JPanel gridPanel = new JPanel(new GridLayout(3, 3));

        gridPanel.setBounds(100, 60, 240, 240);
        // Creates 9 JLabels and place borders around them
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                labelGrid[i][j] = new JLabel();
                labelGrid[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                gridPanel.add(labelGrid[i][j]);
            }
        }
        layeredPane.add(gridPanel, Integer.valueOf(1));
    }

    // Updates the GridPanel based on spin results
    private void updateDisplay() {
        Symbol[][] grid = machine.getGrid();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Symbol symbol = grid[i][j];
                
                // Loads symbol's image
                ImageIcon icon = new ImageIcon(getClass().getResource(symbol.getImagePath()));
                Image scaled = icon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaled);

                // Assigned scaled icon to label
                labelGrid[i][j].setIcon(scaledIcon);
            }
        }
    }

    // Creates a spin button
    private void createButtonPanel(JLayeredPane layeredPane) {
        JPanel panel = new JPanel(null);
        panel.setOpaque(false);
        panel.setBounds(0, 0, 600, 400);

        spinButton = new JButton();

        // Loads and scales lever image for button 
        ImageIcon leverIcon = new ImageIcon(getClass().getResource("lever.png"));
        Image scaledImage = leverIcon.getImage().getScaledInstance(50, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        spinButton.setIcon(scaledIcon);

        // Removes button effects so only image is visible 
        spinButton.setBorderPainted(false);
        spinButton.setFocusPainted(false);
        spinButton.setContentAreaFilled(false);

        // Sets button position to the right of the screen
        spinButton.setBounds(550, 80, 50, 200);
        panel.add(spinButton);
        
        // Add to layer 1 (above background)
        layeredPane.add(panel, Integer.valueOf(1));

        // Button behavior on click
        spinButton.addActionListener(e -> {
            // Performs spin and gets the winning
            int winnings = machine.spin(player);
            // Updates the grids
            updateDisplay();
            // Update the display panels 
            matchLabel.setText("Matches: " + player.getMatches());
            balanceLabel.setText("Balance: " + player.getBalance());
            // Update win/loss GUI message
            if (winnings > 0) {
                winLabel.setText("You won $" + winnings);
            } else if (player.getBalance() < 100) {
                winLabel.setText("Insufficient balance.");
            } else {
                winLabel.setText("You lost.");
            }

        });
    }

    // Panel that displays total matches earned
    private void matchDisplay(JLayeredPane layeredPane) {
        JPanel matchPanel = new JPanel();
        matchPanel.setBackground(Color.WHITE);
        matchPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        matchLabel = new JLabel("Matches: " + player.getMatches());

        matchPanel.add(matchLabel);
        layeredPane.add(matchPanel, Integer.valueOf(2));
        matchPanel.setBounds(375, 70, 150, 60);
    }

    // Panel displaying player's balance
    private void balanceDisplay(JLayeredPane layeredPane) {
        JPanel balancePanel = new JPanel();
        balancePanel.setBackground(Color.WHITE);
        balancePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        balanceLabel = new JLabel("Balance: " + player.getBalance());

        balancePanel.add(balanceLabel);
        layeredPane.add(balancePanel, Integer.valueOf(2));
        balancePanel.setBounds(375, 160, 150, 60);
    }

    // Panel showing win/loss message after each spin
    private void winDisplay(JLayeredPane layeredPane) {
        JPanel winPanel = new JPanel();
        winPanel.setBackground(Color.WHITE);
        winPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        winLabel = new JLabel();

        winPanel.add(winLabel);
        layeredPane.add(winPanel, Integer.valueOf(2));
        winPanel.setBounds(368, 250, 160, 50);
    }
}

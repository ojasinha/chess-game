package app;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.*;

public class App {
    public static void main(String[] args) {

        // This is the basic initialization of a JFrame in Java which is used to create GUI.
        JFrame frame = new JFrame();

        //Set the background color to black.
        frame.getContentPane().setBackground(new Color(38, 23, 15));

        frame.setLayout(new GridBagLayout());

        // Set the size and location of the frame.
        frame.setMinimumSize(new Dimension(1200, 800));
        frame.setLocationRelativeTo(null);

        // Set the title of the frame.
        frame.setTitle("MyChess");

        JButton button1 = new JButton("Resign : White");

        // Creating a board object and adding it to the frame.
        // The board object is a child of JPanel.
        Board board = new Board();
        frame.add(board);

        // This is a must for the JFrame to be visible.
        // Also part of the basic initialization of a JFrame.
        frame.setVisible(true);

        // Stop the program when the JFrame is closed.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        button1.setPreferredSize(new Dimension(150, 50));
        button1.setFont(new Font("Arial", Font.BOLD, 15));

        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame resultFrame = new JFrame();
                JLabel resultLabel = new JLabel("Black Wins!");
                resultFrame.add(resultLabel);
                resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
                resultFrame.pack();
                resultFrame.setVisible(true);
                resultFrame.setLocationRelativeTo(null);
                resultFrame.setLayout(new GridBagLayout());
                resultFrame.setMinimumSize(new Dimension(200, 100));
                resultFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                try {
                    String fileName = "games/moves" + board.time + ".txt";
                    BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true));
                    writer.write("Black Win");
                    writer.newLine();
                    writer.close();
                } catch (IOException k) {
                    System.out.println("Error writing move to file: " + k.getMessage());
                }

                // Then close every window after 3 seconds.
                new java.util.Timer().schedule(
                        new java.util.TimerTask() {
                            @Override
                            public void run() {
                                resultFrame.dispose();
                                frame.dispose();
                            }
                        },
                        2000
                );
            }
        });

        JButton button2 = new JButton("Resign : Black");

        button2.setPreferredSize(new Dimension(150, 50));
        button2.setFont(new Font("Arial", Font.BOLD, 15));

        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame resultFrame = new JFrame();
                JLabel resultLabel = new JLabel("White Wins!");
                resultFrame.add(resultLabel);
                resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
                resultFrame.pack();
                resultFrame.setVisible(true);
                resultFrame.setLocationRelativeTo(null);
                resultFrame.setLayout(new GridBagLayout());
                resultFrame.setMinimumSize(new Dimension(200, 100));
                resultFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                try {
                    String fileName = "games/moves" + board.time + ".txt";
                    BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true));
                    writer.write("White Win");
                    writer.newLine();
                    writer.close();
                } catch (IOException k) {
                    System.out.println("Error writing move to file: " + k.getMessage());
                }

                // Then close every window after 3 seconds.
                new java.util.Timer().schedule(
                        new java.util.TimerTask() {
                            @Override
                            public void run() {
                                resultFrame.dispose();
                                frame.dispose();
                            }
                        },
                        2000
                );
            }
        });

        JButton button3 = new JButton("Draw");

        button3.setPreferredSize(new Dimension(100, 50));
        button3.setFont(new Font("Arial", Font.BOLD, 15));

        button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame resultFrame = new JFrame();
                JLabel resultLabel = new JLabel("Draw!");
                resultFrame.add(resultLabel);
                resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
                resultFrame.pack();
                resultFrame.setVisible(true);
                resultFrame.setLocationRelativeTo(null);
                resultFrame.setLayout(new GridBagLayout());
                resultFrame.setMinimumSize(new Dimension(200, 100));
                resultFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                try {
                    String fileName = "games/moves" + board.time + ".txt";
                    BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true));
                    writer.write("Draw");
                    writer.newLine();
                    writer.close();
                } catch (IOException k) {
                    System.out.println("Error writing move to file: " + k.getMessage());
                }

                // Then close every window after 3 seconds.
                new java.util.Timer().schedule(
                        new java.util.TimerTask() {
                            @Override
                            public void run() {
                                resultFrame.dispose();
                                frame.dispose();
                            }
                        },
                        2000
                );
            }
        });

        // add padding between the buttons
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // add the buttons to the frame
        frame.add(button1, gbc);
        frame.add(button2, gbc);
        frame.add(button3, gbc);

        // pack the frame
        frame.pack();

    }

}
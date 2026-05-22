package cvbuilder;

import java.io.File;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import cvbuilder.util.CsvLoader;
import cvbuilder.view.MainViewer;

public class App
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            JFrame frame = new JFrame("CV Builder");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);

            JMenuBar menuBar = new JMenuBar();
            JMenu fileMenu = new JMenu("File");

            JMenuItem open = new JMenuItem("Open");
            JMenuItem save = new JMenuItem("Save");
            JMenuItem quit = new JMenuItem("Quit");

            // ========== OPEN ==========
            open.addActionListener(e ->
            {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Open CV Data File");
                fileChooser.setCurrentDirectory(new File("data"));

                int result = fileChooser.showOpenDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION)
                {
                    File selectedFile = fileChooser.getSelectedFile();
                    String filePath = selectedFile.getAbsolutePath();
                    try
                    {
                        CsvLoader.loadFromFile(filePath);
                        
                        MainViewer.getInstance().refreshAllTabs();
                        
                        JOptionPane.showMessageDialog(frame, "Loaded: " + filePath,"Success", JOptionPane.INFORMATION_MESSAGE);
                    }
                    catch (Exception ex)
                    {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage(), "Error",JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            // ========== SAVE ==========
            save.addActionListener(e ->
            {
                MainViewer mainViewer = MainViewer.getInstance();

                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Save CV Data File");
                fileChooser.setCurrentDirectory(new File("data"));

                int userSelection = fileChooser.showSaveDialog(frame);

                if (userSelection == JFileChooser.APPROVE_OPTION)
                {
                    File fileToSave = fileChooser.getSelectedFile();
                    String filePath = fileToSave.getAbsolutePath();
                    
                    if (!filePath.toLowerCase().endsWith(".csv"))
                    {
                        filePath += ".csv";
                    }
                    
                    try
                    {
                        mainViewer.saveToFile(filePath);
                        JOptionPane.showMessageDialog(frame, "Saved: " + filePath, "Success", JOptionPane.INFORMATION_MESSAGE);
                    }
                    catch (IOException ex)
                    {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            // ========== QUIT ==========
            quit.addActionListener(e -> System.exit(0));

            fileMenu.add(open);
            fileMenu.addSeparator();
            fileMenu.add(save);
            fileMenu.addSeparator();
            fileMenu.add(quit);

            menuBar.add(fileMenu);
            frame.setJMenuBar(menuBar);

            // loads the initial data
            CsvLoader.loadFromFile("data/cv_data.csv");

            frame.setContentPane(MainViewer.getInstance());
            frame.setVisible(true);
        });
    }
}
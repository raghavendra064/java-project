import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class QrCodeGenerator extends JFrame {

    private JTextField inputField;
    private JLabel qrLabel;
    private JButton generateButton;
    private JButton saveButton;

    private BufferedImage qrImage;

    public QrCodeGenerator() {

        setTitle("QR Code Generator");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel titleLabel = new JLabel(
                "QR Code Generator",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();

        centerPanel.setLayout(
                new BoxLayout(centerPanel, BoxLayout.Y_AXIS)
        );

        JLabel inputLabel = new JLabel(
                "Enter Text or URL:"
        );

        inputLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        inputField = new JTextField();

        inputField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 40)
        );

        inputField.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        generateButton = new JButton(
                "Generate QR Code"
        );

        generateButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        qrLabel = new JLabel();

        qrLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        qrLabel.setPreferredSize(
                new Dimension(300, 300)
        );

        saveButton = new JButton(
                "Save QR Code"
        );

        saveButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        saveButton.setEnabled(false);

        centerPanel.add(inputLabel);

        centerPanel.add(
                Box.createVerticalStrut(10)
        );

        centerPanel.add(inputField);

        centerPanel.add(
                Box.createVerticalStrut(15)
        );

        centerPanel.add(generateButton);

        centerPanel.add(
                Box.createVerticalStrut(20)
        );

        centerPanel.add(qrLabel);

        centerPanel.add(
                Box.createVerticalStrut(15)
        );

        centerPanel.add(saveButton);

        panel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        add(panel);

        generateButton.addActionListener(
                e -> generateQRCode()
        );

        saveButton.addActionListener(
                e -> saveQRCode()
        );
    }

    private void generateQRCode() {

        String text = inputField.getText().trim();

        if (text.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter some text or a URL.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        try {

            QRCodeWriter qrCodeWriter =
                    new QRCodeWriter();

            BitMatrix bitMatrix =
                    qrCodeWriter.encode(
                            text,
                            BarcodeFormat.QR_CODE,
                            300,
                            300
                    );

            qrImage =
                    MatrixToImageWriter.toBufferedImage(
                            bitMatrix
                    );

            ImageIcon icon =
                    new ImageIcon(qrImage);

            qrLabel.setIcon(icon);

            saveButton.setEnabled(true);

            JOptionPane.showMessageDialog(
                    this,
                    "QR Code generated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (WriterException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error generating QR Code: "
                            + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void saveQRCode() {

        if (qrImage == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please generate a QR Code first.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        JFileChooser fileChooser =
                new JFileChooser();

        fileChooser.setDialogTitle(
                "Save QR Code"
        );

        fileChooser.setFileFilter(
                new FileNameExtensionFilter(
                        "PNG Images",
                        "png"
                )
        );

        fileChooser.setSelectedFile(
                new File("my_qr_code.png")
        );

        int result =
                fileChooser.showSaveDialog(this);

        if (result ==
                JFileChooser.APPROVE_OPTION) {

            File file =
                    fileChooser.getSelectedFile();

            if (!file.getName()
                    .toLowerCase()
                    .endsWith(".png")) {

                file = new File(
                        file.getAbsolutePath()
                                + ".png"
                );
            }

            try {

                javax.imageio.ImageIO.write(
                        qrImage,
                        "PNG",
                        file
                );

                JOptionPane.showMessageDialog(
                        this,
                        "QR Code saved successfully!\n\n"
                                + file.getAbsolutePath(),
                        "Saved",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error saving QR Code: "
                                + ex.getMessage(),
                        "Save Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            QrCodeGenerator app =
                    new QrCodeGenerator();

            app.setVisible(true);
        });
    }
}
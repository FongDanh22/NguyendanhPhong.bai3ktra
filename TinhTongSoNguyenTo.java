package ktra1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TinhTongSoNguyenTo extends JFrame {

    private JTextField txtN;
    private JButton btnTinh;
    private JLabel lblKetQua;
    private JLabel lblSoNguyenTo;
    private JTextArea txtNguyenTo;
    private JProgressBar progressBar;

    public TinhTongSoNguyenTo() {

        setTitle("Tính tổng các số nguyên tố nhỏ hơn N");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel(
                "TÍNH TỔNG CÁC SỐ NGUYÊN TỐ NHỎ HƠN N",
                JLabel.CENTER
        );
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel lblN = new JLabel("Nhập N:");
        txtN = new JTextField(15);

        btnTinh = new JButton("Tính");

        JPanel panelInput = new JPanel();
        panelInput.add(lblN);
        panelInput.add(txtN);
        panelInput.add(btnTinh);

        lblSoNguyenTo = new JLabel("Các số nguyên tố:");

        txtNguyenTo = new JTextArea(8, 45);
        txtNguyenTo.setEditable(false);
        txtNguyenTo.setLineWrap(true);
        txtNguyenTo.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(txtNguyenTo);

        lblKetQua = new JLabel("Tổng: ");
        lblKetQua.setFont(new Font("Arial", Font.BOLD, 16));

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);

        JPanel panelCenter = new JPanel(new BorderLayout(5, 5));

        JPanel panelDanhSach = new JPanel(new BorderLayout());
        panelDanhSach.add(lblSoNguyenTo, BorderLayout.NORTH);
        panelDanhSach.add(scrollPane, BorderLayout.CENTER);

        panelCenter.add(panelDanhSach, BorderLayout.CENTER);

        JPanel panelBottom = new JPanel(new GridLayout(2, 1, 5, 5));
        panelBottom.add(lblKetQua);
        panelBottom.add(progressBar);
        setLayout(new BorderLayout(10, 10));

        add(lblTitle, BorderLayout.NORTH);
        add(panelInput, BorderLayout.PAGE_START);
        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
        btnTinh.addActionListener(this::tinhTong);
    }

    private void tinhTong(ActionEvent e) {

        String input = txtN.getText().trim();

        if (input.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập N!",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int n;

        try {
            n = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "N phải là số nguyên!",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (n <= 2) {
            JOptionPane.showMessageDialog(
                    this,
                    "N phải lớn hơn 2!",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        btnTinh.setEnabled(false);
        txtNguyenTo.setText("");
        lblKetQua.setText("Đang tính...");
        progressBar.setValue(0);

        SwingWorker<Long, String> worker =
                new SwingWorker<Long, String>() {

            @Override
            protected Long doInBackground() throws Exception {

                long tong = 0;

                for (int i = 2; i < n; i++) {

                    if (isPrime(i)) {
                        tong += i;
                        publish(String.valueOf(i));
                    }
                    int progress =
                            (int) ((i * 100L) / (n - 1));

                    setProgress(progress);
                    Thread.sleep(1);
                }

                return tong;
            }
            @Override
            protected void process(java.util.List<String> chunks) {

                for (String number : chunks) {

                    txtNguyenTo.append(number + "  ");
                }
            }
            @Override
            protected void done() {

                try {

                    long ketQua = get();

                    lblKetQua.setText(
                            "Tổng các số nguyên tố nhỏ hơn "
                            + n + " = " + ketQua
                    );

                    progressBar.setValue(100);

                } catch (Exception ex) {

                    lblKetQua.setText("Có lỗi xảy ra!");

                    JOptionPane.showMessageDialog(
                            TinhTongSoNguyenTo.this,
                            "Lỗi: " + ex.getMessage(),
                            "Lỗi",
                            JOptionPane.ERROR_MESSAGE
                    );

                } finally {

                    btnTinh.setEnabled(true);
                }
            }
        };
        worker.addPropertyChangeListener(evt -> {

            if ("progress".equals(evt.getPropertyName())) {

                int progress =
                        (Integer) evt.getNewValue();

                progressBar.setValue(progress);
            }
        });
        worker.execute();
    }
    private boolean isPrime(int number) {

        if (number < 2) {
            return false;
        }

        if (number == 2) {
            return true;
        }

        if (number % 2 == 0) {
            return false;
        }

        for (int i = 3; i * i <= number; i += 2) {

            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            TinhTongSoNguyenTo frame =
                    new TinhTongSoNguyenTo();

            frame.setVisible(true);
        });
    }
}
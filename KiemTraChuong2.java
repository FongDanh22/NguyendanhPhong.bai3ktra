package kiemtra;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KiemTraChuong2 extends JFrame {

    // Các ô nhập thông tin
    JTextField txtHoTen, txtNgaySinh, txtN;
    JTextField txtTenHP, txtCC, txtGK, txtCK;

    JButton btnThem, btnTinh, btnXoa;

    JTable table;
    DefaultTableModel model;

    public KiemTraChuong2() {
        setTitle("Kiểm tra chương 2");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel pThongTin = new JPanel(new GridLayout(2, 4, 10, 10));
        pThongTin.setBorder(BorderFactory.createTitledBorder("Thông tin sinh viên"));

        pThongTin.add(new JLabel("Họ tên:"));
        txtHoTen = new JTextField();
        pThongTin.add(txtHoTen);

        pThongTin.add(new JLabel("Ngày sinh:"));
        txtNgaySinh = new JTextField();
        pThongTin.add(txtNgaySinh);

        pThongTin.add(new JLabel("Số học phần (n):"));
        txtN = new JTextField();
        pThongTin.add(txtN);

        pThongTin.add(new JLabel(""));
        pThongTin.add(new JLabel(""));

        JPanel pHocPhan = new JPanel(new GridLayout(2, 5, 10, 10));
        pHocPhan.setBorder(BorderFactory.createTitledBorder("Nhập điểm học phần"));

        pHocPhan.add(new JLabel("Tên học phần"));
        pHocPhan.add(new JLabel("Điểm CC"));
        pHocPhan.add(new JLabel("Điểm GK"));
        pHocPhan.add(new JLabel("Điểm CK"));
        pHocPhan.add(new JLabel(""));

        txtTenHP = new JTextField();
        txtCC = new JTextField();
        txtGK = new JTextField();
        txtCK = new JTextField();

        pHocPhan.add(txtTenHP);
        pHocPhan.add(txtCC);
        pHocPhan.add(txtGK);
        pHocPhan.add(txtCK);

        btnThem = new JButton("Thêm");
        pHocPhan.add(btnThem);

        String[] columns = {
            "Họ tên",
            "Ngày sinh",
            "Tên học phần",
            "CC",
            "GK",
            "CK",
            "Tổng kết",
            "Xếp loại"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel pButton = new JPanel();

        btnTinh = new JButton("Tính điểm");
        btnXoa = new JButton("Xóa");

        pButton.add(btnTinh);
        pButton.add(btnXoa);

        setLayout(new BorderLayout(10, 10));

        JPanel pTop = new JPanel(new GridLayout(2, 1, 5, 5));
        pTop.add(pThongTin);
        pTop.add(pHocPhan);

        add(pTop, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(pButton, BorderLayout.SOUTH);


        btnThem.addActionListener(e -> themHocPhan());

        btnTinh.addActionListener(e -> tinhDiem());

        btnXoa.addActionListener(e -> xoaDong());
    }

    private void themHocPhan() {
        try {
            String hoTen = txtHoTen.getText();
            String ngaySinh = txtNgaySinh.getText();
            String tenHP = txtTenHP.getText();

            if (hoTen.isEmpty() || ngaySinh.isEmpty() || tenHP.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Vui lòng nhập đầy đủ thông tin!");
                return;
            }

            double cc = Double.parseDouble(txtCC.getText());
            double gk = Double.parseDouble(txtGK.getText());
            double ck = Double.parseDouble(txtCK.getText());

            if (cc < 0 || cc > 10 ||
                gk < 0 || gk > 10 ||
                ck < 0 || ck > 10) {

                JOptionPane.showMessageDialog(this,
                        "Điểm phải nằm trong khoảng 0 đến 10!");
                return;
            }

            double tongKet = cc * 0.1 + gk * 0.3 + ck * 0.6;
            String xepLoai = xepLoai(tongKet);

            model.addRow(new Object[]{
                hoTen,
                ngaySinh,
                tenHP,
                cc,
                gk,
                ck,
                String.format("%.2f", tongKet),
                xepLoai
            });

            txtTenHP.setText("");
            txtCC.setText("");
            txtGK.setText("");
            txtCK.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Điểm phải là số!");
        }
    }

    private void tinhDiem() {

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Chưa có học phần nào!");
            return;
        }

        double tong = 0;

        for (int i = 0; i < model.getRowCount(); i++) {
            tong += Double.parseDouble(
                    model.getValueAt(i, 6).toString()
            );
        }

        double trungBinh = tong / model.getRowCount();

        JOptionPane.showMessageDialog(this,
                "Điểm trung bình các học phần: "
                + String.format("%.2f", trungBinh)
                + "\nXếp loại chung: "
                + xepLoai(trungBinh));
    }

    private String xepLoai(double diem) {

        if (diem >= 8.5) {
            return "Giỏi";
        } else if (diem >= 7.0) {
            return "Khá";
        } else if (diem >= 5.0) {
            return "Trung bình";
        } else {
            return "Yếu";
        }
    }

    private void xoaDong() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Hãy chọn dòng cần xóa!");
            return;
        }

        model.removeRow(row);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new KiemTraChuong2().setVisible(true);
        });
    }
}
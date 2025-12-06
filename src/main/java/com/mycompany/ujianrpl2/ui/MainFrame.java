/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ujianrpl2.ui;

/**
 *
 * @author USER
 */
import com.mycompany.ujianrpl2.config.SpringConfig;
import com.mycompany.ujianrpl2.entity.Todo;
import com.mycompany.ujianrpl2.service.TodoService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainFrame extends JFrame {

    private TodoService todoService;
    private JTable table;
    private DefaultTableModel model;

    private final String[] STATUS = {"Belum", "Proses", "Selesai"};
    private final String[] PRIORITAS = {"Tinggi", "Sedang", "Rendah"};

    public MainFrame() {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(SpringConfig.class);
        todoService = ctx.getBean(TodoService.class);

        setTitle("Aplikasi To-Do List - ujianrpl2");
        setSize(950, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{"ID", "Judul", "Deskripsi", "Status", "Prioritas", "Deadline"}, 0);
        table = new JTable(model);
        loadData();

        JButton btnTambah = new JButton("Tambah");
        btnTambah.addActionListener(e -> tambahData());

        JButton btnUpdate = new JButton("Update");
        btnUpdate.addActionListener(e -> updateData());

        JButton btnHapus = new JButton("Hapus");
        btnHapus.addActionListener(e -> hapusData());

        JButton btnCari = new JButton("Cari");
        btnCari.addActionListener(e -> cariData());

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadData());

        JPanel panel = new JPanel();
        panel.add(btnTambah);
        panel.add(btnUpdate);
        panel.add(btnHapus);
        panel.add(btnCari);
        panel.add(btnRefresh);

        add(new JScrollPane(table), "Center");
        add(panel, "South");
    }

    private void loadData() {
        model.setRowCount(0);
        List<Todo> list = todoService.getAll();
        for (Todo t : list) {
            model.addRow(new Object[]{
                    t.getId(), t.getJudul(), t.getDeskripsi(), t.getStatus(),
                    t.getPrioritas(), t.getDeadline()
            });
        }
    }

    private void tambahData() {
        JTextField txtJudul = new JTextField();
        JTextField txtDeskripsi = new JTextField();
        JComboBox<String> cbStatus = new JComboBox<>(STATUS);
        JComboBox<String> cbPrioritas = new JComboBox<>(PRIORITAS);
        JTextField txtDeadline = new JTextField("2025-01-01");

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.add(new JLabel("Judul:")); form.add(txtJudul);
        form.add(new JLabel("Deskripsi:")); form.add(txtDeskripsi);
        form.add(new JLabel("Status:")); form.add(cbStatus);
        form.add(new JLabel("Prioritas:")); form.add(cbPrioritas);
        form.add(new JLabel("Deadline (YYYY-MM-DD):")); form.add(txtDeadline);

        int result = JOptionPane.showConfirmDialog(this, form, "Tambah Data", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                Todo t = new Todo();
                t.setJudul(txtJudul.getText());
                t.setDeskripsi(txtDeskripsi.getText());
                t.setStatus(cbStatus.getSelectedItem().toString());
                t.setPrioritas(Todo.Prioritas.valueOf(cbPrioritas.getSelectedItem().toString()));
                t.setDeadline(LocalDate.parse(txtDeadline.getText()));

                todoService.save(t);
                loadData();
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Format deadline salah! Gunakan YYYY-MM-DD");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Prioritas atau status salah!");
            }
        }
    }

    private void updateData() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Pilih data dulu!"); return; }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());

        JTextField txtJudul = new JTextField(model.getValueAt(row, 1).toString());
        JTextField txtDeskripsi = new JTextField(model.getValueAt(row, 2).toString());
        JComboBox<String> cbStatus = new JComboBox<>(STATUS);
        cbStatus.setSelectedItem(model.getValueAt(row, 3));
        JComboBox<String> cbPrioritas = new JComboBox<>(PRIORITAS);
        cbPrioritas.setSelectedItem(model.getValueAt(row, 4));
        JTextField txtDeadline = new JTextField(model.getValueAt(row, 5).toString());

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.add(new JLabel("Judul Baru:")); form.add(txtJudul);
        form.add(new JLabel("Deskripsi Baru:")); form.add(txtDeskripsi);
        form.add(new JLabel("Status Baru:")); form.add(cbStatus);
        form.add(new JLabel("Prioritas Baru:")); form.add(cbPrioritas);
        form.add(new JLabel("Deadline Baru (YYYY-MM-DD):")); form.add(txtDeadline);

        int result = JOptionPane.showConfirmDialog(this, form, "Update Data", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                Todo t = new Todo();
                t.setId(id);
                t.setJudul(txtJudul.getText());
                t.setDeskripsi(txtDeskripsi.getText());
                t.setStatus(cbStatus.getSelectedItem().toString());
                t.setPrioritas(Todo.Prioritas.valueOf(cbPrioritas.getSelectedItem().toString()));
                t.setDeadline(LocalDate.parse(txtDeadline.getText()));

                todoService.update(t);
                loadData();
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Format deadline salah! Gunakan YYYY-MM-DD");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Prioritas atau status salah!");
            }
        }
    }

    private void hapusData() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Pilih data dulu!"); return; }

        int konfirmasi = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(model.getValueAt(row, 0).toString());
            todoService.delete(id);
            loadData();
        }
    }

    private void cariData() {
        String key = JOptionPane.showInputDialog("Cari judul / deskripsi:");
        if (key == null || key.isEmpty()) return;

        model.setRowCount(0);
        List<Todo> list = todoService.search(key);
        for (Todo t : list) {
            model.addRow(new Object[]{
                    t.getId(), t.getJudul(), t.getDeskripsi(), t.getStatus(),
                    t.getPrioritas(), t.getDeadline()
            });
        }
    }
}

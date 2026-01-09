package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.QLSVModel;
import model.ThiSinh;
import model.Tinh;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;
import java.awt.Font;
import java.util.ArrayList;
import java.util.Date;
import java.awt.Color;

import javax.swing.Action;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.border.BevelBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import controller.QLSVController;

import javax.swing.JRadioButton;

public class QLSVView extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public QLSVModel model;
	public JTextField textField_MaSinhVien;
	public JTable table;
	public JTextField textField_ID;
	public JTextField textField_HoVaTen;
	public JTextField textField_NgaySinh;
	public JTextField textField;
	public JTextField textField_1;
	public JTextField textField_2;
	public JTextField textField_3;
	public ButtonGroup btn_gioiTinh;
	public JComboBox comboBox_QueQuan;
	public JComboBox comboBox_QueQuan_1;
	public JRadioButton radioButton_nam;
	public JRadioButton radioButton_nu;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QLSVView frame = new QLSVView();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public QLSVView() {
		setTitle(" ");
		this.model = new QLSVModel();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 801, 809);
		
		Action action = new QLSVController(this);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu menuFile = new JMenu("File");
		menuFile.setBackground(Color.WHITE);
		menuFile.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		menuBar.add(menuFile);
		
		JMenuItem menuOpen = new JMenuItem("Open");
		menuOpen.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		menuFile.add(menuOpen);
		
		JMenuItem menuClose = new JMenuItem("Close");
		menuClose.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		menuFile.add(menuClose);
		
		JSeparator separator = new JSeparator();
		menuFile.add(separator);
		
		JMenuItem menuExit = new JMenuItem("Exit");
		menuExit.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		menuFile.add(menuExit);
		
		JMenu menuAbout = new JMenu("About");
		menuAbout.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		menuBar.add(menuAbout);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("About Me");
		mntmNewMenuItem.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		menuAbout.add(mntmNewMenuItem);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel label_QueQuan = new JLabel("Quê Quán");
		label_QueQuan.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_QueQuan.setBounds(29, 11, 102, 45);
		contentPane.add(label_QueQuan);
		
		JLabel label_MaSinhVien = new JLabel("Mã Sinh Viên");
		label_MaSinhVien.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_MaSinhVien.setBounds(348, 11, 116, 45);
		contentPane.add(label_MaSinhVien);
		
		textField_MaSinhVien = new JTextField();
		textField_MaSinhVien.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField_MaSinhVien.setColumns(10);
		textField_MaSinhVien.setBounds(459, 11, 222, 45);
		contentPane.add(textField_MaSinhVien);
		
		JButton btnTim = new JButton("Tìm");
		btnTim.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnTim.setBounds(691, 11, 89, 45);
		contentPane.add(btnTim);
		
		comboBox_QueQuan_1 = new JComboBox();
		ArrayList<Tinh>listTinh = Tinh.getDSTinh();
		comboBox_QueQuan_1.addItem("");
		for (Tinh tinh : listTinh) {
			comboBox_QueQuan_1.addItem(tinh.getTenTinh());
		}
		comboBox_QueQuan_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		comboBox_QueQuan_1.setBounds(114, 11, 224, 45);
		contentPane.add(comboBox_QueQuan_1);
		
		JLabel lblNewLabel = new JLabel("Danh sách thí sinh");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setBounds(10, 67, 151, 51);
		contentPane.add(lblNewLabel);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 18));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"M\u00E3 th\u00ED sinh", "H\u1ECD t\u00EAn", "Qu\u00EA qu\u00E1n", "Ngày Sinh", "Gi\u1EDBi t\u00EDnh", "\u0110i\u1EC3m 1", "\u0110i\u1EC3m 2", "\u0110i\u1EC3m 3"
			}
		));
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(20, 113, 743, 232);
		contentPane.add(scrollPane);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 67, 765, 2);
		contentPane.add(separator_1);
		
		JSeparator separator_2 = new JSeparator();
		separator_2.setBounds(10, 352, 765, 2);
		contentPane.add(separator_2);
		
		JLabel lblNewLabel_1 = new JLabel("Thông tin thí sinh");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(10, 367, 141, 34);
		contentPane.add(lblNewLabel_1);
		
		JLabel label_MaSinhVien_1 = new JLabel("Mã Sinh Viên");
		label_MaSinhVien_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_MaSinhVien_1.setBounds(10, 399, 116, 45);
		contentPane.add(label_MaSinhVien_1);
		
		textField_ID = new JTextField();
		textField_ID.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField_ID.setColumns(10);
		textField_ID.setBounds(121, 399, 222, 45);
		contentPane.add(textField_ID);
		
		JLabel label_HoVaTen = new JLabel("Họ và tên");
		label_HoVaTen.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_HoVaTen.setBounds(10, 449, 116, 45);
		contentPane.add(label_HoVaTen);
		
		textField_HoVaTen = new JTextField();
		textField_HoVaTen.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField_HoVaTen.setColumns(10);
		textField_HoVaTen.setBounds(121, 449, 222, 45);
		contentPane.add(textField_HoVaTen);
		
		JLabel label_QueQuan_1 = new JLabel("Quê quán");
		label_QueQuan_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_QueQuan_1.setBounds(10, 499, 116, 45);
		contentPane.add(label_QueQuan_1);
		
		JLabel label_NgaySinh = new JLabel("Ngày sinh");
		label_NgaySinh.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_NgaySinh.setBounds(10, 547, 116, 45);
		contentPane.add(label_NgaySinh);
		
		textField_NgaySinh = new JTextField();
		textField_NgaySinh.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField_NgaySinh.setColumns(10);
		textField_NgaySinh.setBounds(121, 547, 222, 45);
		contentPane.add(textField_NgaySinh);
		
		comboBox_QueQuan = new JComboBox();
		comboBox_QueQuan.addItem("");
		for (Tinh tinh : listTinh) {
			comboBox_QueQuan.addItem(tinh.getTenTinh());
		}
		comboBox_QueQuan.setBounds(121, 496, 222, 48);
		contentPane.add(comboBox_QueQuan);
		
		JLabel lblNewLabel_2 = new JLabel("Giới tính");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2.setBounds(10, 603, 74, 34);
		contentPane.add(lblNewLabel_2);
		
		radioButton_nam = new JRadioButton("Nam");
		radioButton_nam.setFont(new Font("Tahoma", Font.PLAIN, 18));
		radioButton_nam.setBounds(124, 609, 62, 23);
		contentPane.add(radioButton_nam);
		
		radioButton_nu = new JRadioButton("Nữ");
		radioButton_nu.setFont(new Font("Tahoma", Font.PLAIN, 18));
		radioButton_nu.setBounds(227, 609, 62, 23);
		contentPane.add(radioButton_nu);
		
		btn_gioiTinh = new ButtonGroup();
		btn_gioiTinh.add(radioButton_nam);
		btn_gioiTinh.add(radioButton_nu);
		
		JLabel label_Mon1 = new JLabel("Môn1");
		label_Mon1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_Mon1.setBounds(390, 399, 116, 45);
		contentPane.add(label_Mon1);
		
		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField.setColumns(10);
		textField.setBounds(501, 399, 222, 45);
		contentPane.add(textField);
		
		JLabel label_Mon2 = new JLabel("Môn 2");
		label_Mon2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_Mon2.setBounds(390, 449, 116, 45);
		contentPane.add(label_Mon2);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(501, 449, 222, 45);
		contentPane.add(textField_1);
		
		JLabel label_Mon3 = new JLabel("Môn 3");
		label_Mon3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_Mon3.setBounds(390, 499, 116, 45);
		contentPane.add(label_Mon3);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(501, 499, 222, 45);
		contentPane.add(textField_2);
		
		JLabel label_MaSinhVien_1_4 = new JLabel("Tổng Môn");
		label_MaSinhVien_1_4.setFont(new Font("Tahoma", Font.PLAIN, 18));
		label_MaSinhVien_1_4.setBounds(390, 547, 116, 45);
		contentPane.add(label_MaSinhVien_1_4);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField_3.setColumns(10);
		textField_3.setBounds(501, 547, 222, 45);
		contentPane.add(textField_3);
		
		JButton btnThem = new JButton("Thêm");
		btnThem.addActionListener(action);
		btnThem.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnThem.setBounds(29, 648, 114, 45);
		contentPane.add(btnThem);
		
		JButton btnXoa = new JButton("Xóa");
		btnXoa.addActionListener(action);
		btnXoa.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnXoa.setBounds(180, 648, 114, 45);
		contentPane.add(btnXoa);
		
		JButton btnCapNhat = new JButton("Cập nhật");
		btnCapNhat.addActionListener(action);
		btnCapNhat.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnCapNhat.setBounds(328, 648, 116, 45);
		contentPane.add(btnCapNhat);
		
		JButton btnLuu = new JButton("Lưu");
		btnLuu.addActionListener(action);
		btnLuu.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnLuu.setBounds(472, 648, 114, 45);
		contentPane.add(btnLuu);
		
		JButton btnHuyBo = new JButton("Hủy bỏ");
		btnHuyBo.addActionListener(action);
		btnHuyBo.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnHuyBo.setBounds(619, 648, 116, 45);
		contentPane.add(btnHuyBo);
		
		JSeparator separator_3 = new JSeparator();
		separator_3.setBounds(10, 635, 765, 2);
		contentPane.add(separator_3);
		
		this.setVisible(true);
	}

	public void xoaForm() {
		// TODO Auto-generated method stub
		textField_ID.setText("");
		textField_HoVaTen.setText("");
		textField_MaSinhVien.setText("");
		textField_NgaySinh.setText("");
		textField.setText("");
		textField_1.setText("");
		textField_2.setText("");
		textField_3.setText("");
		comboBox_QueQuan.setSelectedIndex(-1);
		btn_gioiTinh.clearSelection();
	}

	public void themHoacCapNhatSinhVien(ThiSinh ts) {
		// TODO Auto-generated method stub
 		DefaultTableModel model_table = (DefaultTableModel) table.getModel();
		if(!this.model.kiemTraTonTai(ts)) {  
		this.model.insert(ts);
		model_table.addRow(new Object[]{
				ts.getMaThiSinh()+"",
				ts.getTenThiSinh(),
				ts.getQueQuan().getTenTinh(),
				ts.getNgaySinh().getDate()+"/"+(ts.getNgaySinh().getMonth()+1)+"/"+(ts.getNgaySinh().getYear()+1900),
//				ts.getNgaySinh().getDate(),
				(ts.isGioiTinh()?"Nam":"Nữ"),
				ts.getDiemMon1()+"",
				ts.getDiemMon2()+"",
				ts.getDiemMon3()+"",
				});
	}else {
		this.model.update(ts);
		int soLuongDong = model_table.getRowCount();
		for (int i = 0; i < soLuongDong; i++) {
			String id = model_table.getValueAt(i, 0)+"";
			if(id.equals(ts.getMaThiSinh()+"")) {
				model_table.setValueAt(ts.getMaThiSinh()+"",i,0);
				model_table.setValueAt(ts.getTenThiSinh()+"",i,1);
				model_table.setValueAt(ts.getQueQuan().getTenTinh()+"",i,2);
				model_table.setValueAt(ts.getNgaySinh().getDate()+"/"+(ts.getNgaySinh().getMonth()+1)+"/"+(ts.getNgaySinh().getYear()+1900)+"",i,3);
				model_table.setValueAt((ts.isGioiTinh()?"Nam":"Nữ"),i,4);
				model_table.setValueAt(ts.getDiemMon1()+"",i,5);
				model_table.setValueAt(ts.getDiemMon2()+"",i,6);
				model_table.setValueAt(ts.getDiemMon3()+"",i,7);
			}
			
		}
	}
	}
//	public void capNhatThiSinh(ThiSinh ts) {
//		// TODO Auto-generated method stub
//		
//	}
	public void getThiSinhDangChon() {
		DefaultTableModel model_table = (DefaultTableModel) table.getModel();
		int i_row = table.getSelectedRow();
		int maThiSinh = Integer.valueOf(model_table.getValueAt(i_row, 0)+"");
		String tenThiSinh = model_table.getValueAt(i_row, 1)+"";
		Tinh tinh = Tinh.getTinhByTen(model_table.getValueAt(i_row, 2)+"");
		String s_ngaySinh=model_table.getValueAt(i_row, 3)+"";
		Date ngaySinh = new Date(s_ngaySinh);
		String textGioiTinh = model_table.getValueAt(i_row, 4)+"";
		boolean gioiTinh = textGioiTinh.equals("Nam");
		float diemMon1 = Float.valueOf(model_table.getValueAt(i_row, 5)+"");
		float diemMon2 = Float.valueOf(model_table.getValueAt(i_row, 6)+"");
		float diemMon3 = Float.valueOf(model_table.getValueAt(i_row, 7)+"");
		ThiSinh ts = new ThiSinh();
		return ts ;
	}
	public void hienThiThongTinThiSinhDaChon() {
		// TODO Auto-generated method stub
		DefaultTableModel model_table = (DefaultTableModel) table.getModel();
		int i_row = table.getSelectedRow();
		
		int maThiSinh = Integer.valueOf(model_table.getValueAt(i_row, 0)+"");
		String tenThiSinh = model_table.getValueAt(i_row, 1)+"";
		Tinh tinh = Tinh.getTinhByTen(model_table.getValueAt(i_row, 2)+"");
		String s_ngaySinh=model_table.getValueAt(i_row, 3)+"";
		Date ngaySinh = new Date(s_ngaySinh);
		String textGioiTinh = model_table.getValueAt(i_row, 4)+"";
		boolean gioiTinh = textGioiTinh.equals("Nam");
		float diemMon1 = Float.valueOf(model_table.getValueAt(i_row, 5)+"");
		float diemMon2 = Float.valueOf(model_table.getValueAt(i_row, 6)+"");
		float diemMon3 = Float.valueOf(model_table.getValueAt(i_row, 7)+"");
		
//		ThiSinh ts = new ThiSinh(maThiSinh, tenThiSinh, tinh, ngaySinh, gioiTinh, diemMon1, diemMon2, diemMon3)
		this.textField_ID.setText(maThiSinh+"");
		this.textField_HoVaTen.setText(tenThiSinh+"");
		this.comboBox_QueQuan.setSelectedItem(tinh.getTenTinh());
		this.textField_NgaySinh.setText(s_ngaySinh+"");
		if (gioiTinh) {
			radioButton_nam.setSelected(true);
		}else {
			radioButton_nu.setSelected(true);
		}
//		this.btn_gioiTinh.setSelected(null, gioiTinh);
		this.textField.setText(diemMon1+"");
		this.textField_1.setText(diemMon2+"");
		this.textField_2.setText(diemMon3+"");
	}

	public void thucHienXoa() {
		// TODO Auto-generated method stub
		DefaultTableModel model_table = (DefaultTableModel) table.getModel();
		int i_row = table.getSelectedRow();
		int luaChon = JOptionPane.showConfirmDialog(this,"Bạn có chắc chắn xoắ không: ");
		if(luaChon==JOptionPane.YES_OPTION) {
			this.model.delete(ts);
			model_table.removeRow(i_row);
		}
	}
}

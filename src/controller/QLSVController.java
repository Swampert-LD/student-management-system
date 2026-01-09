package controller;

import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.util.Date;

import javax.swing.Action;
import javax.swing.JOptionPane;

import model.ThiSinh;
import model.Tinh;
import view.QLSVView;

public class QLSVController implements Action{
	public QLSVView view;
	
	public QLSVController(QLSVView view) {
		this.view = view;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String cm = e.getActionCommand();
//		JOptionPane.showMessageDialog(view,"Bạn vừa ấn vào : " +cm);
		if(cm.equals("Thêm")) {
			this.view.xoaForm();
			this.view.model.setLuaChon("Thêm");
		}else if(cm.equals("Lưu")) {
			try {
				int maThiSinh = Integer.valueOf(this.view.textField_ID.getText());
				String tenThiSinh = this.view.textField_HoVaTen.getText();
				int queQuan = this.view.comboBox_QueQuan.getSelectedIndex();
				Tinh tinh = Tinh.getTinhById(queQuan);
				Date ngaySinh = new Date (this.view.textField_NgaySinh.getText());
				boolean gioiTinh = true;
//				String chonGioiTinh = this.view.btn_gioiTinh.getSelection()+"";
				if(this.view.radioButton_nam.isSelected()) {
					gioiTinh=true;
				}else if (this.view.radioButton_nu.isSelected()) {
					gioiTinh=false;
				}
				float diemMon1 = Float.valueOf(this.view.textField.getText());
				float diemMon2 = Float.valueOf(this.view.textField_1.getText());
				float diemMon3 = Float.valueOf(this.view.textField_2.getText());
				
				ThiSinh ts = new ThiSinh(maThiSinh, tenThiSinh, tinh, ngaySinh, gioiTinh, diemMon1, diemMon2, diemMon3);
				this.view.themHoacCapNhatSinhVien(ts);
			} catch (Exception e2) {
				// TODO: handle exception
				e2.printStackTrace();
			}	
		}else if(cm.equals("Cập nhật")) {
			this.view.hienThiThongTinThiSinhDaChon();
		}else if(cm.equals("Xóa")) {
			this.view.thucHienXoa();
		}
	}

	@Override
	public Object getValue(String key) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void putValue(String key, Object value) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setEnabled(boolean b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void addPropertyChangeListener(PropertyChangeListener listener) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removePropertyChangeListener(PropertyChangeListener listener) {
		// TODO Auto-generated method stub
		
	}
	
}

package model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

public class Tinh {
	private int maTinh;
	private String tenTinh;
	
	public Tinh(int maTinh, String tenTinh) {
		super();
		this.maTinh = maTinh;
		this.tenTinh = tenTinh;
	}

	public int getMaTinh() {
		return maTinh;
	}

	public void setMaTinh(int maTinh) {
		this.maTinh = maTinh;
	}

	public String getTenTinh() {
		return tenTinh;
	}

	public void setTenTinh(String tenTinh) {
		this.tenTinh = tenTinh;
	}

	@Override
	public String toString() {
		return "Tinh [maTinh=" + maTinh + ", tenTinh=" + tenTinh + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(maTinh, tenTinh);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tinh other = (Tinh) obj;
		return maTinh == other.maTinh && Objects.equals(tenTinh, other.tenTinh);
	}
	public static ArrayList<Tinh> getDSTinh(){
		String [] arr_tinh= {
								"Cao Bằng",
								"Sơn La",
								"Lai Châu",
								"Lạng Sơn",
								"Tuyên Quang",
								"Lào Cai",
								"Thái Nguyên",
								"Điện Biên",
								"Phú Thọ",
								"Bắc Ninh",
								"Hà Nội",
								"Quảng Ninh",
								"Hải Phòng",
								"Hưng Yên",
								"Ninh Bình",
								"Thanh Hóa",
								"Nghệ An",
								"Hà Tĩnh",
								"Quảng Trị",
								"Huế",
								"Đà Nẵng",
								"Quảng Ngãi",
								"Gia Lai",
								"Đắk Lắk",
								"Khánh Hòa",
								"Lâm Đồng",
								"Đồng Nai",
								"Thành phố Hồ Chí Minh",
								"Tây Ninh",
								"Đồng Tháp",
								"Vĩnh Long",
								"Cần Thơ",
								"An Giang",
								"Cà Mau"};
		ArrayList<Tinh> listTinh=new ArrayList<Tinh>();
		int i=0;
		for (String tenTinh : arr_tinh) {
			Tinh t = new Tinh(i,tenTinh);
			listTinh.add(t);
		}
		return listTinh;
	}

	public static Tinh getTinhById(int queQuan) {
		// TODO Auto-generated method stub
		return Tinh.getDSTinh().get(queQuan);
	}

	public static Tinh getTinhByTen(String tenTinh) {
		// TODO Auto-generated method stub
		ArrayList<Tinh> listTinh = Tinh.getDSTinh();
		for (Tinh tinh : listTinh) {
			if (tinh.tenTinh.equals(tenTinh)) 
				return tinh;			
		}
		return null;
	}
	
}

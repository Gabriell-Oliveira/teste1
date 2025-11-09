package ui;

import java.util.Date;

import dao.PincelDao;
import entidades.Pincel;

public class Principal {
	public static void main(String[] args) {
		Pincel p  = new Pincel();
		p.setMarca("Castel");
		p.setCor("Preto");
		p.setData(new Date());
		
		PincelDao.salvar(p);
	}
}

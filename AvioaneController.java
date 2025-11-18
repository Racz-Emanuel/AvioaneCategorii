package ro.emanuel.controller;

import java.sql.SQLException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import ro.emanuel.dao.AvioaneDao;
import ro.emanuel.pojo.Avioane;

@Controller
public class AvioaneController {
	
	@GetMapping("/avioane")
	public ModelAndView detaliiAvioane(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Avioane dbavioane = AvioaneDao.getAvioaneById(id);
		
		if(dbavioane != null) {
			map.put( "x" , dbavioane );
			return new ModelAndView("avioane.jsp", map);
		}
		
		map.put("errMsg", "Avionul cu id " + id + " nu a fost gasit");
		
		
		return new ModelAndView("error.jsp", map);
	}
}
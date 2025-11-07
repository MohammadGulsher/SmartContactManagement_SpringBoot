package com.contact.UserController;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.contact.Repository.UserRepository;
import com.contact.Service.ContactService;
import com.contact.model.Contact;
import com.contact.model.User;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ContactService contactService;
	
	@ModelAttribute
	public void addCommonData(Model m,Principal p)
	{
		String username=p.getName();
		User u=userRepository.getUserByUserName(username);
		m.addAttribute("user", u);
	}
	
	@GetMapping("/")
	public String base()
	{
		return "normal/base";
	}
	
	//DDashBoard Home...
	@GetMapping("/index")
	public String user(Model m,Principal p)
	{
		
		return "normal/user_dashboard";
	}
	//Add addFrom...
	@GetMapping("/addform")
	public String addform(Model m)
	{
		m.addAttribute("contact",new Contact());
		return "normal/add_contact";
	}
	
	@PostMapping("/addformProcessing")
	public String addforms(@ModelAttribute Contact contact,@RequestParam("file") MultipartFile file,
			HttpSession session)
	{
		String name=file.isEmpty() ? "default.jpg":file.getOriginalFilename();
		contact.setImage(name);
		Contact c = contactService.saveUserContact(contact);
		if(ObjectUtils.isEmpty(c))
		{
			session.setAttribute("succMsg","Register is SuccessFully!!");
		}else
		{
			session.setAttribute("errorMsg", "Something is error");
		}
		
		return "redirect:/normal/add_contact";
	}
	
	//show contacts handler
	//per page [5]
	//current page =0 [page]
	//GetAllContact...
	@GetMapping("/showDisplay/{page}")
	public String  getAllContact(@PathVariable("page")Integer page, Model m)
	{
		m.addAttribute("contacts",contactService.getAllContact());
		return "normal/viewContact";
	}
	
	//ContactDelete...
	@GetMapping("/contactDelete/{cId}")
	public String DeleteContact(@PathVariable int cId,HttpSession session)
	{
		Boolean contact=contactService.deleteConatct(cId);
		if(contact)
		{
			session.setAttribute("succMsg","Delete Contact is SuccessFully!");
		}else
		{
			session.setAttribute("errorMsg","Something is wrong");
		}
		return "redirect:/normal/showDisplay";
	}
}







package com.contact.RemoveCommon;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class CommonRemoveSession implements RemoveMessage{

	@Override
	public void removeSessionMethod() {
		HttpServletRequest remove=((ServletRequestAttributes)(RequestContextHolder.getRequestAttributes())).getRequest();
		
		HttpSession session=remove.getSession();
		session.removeAttribute("succMsg");
		session.removeAttribute("errorMsg");
	}

}

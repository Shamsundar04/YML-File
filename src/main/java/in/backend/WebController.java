package in.backend;
 
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {
	
	private MessageProperties msg;
	private SecurityProperties security;
	
	public WebController(MessageProperties msg, SecurityProperties security) {
		super();
		this.msg = msg;
		this.security=security;
	}

	@GetMapping("/welcome")	
	public String getWelcomeMsg() {
		Map<String, String> message=msg.getMessage();
		String string = message.get("welcome");
		return string;
	}
	
	@GetMapping("/security")
	public Object getSecurity(){
		return security.getSecurity();
	}
}
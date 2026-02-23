package tw.hui.spring4.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import tw.hui.spring4.test.User;

/*
 * request => Controller -> Model 網頁所需要的資料
 *                       -> View(Resolver) -> Thymeleaf 在解 -> HTML
 *                       -> Response
 * request => RestController
 *         -> return String(Web Page Content) or ResponseEntity.ok(物件)
 */

@Controller
@RequestMapping("/")
public class WebController {
	
	/*
	 * ThymeleafViewResolver: prefix + viewName + suffix
	 * 預設值:
	 * spring.thymeleaf.prefix=classpath:/templates/
	 * spring.thymeleaf.suffix=.html
	 */
	
	@RequestMapping("/index")
	public String index() {
		return "index";
	}
	
	@RequestMapping("/member/index")
	public String memberIndex() {
		return "member/index";
	}
	
	@RequestMapping("page1")
	public String page1(Model model) {
		model.addAttribute("companyName", "Jenny Big Company");
		model.addAttribute("userName", "Jenny");
		
		User user = new User();
		user.setName("Hui");
		user.setGender(false);
		user.setAge(26);
		model.addAttribute("user", user);
		System.out.println(user);
		
		String now = LocalDateTime.now().format(
				DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
		model.addAttribute("now", now);
		
		return "page1";
	}
}

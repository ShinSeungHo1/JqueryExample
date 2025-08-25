package kr.happyjob.study.system.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import kr.happyjob.study.common.comnUtils.ComnCodUtil;
import kr.happyjob.study.system.model.UserMgmtModel;
import kr.happyjob.study.system.service.UserMgmtService;

@Controller
@RequestMapping("/system/")
public class UserMgmtContoller {
	
	@Autowired
	UserMgmtService userMgmtService;
	
	// Set logger
	private final Logger logger = LogManager.getLogger(this.getClass());

	// Get class name for logger
	private final String className = this.getClass().toString();
	
	
	
	/**
	 * 사용자 관리 초기화면
	 */
	@RequestMapping("userMgmt.do")
	public String userMgmt(Model model, @RequestParam Map<String, Object> paramMap, HttpServletRequest request,
			HttpServletResponse response, HttpSession session) throws Exception {
		
		logger.info("+ Start " + className + ".userMgmt");
		logger.info("   - paramMap : " + paramMap);
		
		logger.info("+ End " + className + ".userMgmt");
  
		return "system/usermgr";   
	}
	
	/**
	 * 사용자 관리 초기화면
	 */
	@RequestMapping("userlist.do")
	public String userlist(Model model, @RequestParam Map<String, Object> paramMap, HttpServletRequest request,
			HttpServletResponse response, HttpSession session) throws Exception {
		
		logger.info("+ Start " + className + ".userlist");
		logger.info("   - paramMap : " + paramMap);
		
		int currentpage = Integer.parseInt((String)paramMap.get("currentpage"));
		int pagesize = Integer.parseInt((String)paramMap.get("pagesize"));
		int startpos = (currentpage - 1) * pagesize;
		
		paramMap.put("currentpage", currentpage);
		paramMap.put("pagesize", pagesize);
		paramMap.put("startpos", startpos);
		
		List<UserMgmtModel> userlist = userMgmtService.userlist(paramMap);
		int usertotalcnt = userMgmtService.userlisttotalcnt(paramMap);
		
		model.addAttribute("userlist",userlist);
		model.addAttribute("usertotalcnt",usertotalcnt);
		model.addAttribute("currentpage",currentpage);
		model.addAttribute("pagesize",pagesize);
		
		logger.info("+ End " + className + ".userlist");
  
		return "system/userlist";   
	}
	
	/** 특정 사용자 조회 */
	@RequestMapping("userSelect.do")
	@ResponseBody
	public Map<String, Object> userSelect(Model model, @RequestParam Map<String, Object> paramMap, HttpServletRequest request,
			HttpServletResponse response, HttpSession session) throws Exception {
		
		logger.info("+ Start " + className + ".userlist");
		logger.info("   - paramMap : " + paramMap);
		
		Map<String, Object> returnMap = new HashMap<>();
		
		UserMgmtModel userData = userMgmtService.userSelect(paramMap);
		
		returnMap.put("userData", userData);
		
		logger.info("+ End " + className + ".userlist");
  
		return returnMap;   
	}
	
	/** ID 중복 체크 */
	@RequestMapping("idDupCheck.do")
	@ResponseBody
	public Map<String, Object> idDupCheck(Model model, @RequestParam Map<String, Object> paramMap, HttpServletRequest request,
			HttpServletResponse response, HttpSession session) throws Exception {
		
		logger.info("+ Start " + className + ".userlist");
		logger.info("   - paramMap : " + paramMap);
		
		Map<String, Object> returnMap = new HashMap<>();
		
		int idCnt = userMgmtService.idDupCheck(paramMap);
		
		if(idCnt > 0) {
			returnMap.put("idCheck", "N");
			returnMap.put("idCheckMsg", "아이디가 중복되었습니다!");
		} else {
			returnMap.put("idCheck", "Y");
			returnMap.put("idCheckMsg", "아이디 사용가능합니다!");
		}
		
		logger.info("+ End " + className + ".userlist");
  
		return returnMap;   
	}

}

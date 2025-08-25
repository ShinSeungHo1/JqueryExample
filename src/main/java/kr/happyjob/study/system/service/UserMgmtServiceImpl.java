package kr.happyjob.study.system.service;

import java.util.List;
import java.util.Map;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.happyjob.study.system.dao.UserMgmtDao;
import kr.happyjob.study.system.model.UserMgmtModel;

@Service
public class UserMgmtServiceImpl implements UserMgmtService {

	// Set logger
	private final Logger logger = LogManager.getLogger(this.getClass());
	
	// Get class name for logger
	private final String className = this.getClass().toString();
	
	@Autowired
	UserMgmtDao userMgmtDao;
	
	/** 사용자 목록 조회 */
	public List<UserMgmtModel> userlist(Map<String, Object> paramMap) throws Exception {
		
		return userMgmtDao.userlist(paramMap);
		
	}
	
	/** 사용자 목록 카운트 조회 */
	public int userlisttotalcnt(Map<String, Object> paramMap) throws Exception {
		
		return userMgmtDao.userlisttotalcnt(paramMap);
		
	}

	@Override
	public UserMgmtModel userSelect(Map<String, Object> paramMap) throws Exception {
		
		return userMgmtDao.userSelect(paramMap);
	}

	@Override
	public int idDupCheck(Map<String, Object> paramMap) throws Exception {
		
		return userMgmtDao.idDupCheck(paramMap);
	}
	
}

package kr.happyjob.study.system.dao;

import java.util.List;
import java.util.Map;

import kr.happyjob.study.system.model.UserMgmtModel;

public interface UserMgmtDao {

	// 사용자 목록 조회
	public List<UserMgmtModel> userlist(Map<String, Object> paramMap) throws Exception;

	// 사용자 목록 카운트 조회
	public int userlisttotalcnt(Map<String, Object> paramMap)throws Exception ;

	// 특정 사용자 조회
	public UserMgmtModel userSelect(Map<String, Object> paramMap) throws Exception;

	// ID 중복 체크
	public int idDupCheck(Map<String, Object> paramMap) throws Exception;
	
}

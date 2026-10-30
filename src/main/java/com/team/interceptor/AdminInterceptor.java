package com.team.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.team.model.EmployeesDTO;

// 관리자 전용 경로에 대해 서버에서 권한을 검사한다
// (화면에서 메뉴를 숨기는 것만으로는 URL을 직접 입력한 요청을 막을 수 없다)
@Component
public class AdminInterceptor implements HandlerInterceptor {

   @Override
   public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
         throws Exception {

      EmployeesDTO login = (EmployeesDTO)request.getSession().getAttribute("login");

      if(login == null || login.isAdmin() == false) {
         response.sendError(HttpServletResponse.SC_FORBIDDEN, "관리자만 접근할 수 있습니다");
         return false;
      }
      return true;
   }
}

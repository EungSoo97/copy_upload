package com.es.el.attr;

import javax.servlet.http.HttpServletRequest;

public class Model {
	
	public static void getExchange(HttpServletRequest request) {
		int price = Integer.parseInt(request.getParameter("p"));
		int money = Integer.parseInt(request.getParameter("m"));
		
		int ex = money - price;
		int ex2 = money - price;
		
		String say = "잔돈 여기 있습니다~~";
		if (price == money) {
			say = "감사합니다.";
		} else if (price > money) {
			say = "돈 모자른데요..? -_-?";
			
	}

		request.setAttribute("price", price);
		request.setAttribute("money", money);
		request.setAttribute("exchagne", ex);
		request.setAttribute("say", say);
		
		// 위에서처럼 필요한 것들을 따로 실어서 보내도 되는데,
		// 그걸 한데 뭉쳐서 보내기 (객체)
		
		Result r = new Result(price, money, ex, say);
		request.setAttribute("rr", r);
		
		
		
}
	public static void makeValue(HttpServletRequest request) {
		int asd = Integer.parseInt(request.getParameter("asd"));
			asd *= -1;
		request.setAttribute("asdasd", asd);
		
	}


}


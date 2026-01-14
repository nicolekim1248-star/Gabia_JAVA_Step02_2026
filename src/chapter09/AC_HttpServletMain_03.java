package chapter09;

public class AC_HttpServletMain_03 {

	public static void main(String[] args) {
		
		method(new AC_LoginService());
		method(new AC_FileDownloadService());
	}

	public static void method(AC_HttpServlet h) {
		h.service();
	}
}

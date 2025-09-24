<html>

	<body>
		<h1>Hello, <%= request.getParameter("username") %>!</h1>
		<jsp:include page="action_include.jsp"/>
		<jsp:useBean id="user" class="jsp_bean.User" />
		<jsp:setProperty name="user" property="name" value="Rohit" />
		<h1 style="color:red">Hello <jsp:getProperty name="user" property="name"/></h1>
 	</body>
</html>
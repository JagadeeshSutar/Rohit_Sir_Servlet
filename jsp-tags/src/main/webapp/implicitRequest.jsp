<html>
	<body>
		<% String name = (String)request.getAttribute("name"); %>
		<% int age = (Integer)request.getAttribute("age"); %>

		<h1>Name : <%= name %></h1>
		<h1>Age : <%= age %></h1>
	</body>
</html>
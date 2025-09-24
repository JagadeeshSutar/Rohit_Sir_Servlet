<html>
<body>
	//declaration
	<%!int add(int a, int b) {
		return a + b;
	}%>
	<%!int counter;%>
	//Scriplet
	<%
	int sum = add(5, 10);
	counter++;
	%>

	//Expression
	<h1>
		Sum is :
		<%=sum%></h1>
	<h1>
		Counter:
		<%=counter%></h1>


</body>
</html>
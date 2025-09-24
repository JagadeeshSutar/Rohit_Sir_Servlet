<html>
  <body>
    <% 
       String name = (String) session.getAttribute("name");
       int age = (Integer) session.getAttribute("age");
    %>
    <h1>Hello <%= name %>, your age is <%= age %>.</h1>
  </body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<body bgcolor="cyan">
<form action="createMovie.jsp" method="post" style="background-color: cyan; width: 500px; margin: 100px">

<h1>Movie entry page</h1>
  <div class="form-group">
    <label for="exampleInputEmail1">Title</label>
    <input type="text" class="form-control" name="title" placeholder="Enter title">
  </div>
   <br>
  <div class="form-group">
    <label for="exampleInputPassword1">Length</label>
    <input type="text" class="form-control" name="length" placeholder="length">
  </div>
   <br>
  <div class="form-group">
    <label for="exampleInputPassword1">Rating</label>
    <input type="text" class="form-control" name="rating" placeholder="weight">
  </div>
  <br>
  <button type="submit" class="btn btn-primary">Submit</button>
 
</form>
</body>
</html>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

	<html>

	<head>
		<title>Add Employee</title>
		<link rel="stylesheet" href="/css/add.css">
	</head>

	<body>

		<h2>Add Employee</h2>

		<form action="/save" method="post">

			<label>Name</label>
			<input type="text" name="name" />

			<label>Department</label>
			<input type="text" name="department" />

			<label>Designation</label>
			<input type="text" name="desgination" />

			<label>Experience</label>
			<input type="number" name="exp" />

			<button type="submit">Save</button>

		</form>

	</body>

	</html>
<html>

<head>
	<title>Edit Employee</title>
	<link rel="stylesheet" href="/css/add.css">
</head>

<body>

	<h2>Edit Employee</h2>

	<form action="/update" method="post">

		<input type="hidden" name="id" value="${employee.id}" />

		<label>Name</label>
		<input type="text" name="name" value="${employee.name}" />

		<label>Department</label>
		<input type="text" name="department" value="${employee.department}" />

		<label>Designation</label>
		<input type="text" name="desgination" value="${employee.desgination}" />

		<label>Experience</label>
		<input type="number" name="exp" value="${employee.exp}" />

		<button type="submit">Update</button>

	</form>

</body>

</html>
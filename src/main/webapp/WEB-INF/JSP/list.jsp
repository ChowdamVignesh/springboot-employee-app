<%@ taglib prefix="c" uri="jakarta.tags.core" %>

	<html>

	<head>
		<title>Employee List</title>
		<link rel="stylesheet" href="/css/list.css">
	</head>

	<body>

		<h2>Employee List</h2>

		<a href="/add">Add New Employee</a>

		<table>
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Department</th>
				<th>Designation</th>
				<th>Experience</th>
				<th>Actions</th>
			</tr>

			<c:forEach var="emp" items="${employees}">
				<tr>
					<td>${emp.id}</td>
					<td>${emp.name}</td>
					<td>${emp.department}</td>
					<td>${emp.desgination}</td>
					<td>${emp.exp}</td>
					<td>
						<a href="/view/${emp.id}">View</a>
						<a href="/edit/${emp.id}">Edit</a>
						<a href="/delete/${emp.id}">Delete</a>
					</td>
				</tr>
			</c:forEach>

		</table>

	</body>

	</html>
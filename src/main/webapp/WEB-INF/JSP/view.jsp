<html>

<head>
	<title>View Employee</title>
	<link rel="stylesheet" href="/css/view.css">
</head>

<body>

	<h2>Employee Details</h2>

	<div class="view-container">

		<div class="view-item">
			<strong>ID:</strong> ${employee.id}
		</div>

		<div class="view-item">
			<strong>Name:</strong> ${employee.name}
		</div>

		<div class="view-item">
			<strong>Department:</strong> ${employee.department}
		</div>

		<div class="view-item">
			<strong>Designation:</strong> ${employee.desgination}
		</div>

		<div class="view-item">
			<strong>Experience:</strong> ${employee.exp}
		</div>

		<a href="/list" class="back-btn">Back</a>

	</div>

</body>

</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Profile</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: Arial, sans-serif;
	background: linear-gradient(135deg, #667eea, #764ba2);
	min-height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
}

.profile-card {
	background: white;
	width: 420px;
	padding: 35px;
	border-radius: 15px;
	box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
}

h1 {
	text-align: center;
	color: #333;
	margin-bottom: 25px;
	font-size: 28px;
}

.profile-details {
	display: flex;
	flex-direction: column;
	gap: 15px;
}

.profile-details label {
	display: block;
	background: #f4f6fb;
	padding: 13px;
	border-left: 4px solid #667eea;
	border-radius: 5px;
	color: #333;
	font-size: 15px;
}

.profile-details span {
	font-weight: bold;
	color: #667eea;
}

.footer {
	text-align: center;
	margin-top: 25px;
	color: #888;
	font-size: 12px;
}

@media ( max-width : 480px) {
	.profile-card {
		width: 90%;
		padding: 25px;
	}
}
</style>

</head>

<body>

	<div class="profile-card">

		<h1>Employee Profile</h1>

		<div class="profile-details">

			<label>Employee ID : <span>${employeeId}</span></label> <label>Employee
				Name : <span>${fname}</span>
			</label> <label>Employee City : <span>${city}</span></label> <label>Employee
				Salary : <span>${salary}</span>
			</label> <label>Employee Email : <span>${email}</span></label> <label>Employee
				Mobile No : <span>${mobile}</span>
			</label>

		</div>

		<div class="footer">Employee Management System</div>

	</div>

</body>
</html>

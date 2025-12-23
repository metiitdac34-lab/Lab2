
<html>
	<head>
		<title>cmpy-app</title>
        <link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link href="https://fonts.googleapis.com/css2?family=Inter:ital,opsz,wght@0,14..32,100..900;1,14..32,100..900&display=swap" rel="stylesheet">
	</head>
	<body style="font-family:  Inter, sans-serif;font-size: small;">
		<h1>Welcome Hr</h1>
		<hr/>
		<h2>Please Enter Employee Details</h2>
		<form method="post">
			<p>
				<b>Employee Number</b><br/>
				<input required type="text" name="empno" />
			</p>
			<p>
				<b>Employee Name</b><br/>
				<input required type="text" name="ename" />
			</p>
            	
            	<p>
				<b>Employee Salary</b><br/>
				<input required type="text" name="sal" />
			</p>
            	<p>
				<b>Employee Commission</b><br/>
				<input required type="text" name="comm" />
			</p>
            	<p>
				<b>Employee Department No</b><br/>
				<input required type="text" name="deptno" />
			</p>
			<p>
				<input type="submit"  value="Apply"/>
			</p>
		</form>
		<p>
			<b>${requestScope.problem}</b>
		</p>
		<hr/>
		
	</body>
</html>
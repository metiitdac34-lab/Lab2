
<html>
	<head>
		<title>cmpy-app</title>
		<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link href="https://fonts.googleapis.com/css2?family=Inter:ital,opsz,wght@0,14..32,100..900;1,14..32,100..900&display=swap" rel="stylesheet">
	</head>
	<body style="font-family:  Inter, sans-serif; font-size: small;">  
		<h1>Welcome Hr</h1>
		<hr/>
		<h2>Please Sign-In</h2>
		<form method="post">
			<p>
				<b>User ID</b><br/>
				<input required type="text" name="userId" />
			</p>
			<p>
				<b>Password</b><br/>
				<input required type="password" name="password" />
			</p>
			<p>
				<input type="submit" value="Login" />
			</p>
		</form>
		<p>
			<b>${requestScope.problem}</b>
		</p>
		<hr/>
		
	</body>
</html>
<%@ taglib prefix="d" uri="demo.app.tags" %>
<jsp:useBean id="dept" class="app.components.HrModelBean" scope="session" />
<html>
	<head>
		<title>demo-app</title>
        <link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link href="https://fonts.googleapis.com/css2?family=Inter:ital,opsz,wght@0,14..32,100..900;1,14..32,100..900&display=swap" rel="stylesheet">
	</head>
	<body style="font-family:  Inter, sans-serif;font-size: small;">
		<h1>Welcome hr</h1>
		<hr/>
		<h2>Department ${dept.id}</h2>
        <table border="1">
            <tr>
                <th>Dept No</th>
                <th>Dept Name</th>
                <th>Location</th>
            </tr>
            <d:fetchDepts deptVar="entry" deptSource="${dept.dept}">
                <tr>
                <td><a href="/emp?deptno=${entry.deptno}">${entry.deptno}</a></td>
                <td><a href="/emp?deptno=${entry.deptno}">${entry.dname}</a></td>
                <td><a href="/emp?deptno=${entry.deptno}">${entry.location}</a></td>
                </tr>
            </d:fetchDepts>
        </table>
        <p>
            <a href="/">Logout</a>
        </p>
	</body>
    <hr/>
   
</html>
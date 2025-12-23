<%@ taglib prefix="d" uri="demo.app.tags" %>
<jsp:useBean id="emp" class="app.components.DeptModelBean" scope="request" />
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
		<h2>Employees of this Department</h2>
        <table border="1">
            <tr>
                <th>Employee No</th>
                <th>Employee Name</th>
    
                <th>Employee Salary</th>
                <th>Employee Commission</th>
                <th>Employee DepartmentNo</th>
            </tr>
            <d:fetchEmps empVar="entry" empSource="${emp.employees}">
                <tr>
                    <td>${entry.empno}</td>
                    <td>${entry.ename}</td>
                    
                    <td>${entry.salary}</td>
                    <td>${entry.commission}</td>
                    <td>${entry.deptno}</td>
                </tr>
            </d:fetchEmps>
        </table>
        <button><a href="/add-employee">Add Employee</a></button>
        <p>
            <a href="/">Logout</a>
        </p>
	</body>
    <hr/>
   
</html>
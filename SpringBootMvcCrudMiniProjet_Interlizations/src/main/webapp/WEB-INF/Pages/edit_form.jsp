<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Edit Student</title>
    <style>
        body {
            background-color: #000;
            color: #00ff00;
            font-family: "Courier New", Courier, monospace;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        form {
            background-color: #111;
            padding: 30px 40px;
            border: 2px solid #00ff00;
            border-radius: 10px;
            box-shadow: 0 0 20px #00ff00;
            width: 400px;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #00ff00;
            text-shadow: 0 0 5px #00ff00;
        }

        label, input {
            display: block;
            width: 100%;
            margin-bottom: 15px;
        }

        input[type="text"], input[name="id"] {
            background-color: #000;
            color: #00ff00;
            border: 1px solid #00ff00;
            padding: 8px;
            font-size: 16px;
        }

        input[readonly] {
            background-color: #222;
        }

        input[type="submit"] {
            background-color: #000;
            color: #00ff00;
            border: 2px solid #00ff00;
            padding: 10px;
            font-size: 16px;
            cursor: pointer;
            transition: all 0.3s;
        }

        input[type="submit"]:hover {
            background-color: #00ff00;
            color: #000;
        }
    </style>
</head>
<body>

    <form action="edit" method="post">
    
    <h2>Open Form And Previous Data</h2><br><br>
    
        <h2>Edit Student</h2>

        <label>Student ID:</label>
        <input name="id" value="${studentVO.id}" readonly="readonly" />

        <label>Name:</label>
        <input type="text" name="name" value="${studentVO.name}" />


        <label>Course:</label>
        <input type="text" name="course" value="${studentVO.course}" />

        <input type="submit" value="Update" />
        
        
    </form>

</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<style>
	body {
		font-family: sans-serif;
	}
	.container {
		margin: 0 auto;
		width: 600px;
		height: auto;
	}
	.flex {
		display: flex;
		flex-direction: row;
		margin: 10px 0;
		box-sizing: border-box;
	}
	.inputText {
		box-sizing: border-box;
		width: 50%;
	}
	.inputText.firstItem {
		margin-right: 10px;
	}
	input[type="text"] {
		width: 100%;
		box-sizing: border-box;
		padding: 5px;
	}
	input[type="email"],
	input[type="password"] {
		width: 100%;
		margin: 10px 0;
		padding: 5px;
		box-sizing: border-box;
	}
	#Birthday {
        display: block;
        text-align: left;
     }

     select {
        width: 17%;
        padding: 5px;
        margin-bottom: 10px;
        margin: 10px 10px 10px 0;
        box-sizing: border-box;
     }

     #Female {
        margin-right: 5px;
     }

     button {
        margin-top: 10px;
        width: 100%;
        background-color: blue;
        color: white;
        padding: 6px;
        border: none;
        cursor: pointer;
    }
</style>

<script>
    window.onload = function () {
        const daySelect = document.getElementById("day");
        const monthSelect = document.getElementById("month");
        const yearSelect = document.getElementById("year");

        for (let i = 1; i <= 31; i++) {
            const option = document.createElement("option");
            option.value = i;
            option.text = i;
            daySelect.appendChild(option);
        }

        for (let i = 1; i <= 12; i++) {
            const option = document.createElement("option");
            option.value = i;
            option.text = i;
            monthSelect.appendChild(option);
        }

        const currentYear = new Date().getFullYear();
        for (let i = currentYear; i >= 1900; i--) {
            const option = document.createElement("option");
            option.value = i;
            option.text = i;
            yearSelect.appendChild(option);
        }
    };
</script>
</head>
<body>
	<div class="container">
		<form action="${pageContext.request.contextPath}/register" method="post">
			<c:if test="${errors != null || errorMessage != null}">
				<div style="color:red;">
					<c:out value="${errorMessage}" escapeXml="false"/>
					<c:out value="${errors}" escapeXml="false"/>
				</div>
			</c:if>

			<h1 style="text-align: center;">User Registration Form</h1>
			
			<div class="flex">
				<div class="inputText firstItem">
					<input name="firstname" type="text" placeholder="First Name" value="<c:out value='${user.firstName}'/>">
				</div>
				<div class="inputText">
					<input name="lastname" type="text" placeholder="Last Name" value="<c:out value='${user.lastName}'/>">
				</div>
			</div>
			
			<input name="email" type="email" placeholder="Your Email" value="<c:out value='${user.email}'/>"> <br>
			<input name="reemail" type="email" placeholder="Re-enter Email"> <br>
			<input name="password" type="password" placeholder="New Password"> <br>
			
			<label id="Birthday" for="Birthday">Birthday</label>
			<select name="month" id="month">
	        	<option value="">Month</option>
	        </select>
	        <select name="day" id="day">
	            <option value="">Day</option>
	        </select>
	        <select name="year" id="year">
	            <option value="">Year</option>
	        </select> <br>
	        
	        <input type="radio" name="gender" id="FemaleGender" value="Female" <c:if test="${user.gender == 'Female'}">checked</c:if>>
	        <label for="FemaleGender" id="Female">Female</label>
	        
	        <input type="radio" name="gender" id="MaleGender" value="Male" <c:if test="${user.gender == 'Male'}">checked</c:if>>
	        <label for="MaleGender" id="Male">Male</label>
	        
	        <button type="submit">Sign Up</button>
		</form>
	</div>
</body>
</html>

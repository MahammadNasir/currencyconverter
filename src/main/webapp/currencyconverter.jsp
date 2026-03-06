<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Currency Converter</title>

<link rel="stylesheet" href="NewFile.css">

</head>
<body>

<div class="container">

<h2>Currency Converter</h2>

<form action="convert">

<label>Select From Currency</label>
<select name="FromCurrency" required>
<option value="" selected disabled>--Select Currency--</option>
<option>USD</option>
<option>RS</option>
<option>KWD</option>
</select>

<label>Enter Amount</label>
<input type="text" name="amount" placeholder="Enter amount" required>

<label>Select To Currency</label>
<select name="ToCurrency" required>
<option value="" selected disabled>--Select Currency--</option>
<option>USD</option>
<option>RS</option>
<option>KWD</option>
</select>

<button type="submit">Convert</button>

</form>

</div>

</body>
</html>
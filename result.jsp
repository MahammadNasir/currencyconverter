<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<jsp:include page="header.jsp"/>

<style>
.result-box{
    width: 450px;
    margin: 80px auto;
    padding: 30px;
    background: linear-gradient(135deg,#4facfe,#00f2fe);
    border-radius: 12px;
    box-shadow: 0px 8px 20px rgba(0,0,0,0.2);
    text-align:center;
    font-family: Arial, sans-serif;
    color:white;
}

.result-box h2{
    margin-bottom:20px;
}

.result-text{
    font-size:22px;
    font-weight:bold;
}

.highlight{
    color:yellow;
    font-size:26px;
}
</style>

<div class="result-box">

<h2> Conversion Result</h2>

<p class="result-text">
<span class="highlight"><%= request.getAttribute("amount") %></span>
${from}
=
<span class="highlight">${result}</span>
${to}
</p>

</div>
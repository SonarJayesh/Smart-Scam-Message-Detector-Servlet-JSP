<!DOCTYPE html>
<html>
<head>
<title>Scam Detector</title>
<style>
body {
    font-family: Arial;
    background: #0f172a;
    color: white;
    text-align: center;
}
.container {
    margin-top: 100px;
}
textarea {
    width: 400px;
    height: 150px;
    padding: 10px;
}
button {
    padding: 10px 20px;
    background: #22c55e;
    border: none;
    color: white;
}
</style>
</head>
<body>

<div class="container">
<h1>🔍 Scam Message Detector</h1>

<form action="detect" method="post">
<textarea name="message" placeholder="Paste message here..."></textarea><br><br>
<button type="submit">Check</button>
</form>

</div>

</body>
</html>
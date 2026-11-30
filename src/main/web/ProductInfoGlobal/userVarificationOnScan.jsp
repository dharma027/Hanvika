<!DOCTYPE html>
<html lang="en">

<head>
    <title>Farmer-Login</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <link rel="stylesheet" href="./custom.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.16.0/umd/popper.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</head>

<body>
    <div class="container">
        <div id="main" class="main-container">
            <div class="box">
                <h2><img src="./corteva.svg" class="img-fluid logo"></h2>
                <form>
                    <div class="input-box">
                        <input id="name" type="text" name="name" required="" autocomplete="off">
                        <label>Name</label>
                    </div>
                    <div class="input-box">
                        <input id="mobno" type="text" name="mobileNumber" required="" autocomplete="off">
                        <label>Mobile Number</label>
                    </div>
                    <input id="submit" type="submit" name="" value="Submit">
                </form>
                   


            </div>
        </div> 
        <div id="logged-in">
        </div>

	<!--	<%@ include file="/common/footer.jsp"%>
	<script src="<%=request.getContextPath()%>/includes/MasterJs/QRLogin.js"></script>-->
    </div>
</body> 
</html>
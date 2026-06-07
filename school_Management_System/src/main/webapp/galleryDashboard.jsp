<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>School Gallery</title>

<style>
body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: #f4f6f9;
}

header {
    background: #2c3e50;
    color: white;
    padding: 20px;
}

.header-container {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

header h1 {
    margin: 0;
}

.home-btn {
    background: #3498db;
    color: white;
    padding: 8px 15px;
    text-decoration: none;
    border-radius: 5px;
    font-weight: bold;
    transition: background 0.3s;
}

.home-btn:hover {
    background: #2980b9;
}

header h1 {
    margin: 0;
}

.gallery {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 15px;
    padding: 20px;
}

.gallery-item {
    background: white;
    border-radius: 10px;
    overflow: hidden;
    box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    transition: transform 0.3s;
}

.gallery-item:hover {
    transform: scale(1.05);
}

.gallery-item img {
    width: 100%;
    height: 200px;
    object-fit: cover;
}

.caption {
    padding: 10px;
    text-align: center;
    font-weight: bold;
}

footer {
    text-align: center;
    padding: 15px;
    background: #2c3e50;
    color: white;
}
</style>
</head>

<body>

<header>
    <div class="header-container">
        <h1>School Gallery</h1>
        <a href="schoolPROJECT_mainPAge.html" class="home-btn">Home</a>
    </div>
    <p>Events & Activities</p>
</header>

<section class="gallery">

    <div class="gallery-item">
        <img src="https://picsum.photos/400/300?random=1" alt="Sports Day">
        <div class="caption">Sports Day</div>
    </div>

    <div class="gallery-item">
        <img src="https://picsum.photos/400/300?random=2" alt="Annual Day">
        <div class="caption">Annual Day</div>
    </div>

    <div class="gallery-item">
        <img src="https://picsum.photos/400/300?random=3" alt="Science Fair">
        <div class="caption">Science Fair</div>
    </div>

    <div class="gallery-item">
        <img src="https://picsum.photos/400/300?random=4" alt="Class Activities">
        <div class="caption">Class Activities</div>
    </div>

    <div class="gallery-item">
        <img src="https://picsum.photos/400/300?random=5" alt="Cultural Events">
        <div class="caption">Cultural Events</div>
    </div>

    <div class="gallery-item">
        <img src="https://picsum.photos/400/300?random=6" alt="Independence Day">
        <div class="caption">Independence Day</div>
    </div>

</section>

<footer>
    <p>© 2026 School Project | All Rights Reserved</p>
</footer>

</body>
</html>
    
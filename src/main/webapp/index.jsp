<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>St. George International School</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <style>
        * { box-sizing: border-box; font-family: Arial, sans-serif; }
        body { margin: 0; background: #f4f6f9; color: #1e293b; }

        /* Navbar */

        .navbar {
            background: #ffffff;
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 50px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
            position: sticky;
            top: 0;
            z-index: 100;
        }
        .logo {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        .logo img {
            height: 50px;
        }
        .logo h2 {
            margin: 0;
            font-size: 20px;
        }
       .nav-links a {
    margin-left: 60px;
    font-size: 18px;
    text-decoration: none;
    color: #1e293b;
    font-weight: 500;
}


.nav-links a:not(.btn):hover {
    color: #e41515;
}

/* Button */
.nav-links .btn {
    display: inline-block;
    padding: 9px 16px;
    background: #0b0b0b;
    color: #ffffff;
    border-radius: 6px;
    text-decoration: none;
    transition: all 0.3s ease;
}

.nav-links .btn:hover {
    background: #f41d1d;
    transform: translateY(-3px);
    box-shadow: 0 6px 12px rgba(0,0,0,0.2);
    color: #fff; /* ensure text stays white */
}


        /* Hero Section */
        .hero {
    position: relative;
    height: 75vh;
    display: flex;
    align-items: center;
    padding: 0 60px;
    color: #fff;
    overflow: hidden;
}

/* Background image */
.hero-bg {
    position: absolute;
    inset: 0;
    width: 100%;
    height: 100%;
    object-fit: cover;
    z-index: -2;
}

/* Dark overlay (optional but recommended) */
.hero::after {
    content: "";
    position: absolute;
    inset: 0;
    background: rgba(0, 0, 0, 0.114);
    z-index: -1;
}

.hero a:hover {
    background: #f62020; /* Darker blue */
    transform: translateY(-3px); /* Slight lift */
    box-shadow: 0 6px 12px rgba(0,0,0,0.2); /* Shadow effect */
    transition: all 0.3s ease;
}


        .hero-content {
            max-width: 600px;
        }
        .hero h1 {
            font-size: 42px;
            margin-bottom: 10px;
        }
        .hero p {
            font-size: 18px;
            line-height: 1.6;
        }
        .hero a {
            display: inline-block;
            margin-top: 25rem;
            margin-left: 3rem;
            padding: 12px 22px;
            background: #080707;
            font-size: 20px;
            color: #ffffff;
            border-radius: 9px;
            text-decoration: none;
        }

        /* Section */
        .section {
            padding: 60px;
            background: #fff;
        }
        .section.gray {
            background: #f8fafc;
        }
        .section h2 {
            text-align: center;
            margin-bottom: 40px;
        }

        /* Cards */
        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 25px;
        }
        /* Cards hover effect */
.card {
    background: white;
    padding: 25px;
    border-radius: 15px;
    box-shadow: 0 4px 10px rgba(0,0,0,0.08);
    text-align: center;
    transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.card:hover {
    transform: translateY(-6px) scale(1.03); /* Slight lift and zoom */
    box-shadow: 0 10px 20px rgba(0,0,0,0.15); /* stronger shadow */
    cursor: pointer; /* makes it clear it's interactive */
}

        .card h3 {
            margin-bottom: 10px;
        }

        /* Image Gallery */
        .gallery {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
        }
       /* Gallery image hover effect */
.gallery img {
    width: 100%;
    height: 200px;
    object-fit: cover;
    border-radius: 10px;
    transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.gallery img:hover {
    transform: scale(1.05); /* slight zoom */
    box-shadow: 0 10px 20px rgba(0,0,0,0.2);
    cursor: pointer;
}


        /* Footer */
        footer {
            background: #1e293b;
            color: #cbd5f5;
            padding: 40px 60px;
        }
        footer .footer-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 30px;
        }
        footer h3 {
            color: #fff;
        }
        footer a {
            color: #cbd5f5;
            text-decoration: none;
            display: block;
            margin: 5px 0;
        }
        footer a:hover {
            color: #fff;
        }
        .copyright {
            text-align: center;
            margin-top: 30px;
            font-size: 14px;
        }

        /* --- Enhance Cards with Images/Icons --- */
.cards .card {
    background: linear-gradient(145deg, #ffffff, #f1f5f9);
    border-radius: 15px;
    padding: 30px 20px;
    text-align: center;
    box-shadow: 0 6px 15px rgba(0,0,0,0.08);
    cursor: pointer;
    display: flex;
    flex-direction: column;
    align-items: center;
}

/* Hover Effect */
.cards .card:hover {
    transform: translateY(-5px) scale(1.03);
    box-shadow: 0 15px 30px rgba(0,0,0,0.18);
    background: linear-gradient(145deg, #fefefe, #e2e8f0);
}

/* Add space for image/icon */
.cards .card img {
    width: 250px;
    height: 150px;
    object-fit: cover;
    border-radius: 10px;
    margin-bottom: 15px;
}

/* Card Titles */
.cards .card h3 {
    font-size: 22px;
    color: #1e293b;
    margin-bottom: 12px;
    font-weight: 600;
}

/* Card Description */
.cards .card p {
    font-size: 15px;
    color: #475569;
    line-height: 1.6;
}

/* Facilities Section Cards */
.section.gray .cards .card {
    background: #f8fafc;
    padding: 35px 25px;
    font-weight: 500;
    font-size: 16px;
    color: #1e293b;
    text-transform: uppercase;
    letter-spacing: 0.5px;
    border: 1px solid #e2e8f0;
    display: flex;
    flex-direction: column;
    align-items: center;
}

/* .section.gray .cards .card:hover {
    background: #fff;
    border-color: #f41d1d;
    color: #f41d1d;
    box-shadow: 0 15px 30px rgba(244, 29, 29, 0.2);
} */

/* Section Headings */
.section h2 {
    font-size: 32px;
    font-weight: 700;
    color: #2b4d84;
    margin-bottom: 50px;
    position: relative;
}

/* .section h2::after {
    content: "";
    width: 7rem;
    height: 4px;
    background: #6a5c5c;
    display: block;
    margin: 15px auto 0;
    border-radius: 2px;
} */

/* Animation on cards */
/* .cards .card, .section.gray .cards .card {
    opacity: 0;
    transform: translateY(20px);
    animation: fadeInUp 0.6s forwards;
} */

.cards .card:nth-child(1) { animation-delay: 0.1s; }
.cards .card:nth-child(2) { animation-delay: 0.2s; }
.cards .card:nth-child(3) { animation-delay: 0.3s; }
.cards .card:nth-child(4) { animation-delay: 0.4s; }
.cards .card:nth-child(5) { animation-delay: 0.5s; }
.cards .card:nth-child(6) { animation-delay: 0.6s; }

@keyframes fadeInUp {
    to {
        opacity: 1;
        transform: translateY(0);
    }
}


    </style>
</head>
<body>

<!-- Navbar -->
<div class="navbar">
    <div class="logo">
        <img src="${pageContext.request.contextPath}/resources/schoollogo.png" alt="School Logo">
        <h2>St. George International School</h2>
    </div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
        <a href="${pageContext.request.contextPath}/panel/admission.jsp">Admission</a>
        <a href="${pageContext.request.contextPath}/panel/facilities.jsp">Facilities</a>
        <a href="${pageContext.request.contextPath}/notice">Notices</a>
        <a href="#contact">Contact</a>
        <a href="${pageContext.request.contextPath}/login.jsp" class="btn">Login</a>
    </div>
</div>

<!-- Hero -->
<section class="hero">
    <img src="${pageContext.request.contextPath}/resources/mainpage.jpeg" alt="School Campus" class="hero-bg">

    <div class="hero-content">
        <!-- <h1>Shaping Future Leaders</h1>
        <p>
            A leading higher secondary school committed to academic excellence,
            discipline, and holistic student development.
        </p> -->
        <a href="${pageContext.request.contextPath}/panel/applyadmission.jsp">Apply Now</a>
    </div>
</section>


<!-- Why Choose Us -->
<section class="section">
    <h2>Why Choose Our School</h2>
<div class="cards">
    <div class="card">
        <img src="${pageContext.request.contextPath}/resources/lecture.jpg" alt="Qualified Faculty">
        <h3>Qualified Faculty</h3>
        <p>Experienced and dedicated teachers focused on student success.</p>
    </div>

    <div class="card">
        <img src="${pageContext.request.contextPath}/resources/infrastructure.jpeg" alt="Modern Infrastructure">
        <h3>Modern Infrastructure</h3>
        <p>Smart classrooms, science labs, and computer labs.</p>
    </div>

    <div class="card">
        <img src="${pageContext.request.contextPath}/resources/health.jpg" alt="Holistic Education">
        <h3>Holistic Education</h3>
        <p>Balanced focus on academics, sports, and character building.</p>
    </div>
</div>

</section>

<!-- Facilities -->
<!-- <section class="section gray">
    <h2>Our Facilities</h2>
    <div class="cards">
        <div class="card">Science Laboratories</div>
        <div class="card">Computer Lab</div>
        <div class="card">Library & Reading Hall</div>
        <div class="card">Sports & Playground</div>
        <div class="card">Transportation</div>
        <div class="card">Counseling Services</div>
    </div>
</section> -->

<!-- Gallery -->
<section class="section">
    <h2>School Life</h2>
    <div class="gallery">
        <img src="${pageContext.request.contextPath}/resources/coverphoto.png" alt="">
        <img src="${pageContext.request.contextPath}/resources/coverphoto2.jpeg" alt="">
        <img src="${pageContext.request.contextPath}/resources/coverphoto3.png" alt="">
    </div>
</section>

<!-- Footer -->
<footer>
    <div class="footer-grid">
        <div>
            <h3>About School</h3>
            <p>
                St. George International School is a reputed higher secondary
                institution providing quality education in Nepal.
            </p>
        </div>
        <div>
            <h3>Quick Links</h3>
            <a href="${pageContext.request.contextPath}/panel/admission.jsp">Admission</a>
            <a href="${pageContext.request.contextPath}/notice">Notices</a>
            <a href="${pageContext.request.contextPath}/panel/facilities.jsp">Facilities</a>
        </div>
        <div>
            <h3 id = "contact">Contact</h3>
            <p>Kathmandu, Nepal</p>
            <p>Phone:01-4518200</p>
            <p>Email: stgeorgeints@gmail.com</p>
        </div>
    </div>

    <div class="copyright">
        © 2026 St. George International School. All Rights Reserved.
    </div>
</footer>

</body>
</html>
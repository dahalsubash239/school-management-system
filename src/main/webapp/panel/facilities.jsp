<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Facilities | St. George International School</title>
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


        /* Header */
        .page-header {
            background: #5e5b5b;
            color: #fff;
            padding: 40px 60px;
        }
        .page-header h1 { margin: 0; }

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
            grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
            gap: 25px;
        }

        .card {
            background: #ffffff;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 4px 10px rgba(0,0,0,0.08);
        }

        .card:hover {
            transform: translateY(-8px);
            box-shadow: 0 10px 20px rgba(0,0,0,0.15);
            border-top: 4px solid #f30101;
        }


        .card img {
            width: 100%;
            height: 180px;
            object-fit: cover;
        }

        .card-content {
            padding: 20px;
        }

        .card-content h3 {
            margin-top: 0;
            margin-bottom: 10px;
        }

        .card-content p {
            font-size: 14px;
            line-height: 1.6;
            color: #334155;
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
        footer h3 { color: #fff; }
        footer a {
            color: #cbd5f5;
            text-decoration: none;
            display: block;
            margin: 5px 0;
        }
        footer a:hover { color: #fff; }
        .copyright {
            text-align: center;
            margin-top: 30px;
            font-size: 14px;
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

<!-- Header -->
<div class="page-header">
    <h1>Our Facilities</h1>
    <p>Modern infrastructure supporting academic excellence</p>
</div>

<!-- Academic Facilities -->
<section class="section">
    <h2>Academic Facilities</h2>
    <div class="cards">

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/microscope.jpg" alt="Science Laboratory">
            <div class="card-content">
                <h3>Science Laboratories</h3>
                <p>
                    Fully equipped Physics, Chemistry, and Biology laboratories
                    that encourage hands-on learning and experimentation.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/computerlab.jpg" alt="Computer Laboratory">
            <div class="card-content">
                <h3>Computer Laboratory</h3>
                <p>
                    Advanced computer labs with internet connectivity to support
                    digital learning and research.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/library.jpg" alt="Library">
            <div class="card-content">
                <h3>Library & Reading Hall</h3>
                <p>
                    A quiet and resource-rich environment with textbooks,
                    reference books, and study materials.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/lecture.jpg" alt="Smart Classroom">
            <div class="card-content">
                <h3>Smart Classrooms</h3>
                <p>
                    Technology-enabled classrooms that make learning interactive
                    and engaging.
                </p>
            </div>
        </div>

    </div>
</section>

<!-- Student Support Facilities -->
<section class="section gray">
    <h2>Student Support Facilities</h2>
    <div class="cards">

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/counseling.jpg" alt="Counseling">
            <div class="card-content">
                <h3>Counseling Services</h3>
                <p>
                    Professional guidance and counseling services to support
                    students academically and emotionally.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/schoolbuss.jpg" alt="Transportation">
            <div class="card-content">
                <h3>Transportation</h3>
                <p>
                    Safe and reliable transportation services across major city
                    routes.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/canteen.jpg" alt="Cafeteria">
            <div class="card-content">
                <h3>Cafeteria</h3>
                <p>
                    Hygienic cafeteria offering healthy meals and refreshments
                    for students.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/medicine.jpg" alt="Health Facility">
            <div class="card-content">
                <h3>Health & First Aid</h3>
                <p>
                    On-campus first aid facilities and basic medical support.
                </p>
            </div>
        </div>

    </div>
</section>

<!-- Sports & Activities -->
<section class="section">
    <h2>Sports & Co-Curricular Activities</h2>
    <div class="cards">

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/sports.jpg" alt="Playground">
            <div class="card-content">
                <h3>Sports Ground</h3>
                <p>
                    Spacious playgrounds for outdoor sports and physical
                    activities.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/chess.jpg" alt="Indoor Games">
            <div class="card-content">
                <h3>Indoor Games</h3>
                <p>
                    Facilities for table tennis, chess, and other indoor games.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/sports.jpg" alt="Clubs">
            <div class="card-content">
                <h3>Clubs & Societies</h3>
                <p>
                    Various academic and cultural clubs to enhance leadership
                    and teamwork.
                </p>
            </div>
        </div>

        <div class="card">
            <img src="${pageContext.request.contextPath}/resources/coverphoto2.jpeg" alt="Events">
            <div class="card-content">
                <h3>Events & Programs</h3>
                <p>
                    Regular workshops, seminars, and annual programs for overall
                    student development.
                </p>
            </div>
        </div>

    </div>
</section>

<!-- Footer -->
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
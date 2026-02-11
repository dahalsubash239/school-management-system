<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Apply for Admission | St. George International School</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <style>
    * {
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            margin: 0;
            background: #f4f6f9;
            color: #1e293b;
        }

        /* Navbar */
        .navbar {
            background: #ffffff;
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 50px;
            box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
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
            box-shadow: 0 6px 12px rgba(0, 0, 0, 0.2);
            color: #fff;
            /* ensure text stays white */
        }
        /* Page Header */
        .page-header {
            background: #2563eb;
            color: #fff;
            padding: 40px 60px;
        }
        .page-header h1 {
            margin: 0;
        }

        /* Section */
        .section {
            padding: 60px;
            background: #fff;
        }
        .section.gray {
            background: #f8fafc;
        }

        /* Form Card */
        .form-card {
            max-width: 900px;
            margin: auto;
            background: #fff;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.08);
        }

        .form-card h2 {
            margin-top: 0;
            margin-bottom: 20px;
            text-align: center;
        }

        .form-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
            gap: 20px;
        }

        label {
            font-size: 14px;
            font-weight: 600;
            margin-bottom: 5px;
            display: block;
        }

        input, select, textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #cbd5f5;
            border-radius: 6px;
            font-size: 14px;
        }

        textarea {
            resize: vertical;
            min-height: 80px;
        }

        .form-footer {
            margin-top: 30px;
            text-align: center;
        }

        .note {
            margin-top: 20px;
            background: #eff6ff;
            padding: 15px;
            border-radius: 8px;
            font-size: 14px;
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
    <script>
        function validateForm() {
          let x = document.forms["myForm"]["fname"].value;
          if (x == "") {
            alert("Name must be filled out");
            return false;
          }
        }
    </script>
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
    <h1>Apply for Admission</h1>
    <!-- <p>Higher Secondary Level (+2)</p> -->
</div>

<!-- Admission Form -->
<section class="section gray">
    <div class="form-card">
        <h2>Admission Application Form</h2>

        <form action ="${pageContext.request.contextPath}/applyAdmission" onsubmit="return validateForm()" method="post">
            <div class="form-grid">
                <div>
                    <label>First name *</label>
                    <input type="text" placeholder="first name" name = "firstName" required>
                    <label>Middle name</label>
                    <input type = "text" placeholder = "middle name" name = "middleName">
                    <label>Last name *</label>
                    <input type = "text" placeholder = "lastname" name ="lastName" required>
                </div>

                <div>
                    <label>Date of Birth *</label>
                    <input type="date" name = "dob" required>
                </div>

                <div>
                    <label>Gender * </label>
                    <select name ="gender">
                        <option value="" disabled selected>Select</option>
                        <option value = "male">Male</option>
                        <option value = "female">Female</option>
                        <option value = "other">Other</option>
                    </select>
                </div>

                <div>
                    <label>Applying For *</label>
                    <select name = "appliedClass" required>
                        <option value = -2>Nursery</option>
                        <option value = -1>LKG</option>
                        <option value = 0>UKG</option>
                        <option value = 1>Class 1</option>
                        <option value = 2>Class 2</option>
                        <option value = 3>Class 3</option>
                        <option value = 4>Class 4</option>
                        <option value = 5>Class 5</option>
                        <option value = 6>Class 6</option>
                        <option value = 7>Class 7</option>
                        <option value = 8>Class 8</option>
                        <option value = 9>Class 9</option>
                        <option value = 10>Class 10</option>
                        <option value = 11>Class 11</option>
                        <option value = 12>Class 12</option>
                    </select>
                </div>

                <div>
                    <label>Previous School</label>
                    <input type="text" placeholder="Name of previous school" name ="previousSchool">
                </div>

                <div>
                    <label>Passed Class</label>
                    <input type="text" name="passedClass">
                </div>

                <div>
                    <label>Parent / Guardian Name</label>
                    <input type="text" name ="parent">
                </div>

                <div>
                    <label>Mobile Number *</label>
                    <input type="text" name="mobile" required>
                </div>

                <div>
                    <label>Email Address *</label>
                    <input type="email" name="email" required>
                </div>

                <div>
                    <label>Address</label>
                    <textarea placeholder="Permanent address" name= "address"></textarea>
                </div>
            </div>

            <div class="form-footer">
                <button class="btn" type="submit">Submit Application</button>
            </div>

            <div class="note">
                <strong>Note:</strong> Submission of this form does not guarantee admission.
                Selected students will be contacted for entrance examination and interview.
            </div>
        </form>
    </div>
</section>

<!-- Footer -->
<footer>
    <div class="footer-grid">
        <div>
            <h3>About School</h3>
            <p>
                St. George International School is committed to quality higher
                secondary education and holistic student development.
            </p>
        </div>
        <div>
            <h3 id = "quicklinks">Quick Links</h3>
            <a href="admission.html">Admission</a>
            <a href="${pageContext.request.contextPath}/notice">Notices</a>
        </div>
        <div>
            <h3>Contact</h3>
            <p>Kathmandu, Nepal</p>
            <p>Phone: +977-XXXXXXXX</p>
            <p>Email: info@school.edu.np</p>
        </div>
    </div>

    <div class="copyright">
        © 2026 St. George International School. All Rights Reserved.
    </div>
</footer>

</body>
</html>
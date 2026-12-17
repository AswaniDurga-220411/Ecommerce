
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    String contextPath = request.getContextPath();
    String error = (String) request.getAttribute("error");
    String success = request.getParameter("success");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Contact Us | FASHINE</title>

<link rel="stylesheet"
    href="<%= contextPath %>/assets/css/contact.css">
</head>

<body>

<header class="header">
    <div class="logo">FASHINE</div>

    <nav>
        <a href="<%= contextPath %>/home">Home</a>
        <a href="<%= contextPath %>/products">Shop</a>
        <a href="<%= contextPath %>/cart">Cart</a>
        <a href="<%= contextPath %>/profile">Profile</a>
    </nav>
</header>

<main class="contact-container">

    <section class="contact-heading">
        <h1>Contact Us</h1>
        <p>We would love to hear from you. Send us your questions or feedback.</p>
    </section>

    <div class="contact-content">

        <section class="contact-info">
            <h2>Get in Touch</h2>

            <p>
                Have questions about your order, products, or anything
                else? Our team is here to help.
            </p>

            <div class="info-item">
                <h3>Email</h3>
                <p>support@fashine.com</p>
            </div>

            <div class="info-item">
                <h3>Customer Support</h3>
                <p>We are happy to assist you with your shopping experience.</p>
            </div>

            <div class="info-item">
                <h3>Working Hours</h3>
                <p>Monday - Saturday</p>
                <p>9:00 AM - 6:00 PM</p>
            </div>
        </section>

        <section class="contact-form-section">

            <h2>Send Us a Message</h2>

            <% if ("1".equals(success)) { %>
                <div class="success-message">
                    Your message has been sent successfully!
                </div>
            <% } %>

            <% if (error != null) { %>
                <div class="error-message">
                    <%= error %>
                </div>
            <% } %>

            <form action="<%= contextPath %>/contact" method="post">

                <label for="fullName">Full Name</label>
                <input type="text"
                    id="fullName"
                    name="fullName"
                    placeholder="Enter your full name"
                    required>

                <label for="email">Email Address</label>
                <input type="email"
                    id="email"
                    name="email"
                    placeholder="Enter your email"
                    required>

                <label for="subject">Subject</label>
                <input type="text"
                    id="subject"
                    name="subject"
                    placeholder="Enter subject"
                    required>

                <label for="message">Message</label>
                <textarea
                    id="message"
                    name="message"
                    rows="6"
                    placeholder="Write your message here..."
                    required></textarea>

                <button type="submit">Send Message</button>

            </form>

        </section>

    </div>

</main>

<footer class="footer">
    <p>&copy; 2026 FASHINE. All rights reserved.</p>
</footer>

</body>
</html>

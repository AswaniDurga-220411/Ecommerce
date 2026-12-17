
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Create Account | Fashine</title>

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/assets/css/register.css">
</head>

<body>

    <div class="register-container">

        <div class="register-left">

            <div class="brand">
                FASHINE<span>.</span>
            </div>

            <div class="welcome-content">
                <h1>Discover Your Style.</h1>

                <p>
                    Create your account and explore the latest
                    fashion collections, exclusive styles and
                    special offers.
                </p>
            </div>

            <div class="left-footer">
                YOUR STYLE, YOUR STORY.
            </div>

        </div>

        <div class="register-right">

            <div class="form-wrapper">

                <h2>Create Account</h2>

                <p class="subtitle">
                    Join Fashine and start your fashion journey.
                </p>

                <% if (request.getAttribute("errorMessage") != null) { %>

                    <div class="error-message">
                        <%= request.getAttribute("errorMessage") %>
                    </div>

                <% } %>

                <form action="<%= request.getContextPath() %>/register"
                      method="post">

                    <div class="form-group">

                        <label for="fullName">Full Name</label>

                        <input type="text"
                               id="fullName"
                               name="fullName"
                               placeholder="Enter your full name"
                               required>

                    </div>

                    <div class="form-group">

                        <label for="email">Email Address</label>

                        <input type="email"
                               id="email"
                               name="email"
                               placeholder="Enter your email"
                               required>

                    </div>

                    <div class="form-group">

                        <label for="phone">Phone Number</label>

                        <input type="tel"
                               id="phone"
                               name="phone"
                               placeholder="Enter your phone number"
                               pattern="[0-9]{10}"
                               maxlength="10"
                               required>

                    </div>

                    <div class="form-group">

                        <label for="password">Password</label>

                        <input type="password"
                               id="password"
                               name="password"
                               placeholder="Create a password"
                               minlength="8"
                               required>

                    </div>

                    <div class="form-group">

                        <label for="confirmPassword">
                            Confirm Password
                        </label>

                        <input type="password"
                               id="confirmPassword"
                               name="confirmPassword"
                               placeholder="Re-enter your password"
                               minlength="8"
                               required>

                    </div>

                    <button type="submit" class="register-btn">
                        Create Account
                    </button>

                </form>

                <p class="login-link">
                    Already have an account?
                    <a href="<%= request.getContextPath() %>/login">
                        Login
                    </a>
                </p>

                <a class="back-home"
                   href="<%= request.getContextPath() %>/home">
                    ← Back to Home
                </a>

            </div>

        </div>

    </div>

</body>
</html>
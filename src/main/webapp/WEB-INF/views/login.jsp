
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Login | Fashine</title>

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/assets/css/login.css">
</head>

<body>

    <div class="login-container">

        <!-- LEFT SECTION -->

        <div class="login-left">

            <div class="brand">
                FASHINE<span>.</span>
            </div>

            <div class="welcome-content">

                <h1>Welcome Back!</h1>

                <p>
                    Your favorite styles are waiting for you.
                    Login to explore the latest collections,
                    discover new trends and enjoy a personalized
                    shopping experience.
                </p>

            </div>

            <div class="left-footer">
                YOUR STYLE, YOUR STORY.
            </div>

        </div>


        <!-- RIGHT SECTION -->

        <div class="login-right">

            <div class="form-wrapper">

                <h2>Login to Your Account</h2>

                <p class="subtitle">
                    Enter your credentials to continue shopping.
                </p>


                <!-- SUCCESS MESSAGE -->

                <% if (request.getAttribute("successMessage") != null) { %>

                    <div class="success-message">
                        <%= request.getAttribute("successMessage") %>
                    </div>

                <% } %>


                <!-- ERROR MESSAGE -->

                <% if (request.getAttribute("errorMessage") != null) { %>

                    <div class="error-message">
                        <%= request.getAttribute("errorMessage") %>
                    </div>

                <% } %>


                <!-- LOGIN FORM -->

                <form action="<%= request.getContextPath() %>/login"
                      method="post">

                    <div class="form-group">

                        <label for="email">
                            Email Address
                        </label>

                        <input type="email"
                               id="email"
                               name="email"
                               placeholder="Enter your email"
                               autocomplete="email"
                               required>

                    </div>


                    <div class="form-group">

                        <label for="password">
                            Password
                        </label>

                        <input type="password"
                               id="password"
                               name="password"
                               placeholder="Enter your password"
                               autocomplete="current-password"
                               required>

                    </div>


                    <div class="forgot-password">

                        <a href="<%= request.getContextPath() %>/forgot-password">
                            Forgot Password?
                        </a>

                    </div>


                    <button type="submit" class="login-btn">
                        Login
                    </button>

                </form>


                <!-- REGISTER LINK -->

                <p class="register-link">

                    Don't have an account?

                    <a href="<%= request.getContextPath() %>/register">
                        Create Account
                    </a>

                </p>


                <!-- HOME LINK -->

                <a class="back-home"
                   href="<%= request.getContextPath() %>/home">

                    ← Back to Home

                </a>

            </div>

        </div>

    </div>

</body>
</html>

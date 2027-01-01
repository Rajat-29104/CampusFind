
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*,com.lostfound.model.*" %>

<%!
String esc(String s) {
    if (s == null) return "";
    return s.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
}
%>

<%
String mode = (String) request.getAttribute("mode");

if (mode == null) {
    response.sendRedirect(request.getContextPath() + "/portal");
    return;
}

User user = (User) session.getAttribute("user");
List<Item> items = (List<Item>) request.getAttribute("items");
Item item = (Item) request.getAttribute("item");
String ctx = request.getContextPath();

boolean isAdmin = user != null
        && "ADMIN".equalsIgnoreCase(user.getRole());
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Campus Lost &amp; Found</title>
    <link rel="stylesheet" href="<%=ctx%>/style.css">
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f4f7fb;
            color: #172033;
        }
        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: 16px;
            flex-wrap: wrap;
            padding: 18px 6%;
            background: #14213d;
            color: white;
        }
        .brand {
            color: white;
            font-size: 20px;
            font-weight: bold;
            text-decoration: none;
        }
        nav { display: flex; gap: 14px; flex-wrap: wrap; }
        nav a { color: white; text-decoration: none; }
        nav a:hover { text-decoration: underline; }
        .container { max-width: 1150px; margin: 30px auto; padding: 0 18px; }
        .hero, .form-card, .card {
            background: white;
            padding: 24px;
            border-radius: 14px;
            box-shadow: 0 4px 18px rgba(20,33,61,.07);
            margin-bottom: 22px;
        }
        .hero { background: #e8efff; }
        .hero h1 { font-size: 36px; margin: 10px 0; }
        .eyebrow { color: #3559a8; font-weight: bold; letter-spacing: 2px; }
        h2 { margin-top: 26px; }
        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
        }
        .card { margin: 0; overflow-wrap: anywhere; }
        .photo, .detail-photo {
            width: 100%;
            max-height: 260px;
            object-fit: cover;
            border-radius: 10px;
        }
        .detail-photo { max-width: 520px; }
        .placeholder {
            background: #edf0f5;
            color: #687386;
            padding: 35px 12px;
            text-align: center;
            border-radius: 10px;
        }
        .badge {
            display: inline-block;
            margin-top: 12px;
            padding: 5px 10px;
            border-radius: 20px;
            background: #e3eaff;
            color: #234a9b;
            font-size: 12px;
            font-weight: bold;
        }
        label { display: block; margin-top: 16px; font-weight: bold; }
        input, select, textarea {
            width: 100%;
            padding: 11px;
            margin-top: 7px;
            border: 1px solid #cbd3e0;
            border-radius: 8px;
            font: inherit;
            background: white;
        }
        textarea { resize: vertical; }
        .button, button {
            display: inline-block;
            border: 0;
            border-radius: 8px;
            padding: 11px 17px;
            margin-top: 16px;
            background: #2457c5;
            color: white;
            cursor: pointer;
            text-decoration: none;
            font-weight: bold;
        }
        .button:hover, button:hover { background: #173f96; }
        .muted { color: #687386; }
        .error {
            padding: 12px;
            border-radius: 8px;
            background: #ffe8e8;
            color: #a21d1d;
        }
        .success {
            padding: 12px;
            border-radius: 8px;
            background: #e4f8e9;
            color: #176534;
        }
        footer {
            text-align: center;
            padding: 24px;
            color: #687386;
        }
        .search {
            display: grid;
            grid-template-columns: 1fr 180px auto;
            gap: 10px;
            align-items: end;
            margin-bottom: 22px;
        }
        .search button { margin-top: 7px; }
        @media (max-width: 600px) {
            .hero h1 { font-size: 28px; }
            .search { grid-template-columns: 1fr; }
            header { align-items: flex-start; }
        }
    </style>
</head>

<body>

<header>
    <a class="brand" href="<%=ctx%>/portal">Campus Lost &amp; Found</a>

    <nav>
        <a href="<%=ctx%>/portal">Home</a>

        <% if (user != null) { %>
            <% if (isAdmin) { %>
                <a href="<%=ctx%>/portal?action=admin">Admin Dashboard</a>
                <a href="<%=ctx%>/portal?action=adminReport">Report Item</a>
            <% } else { %>
                <a href="<%=ctx%>/portal?action=report">Report Item</a>
                <a href="<%=ctx%>/portal?action=mine">My Reports</a>
            <% } %>
            <a href="<%=ctx%>/portal?action=logout">Logout</a>
        <% } else { %>
            <a href="<%=ctx%>/portal?action=login">Login</a>
            <a href="<%=ctx%>/portal?action=register">Register</a>
        <% } %>
    </nav>
</header>

<main class="container">

    <% if (request.getAttribute("error") != null) { %>
        <p class="error"><%=esc((String) request.getAttribute("error"))%></p>
    <% } %>

    <% if ("1".equals(request.getParameter("registered"))) { %>
        <p class="success">Registration successful! Please log in.</p>
    <% } %>

    <% if ("home".equals(mode)) { %>

        <section class="hero">
            <p class="eyebrow">CAMPUS COMMUNITY</p>
            <h1>Lost something?<br>Find it here.</h1>
            <p>Report lost belongings and help return found items.</p>

            <% if (user != null) { %>
                <a class="button"
                   href="<%=ctx%>/portal?action=<%=isAdmin ? "adminReport" : "report"%>">
                    + Report an Item
                </a>
            <% } else { %>
                <a class="button" href="<%=ctx%>/portal?action=register">
                    Join the Portal
                </a>
            <% } %>
        </section>

        <h2>Recent Reports</h2>

        <form class="search" action="<%=ctx%>/portal" method="get">
            <input name="keyword" placeholder="Search items or descriptions">

            <select name="type">
                <option value="ALL">All Items</option>
                <option value="LOST">Lost</option>
                <option value="FOUND">Found</option>
            </select>

            <button type="submit">Search</button>
        </form>

        <section class="grid">
            <% if (items == null || items.isEmpty()) { %>
                <p>No reports yet. Be the first to report an item!</p>
            <% } else {
                for (Item i : items) { %>
                    <article class="card">
                        <% if (i.getPhoto() != null
                                && !i.getPhoto().trim().isEmpty()) { %>
                            <img class="photo"
                                 src="<%=ctx%>/<%=esc(i.getPhoto())%>"
                                 alt="Item photo">
                        <% } else { %>
                            <div class="placeholder">No photo available</div>
                        <% } %>

                        <span class="badge"><%=esc(i.getItemType())%></span>
                        <h3><%=esc(i.getItemName())%></h3>
                        <p><%=esc(i.getDescription())%></p>
                        <p class="muted">
                            <%=esc(i.getLocation())%> · <%=i.getItemDate()%>
                        </p>
                        <p class="muted">Status: <%=esc(i.getStatus())%></p>

                        <a href="<%=ctx%>/portal?action=details&id=<%=i.getItemId()%>">
                            View Details →
                        </a>
                    </article>
            <%  }
               } %>
        </section>

    <% } else if ("login".equals(mode) || "register".equals(mode)) { %>

        <section class="form-card">
            <h2>
                <%= "register".equals(mode)
                        ? "Create Account"
                        : "Login to Campus Lost & Found" %>
            </h2>

            <form action="<%=ctx%>/portal" method="post">
                <input type="hidden" name="action"
                       value="<%= "register".equals(mode) ? "register" : "login" %>">

                <% if ("register".equals(mode)) { %>
                    <label for="name">Full Name</label>
                    <input id="name" name="name" required maxlength="100"
                           placeholder="Enter your full name">

                    <label for="registerRole">Register As</label>
                    <select id="registerRole" name="role" required
                            onchange="toggleAdminCode()">
                        <option value="STUDENT">Student</option>
                        <option value="ADMIN">Administrator</option>
                    </select>

                    <div id="adminCodeBox" style="display:none">
                        <label for="adminCode">Admin Authorization Code</label>
                        <input id="adminCode" name="adminCode"
                               type="password"
                               autocomplete="off"
                               placeholder="Enter the Admin authorization code">
                        <p class="muted">
                            Admin registration requires authorization.
                        </p>
                    </div>
                <% } %>

                <label for="email">Email</label>
                <input id="email" type="email" name="email" required
                       placeholder="Enter your email">

                <label for="password">Password</label>
                <input id="password" type="password" name="password"
                       required minlength="6"
                       placeholder="At least 6 characters">

                <% if ("login".equals(mode)) { %>
                    <label for="loginRole">Login As</label>
                    <select id="loginRole" name="role" required>
                        <option value="STUDENT">Student</option>
                        <option value="ADMIN">Administrator</option>
                    </select>
                <% } %>

                <button type="submit">
                    <%= "register".equals(mode) ? "Create Account" : "Login" %>
                </button>
            </form>

            <% if ("register".equals(mode)) { %>
                <p>Already registered?
                    <a href="<%=ctx%>/portal?action=login">Login here</a>
                </p>
            <% } else { %>
                <p>New user?
                    <a href="<%=ctx%>/portal?action=register">Register here</a>
                </p>
            <% } %>
        </section>

        <script>
            function toggleAdminCode() {
                var role = document.getElementById("registerRole");
                var box = document.getElementById("adminCodeBox");
                var code = document.getElementById("adminCode");

                if (role && box && code) {
                    var adminSelected = role.value === "ADMIN";
                    box.style.display = adminSelected ? "block" : "none";
                    code.required = adminSelected;
                }
            }
        </script>

    <% } else if ("report".equals(mode)
              || "adminReport".equals(mode)) { %>

        <section class="form-card">
            <h2>
                <%= "adminReport".equals(mode)
                        ? "Admin Item Report"
                        : "Report a Lost or Found Item" %>
            </h2>

            <% if (user == null) { %>
                <p>Please <a href="<%=ctx%>/portal?action=login">log in</a> first.</p>
            <% } else { %>

                <form action="<%=ctx%>/portal" method="post"
                      enctype="multipart/form-data">

                    <input type="hidden" name="action"
                           value="<%= "adminReport".equals(mode)
                                    ? "adminReport" : "report" %>">

                    <label for="itemName">Item Name</label>
                    <input id="itemName" name="itemName" required maxlength="150"
                           placeholder="e.g. Black wallet">

                    <label for="itemType">Report Type</label>
                    <select id="itemType" name="itemType" required>
                        <option value="LOST">Lost</option>
                        <option value="FOUND">Found</option>
                    </select>

                    <label for="description">Description</label>
                    <textarea id="description" name="description"
                              required rows="4"
                              placeholder="Describe the item"></textarea>

                    <label for="location">Location</label>
                    <input id="location" name="location" required maxlength="200"
                           placeholder="Where was it lost or found?">

                    <label for="itemDate">Date</label>
                    <input id="itemDate" type="date" name="itemDate" required>

                    <label for="photoFile">Upload Item Photo (optional)</label>
                    <input id="photoFile" type="file" name="photoFile"
                           accept="image/jpeg,image/png,image/gif,image/webp">

                    <p class="muted">
                        Supported formats: JPG, PNG, GIF, WEBP. Maximum 5 MB.
                    </p>

                    <button type="submit">Submit Report</button>
                </form>

            <% } %>
        </section>

    <% } else if ("details".equals(mode) && item != null) { %>

        <section class="form-card">
            <span class="badge"><%=esc(item.getItemType())%></span>
            <h2><%=esc(item.getItemName())%></h2>

            <% if (item.getPhoto() != null
                    && !item.getPhoto().trim().isEmpty()) { %>
                <img class="detail-photo"
                     src="<%=ctx%>/<%=esc(item.getPhoto())%>"
                     alt="Item photo">
            <% } else { %>
                <div class="placeholder">No photo available</div>
            <% } %>

            <p><strong>Description:</strong> <%=esc(item.getDescription())%></p>
            <p><strong>Location:</strong> <%=esc(item.getLocation())%></p>
            <p><strong>Date:</strong> <%=item.getItemDate()%></p>
            <p><strong>Reported by:</strong> <%=esc(item.getOwnerName())%></p>
            <p><strong>Status:</strong> <%=esc(item.getStatus())%></p>

            <% if (item.getResponse() != null
                    && !item.getResponse().trim().isEmpty()) { %>
                <h3>Response</h3>
                <p><%=esc(item.getResponse())%></p>
            <% } %>

            <% if (user != null && "OPEN".equals(item.getStatus())
                    && (isAdmin || user.getUserId() != item.getUserId())) { %>
                <form action="<%=ctx%>/portal" method="post">
                    <input type="hidden" name="action" value="respond">
                    <input type="hidden" name="itemId"
                           value="<%=item.getItemId()%>">

                    <label for="response">Response</label>
                    <textarea id="response" name="response"
                              required rows="3"
                              placeholder="Share useful information"></textarea>

                    <button type="submit">Send Response</button>
                </form>
            <% } %>

            <% if (user != null && "OPEN".equals(item.getStatus())
                    && (isAdmin || user.getUserId() == item.getUserId())) { %>
                <form action="<%=ctx%>/portal" method="post">
                    <input type="hidden" name="action" value="returned">
                    <input type="hidden" name="itemId"
                           value="<%=item.getItemId()%>">
                    <button type="submit">Mark as Returned</button>
                </form>
            <% } %>

            <p><a href="<%=ctx%>/portal">← Back to Home</a></p>
        </section>

    <% } else if ("admin".equals(mode)) { %>

        <section class="hero">
            <p class="eyebrow">ADMINISTRATION</p>
            <h1>Admin Dashboard</h1>
            <p>Review all campus lost-and-found reports and manage their status.</p>
            <a class="button" href="<%=ctx%>/portal?action=adminReport">
                + Report an Item
            </a>
        </section>

        <h2>All Item Reports</h2>

        <section class="grid">
            <% if (items == null || items.isEmpty()) { %>
                <p>No item reports have been submitted yet.</p>
            <% } else {
                for (Item i : items) { %>
                    <article class="card">
                        <% if (i.getPhoto() != null
                                && !i.getPhoto().trim().isEmpty()) { %>
                            <img class="photo"
                                 src="<%=ctx%>/<%=esc(i.getPhoto())%>"
                                 alt="Item photo">
                        <% } else { %>
                            <div class="placeholder">No photo available</div>
                        <% } %>

                        <span class="badge"><%=esc(i.getItemType())%></span>
                        <h3><%=esc(i.getItemName())%></h3>
                        <p><%=esc(i.getDescription())%></p>
                        <p class="muted">Location: <%=esc(i.getLocation())%></p>
                        <p class="muted">Date: <%=i.getItemDate()%></p>
                        <p class="muted">Reported by: <%=esc(i.getOwnerName())%></p>
                        <p><strong>Status:</strong> <%=esc(i.getStatus())%></p>

                        <a href="<%=ctx%>/portal?action=details&id=<%=i.getItemId()%>">
                            View Details →
                        </a>

                        <form action="<%=ctx%>/portal" method="post">
                            <input type="hidden" name="itemId"
                                   value="<%=i.getItemId()%>">

                            <input type="hidden" name="action"
                                   value="<%= "RETURNED".equalsIgnoreCase(i.getStatus())
                                            ? "reopen" : "returned" %>">

                            <button type="submit">
                                <%= "RETURNED".equalsIgnoreCase(i.getStatus())
                                        ? "Reopen Report" : "Mark as Returned" %>
                            </button>
                        </form>
                    </article>
            <%  }
               } %>
        </section>

    <% } else if ("mine".equals(mode)) { %>

        <h2>My Reports</h2>

        <section class="grid">
            <% if (items == null || items.isEmpty()) { %>
                <p>You have not submitted any reports yet.</p>
            <% } else {
                for (Item i : items) { %>
                    <article class="card">
                        <% if (i.getPhoto() != null
                                && !i.getPhoto().trim().isEmpty()) { %>
                            <img class="photo"
                                 src="<%=ctx%>/<%=esc(i.getPhoto())%>"
                                 alt="Item photo">
                        <% } else { %>
                            <div class="placeholder">No photo</div>
                        <% } %>

                        <span class="badge"><%=esc(i.getItemType())%></span>
                        <h3><%=esc(i.getItemName())%></h3>
                        <p><%=esc(i.getDescription())%></p>
                        <p>Status: <%=esc(i.getStatus())%></p>

                        <a href="<%=ctx%>/portal?action=details&id=<%=i.getItemId()%>">
                            View Details →
                        </a>
                    </article>
            <%  }
               } %>
        </section>

    <% } %>

</main>

<footer>Campus Lost &amp; Found · Student Mini Project</footer>

</body>
</html>

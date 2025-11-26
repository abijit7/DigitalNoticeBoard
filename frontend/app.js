const API_URL = "http://localhost:8080/api";

async function register() {
    const email = document.getElementById("reg-email").value;
    const pass = document.getElementById("reg-pass").value;

    const res = await fetch(`${API_URL}/register`, {
        method: "POST", headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email: email, password: pass })
    });

    if(res.ok) { 
        alert("Success! Redirecting to Login..."); 
        window.location.href="index.html"; 
    }
    else alert("Email already exists.");
}

async function login(isAdminLogin = false) {
    const email = document.getElementById("login-email").value;
    const pass = document.getElementById("login-pass").value;

    const res = await fetch(`${API_URL}/login`, {
        method: "POST", headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email: email, password: pass })
    });

    if(res.ok) {
        const user = await res.json();
        localStorage.setItem("user", JSON.stringify(user));

        if(isAdminLogin && user.role === 'ADMIN') window.location.href = "admin_dashboard.html";
        else if(!isAdminLogin && user.role === 'USER') window.location.href = "dashboard.html";
        else alert("Role Mismatch!");
    } else {
        alert("Invalid Credentials");
    }
}

async function loadNotices(category = "All", isAdmin = false) {
    const res = await fetch(`${API_URL}/notices/${category}`);
    const data = await res.json();
    const container = document.getElementById("notice-container");
    container.innerHTML = "";

    data.forEach(n => {
        let btn = "";
if(isAdmin){
    btn = `
        <button class='btn btn-primary btn-sm mt-2 me-2' onclick='openEditModal(${n.id}, \`${n.title}\`, \`${n.content}\`, \`${n.category}\`)'>Edit</button>
        <button class='btn btn-danger btn-sm mt-2' onclick='deleteNotice(${n.id})'>Delete</button>
    `;
}

        const html = `
        <div class="col-md-4 mb-3">
            <div class="card shadow-sm border-start border-primary border-5">
                <div class="card-body">
                    <span class="badge bg-secondary float-end">${n.category}</span>
                    <h5 class="card-title text-primary">${n.title}</h5>
                    <h6 class="card-subtitle mb-2 text-muted small">${n.postedDate}</h6>
                    <p class="card-text">${n.content}</p>
                    ${btn}
                </div>
            </div>
        </div>`;
        container.innerHTML += html;
    });
}
function openUserDashboard() {
    const user = JSON.parse(localStorage.getItem("user"));

    if (user && user.role === "ADMIN") {
       
        window.open("dashboard.html", "_blank");
    } else {
        alert("Only admins can view the user dashboard.");
    }
}


async function postNotice() {
    const title = document.getElementById("n-title").value;
    const content = document.getElementById("n-content").value;
    const cat = document.getElementById("n-cat").value;
    await fetch(`${API_URL}/notices`, {
        method: "POST", headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ title, content, category: cat })
    });
    alert("Notice Posted"); loadNotices('All', true);
}

async function deleteNotice(id) {
    if(confirm("Delete this?")) {
        await fetch(`${API_URL}/notices/${id}`, { method: "DELETE" });
        loadNotices('All', true);
    }
}
function openEditModal(id, title, content, category) {
    document.getElementById("edit-id").value = id;
    document.getElementById("edit-title").value = title;
    document.getElementById("edit-content").value = content;
    document.getElementById("edit-cat").value = category;

    const modal = new bootstrap.Modal(document.getElementById("editModal"));
    modal.show();
}
function filterUserCategory(category) {
    document.getElementById("userCategoryDropdown").textContent = "Category: " + category;
      loadNotices(category, false);
}

async function updateNotice() {
    const id = document.getElementById("edit-id").value;
    const title = document.getElementById("edit-title").value;
    const content = document.getElementById("edit-content").value;
    const category = document.getElementById("edit-cat").value;

    const res = await fetch(`${API_URL}/notices/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ title, content, category })
    });

    if(res.ok){
        alert("Notice Updated!");
        loadNotices("All", true);

        // Close modal after update
        const modal = bootstrap.Modal.getInstance(document.getElementById("editModal"));
        modal.hide();
    } else {
        alert("Update failed!");
    }
    console.log("UPDATE FUNCTION CALLED");
}
function logout() {
    localStorage.removeItem("user");

    const guestUser = { role: "USER" };
    localStorage.setItem("user", JSON.stringify(guestUser));

    window.location.href = "dashboard.html";
}


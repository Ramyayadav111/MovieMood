// Small helper functions shared by every page.
// We use sessionStorage to remember the user between pages (cleared when the tab closes).

// Send form data to the Java backend and get JSON back
async function postForm(url, data) {
  const response = await fetch(url, {
    method: "POST",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: new URLSearchParams(data)
  });
  const json = await response.json();
  if (!response.ok) throw new Error(json.message || "Something went wrong");
  return json;
}

// Send the user back to login if they haven't logged in
function requireLogin() {
  if (!sessionStorage.getItem("name")) {
    window.location.href = "index.html";
  }
}

// Show "Hi, Name" in the top bar
function showUser() {
  const el = document.getElementById("user");
  if (el) el.textContent = "Hi, " + sessionStorage.getItem("name") + " 👋";
}

function logout() {
  sessionStorage.clear();
  window.location.href = "index.html";
}

// Prevent HTML injection when showing text from the server
function escapeHtml(text) {
  const div = document.createElement("div");
  div.textContent = String(text);
  return div.innerHTML;
}

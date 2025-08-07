function generatePassword() {
    const length = document.getElementById('length').value;
    const upper = document.getElementById('upper').checked;
    const lower = document.getElementById('lower').checked;
    const numbers = document.getElementById('numbers').checked;
    const symbols = document.getElementById('symbols').checked;

    fetch(`/api/password/generate?length=${length}&upper=${upper}&lower=${lower}&numbers=${numbers}&symbols=${symbols}`)
        .then(res => res.text())
        .then(password => {
            document.getElementById('password').textContent = password;
            evaluateStrength(password);
            loadHistory(); //refresh history
        });
}

function copyPassword() {
    const password = document.getElementById('password').textContent;
    navigator.clipboard.writeText(password).then(() => {
        alert('Password copied to clipboard!');
    });
}

function loadHistory(){
    fetch('/api/password/history')
        .then(res => res.json())
        .then(history => {
                          const historyList = document.getElementById('history');
                          historyList.innerHTML = "";
                          history.forEach(pwd => {
                              const list = document.createElement("list");
                              lsit.textContent = pwd;
                              historyList.appendChild(list);
                          });
        });
}
window.onload = () => {
    updateLiveStrength();
    loadHistory();
}

// Evaluate password strength based on actual password
function evaluateStrength(password) {
    const bar = document.getElementById('strength-bar');
    const label = document.getElementById('strength-label');

    let score = 0;
    if (password.length >= 8) score++;
    if (/[A-Z]/.test(password)) score++;
    if (/[a-z]/.test(password)) score++;
    if (/[0-9]/.test(password)) score++;
    if (/[^A-Za-z0-9]/.test(password)) score++;

    updateStrengthUI(score);
}

// Predict strength live based on options
function updateLiveStrength() {
    const length = document.getElementById('length').value;
    const upper = document.getElementById('upper').checked;
    const lower = document.getElementById('lower').checked;
    const numbers = document.getElementById('numbers').checked;
    const symbols = document.getElementById('symbols').checked;

    let score = 0;
    if (length >= 8) score++;
    if (upper) score++;
    if (lower) score++;
    if (numbers) score++;
    if (symbols) score++;

    updateStrengthUI(score);
}

// Update the strength bar & label
function updateStrengthUI(score) {
    const bar = document.getElementById('strength-bar');
    const label = document.getElementById('strength-label');

    let strength = "";
    let color = "";
    let width = (score / 5) * 100;

    if (score <= 2) {
        strength = "Weak";
        color = "red";
    } else if (score === 3 || score === 4) {
        strength = "Medium";
        color = "orange";
    } else {
        strength = "Strong";
        color = "green";
    }

    bar.style.width = width + "%";
    bar.style.backgroundColor = color;
    label.textContent = "Strength: " + strength;
}

//download password as a .txt file
function downloadPassword() {
    const password = document.getElementById('password').textContent;
    if (!password) {
        alert("Generate a password first!");
        return;
    }

    // Create a Blob with the password content
    const blob = new Blob([password], { type: "text/plain" });
    const url = URL.createObjectURL(blob);

    // Create a temporary link and trigger download
    const a = document.createElement("a");
    a.href = url;
    a.download = "password.txt";
    document.body.appendChild(a);
    a.click();

    // Cleanup
    document.body.removeChild(a);
    URL.revokeObjectURL(url);
}


// Initialize strength meter on page load
window.onload = updateLiveStrength;

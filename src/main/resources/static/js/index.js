document.addEventListener("DOMContentLoaded", () => {
    console.log("Script loaded");

    let currentTheme = getTheme();

    // Apply current theme
    document.querySelector("html").classList.add(currentTheme);

    const changeThemeButton = document.querySelector('#change_theme_button');
    if (!changeThemeButton) {
        console.warn("Theme toggle button not found.");
        return;
    }

    // Set initial text on button
    changeThemeButton.querySelector('span').textContent = 
        currentTheme === "light" ? "Dark" : "Light";

    // Add click listener
    changeThemeButton.addEventListener("click", () => {
        console.log("Theme toggle clicked");

        const oldTheme = currentTheme;
        currentTheme = (currentTheme === "dark") ? "light" : "dark";

        // Update theme
        setTheme(currentTheme);
        document.querySelector("html").classList.remove(oldTheme);
        document.querySelector("html").classList.add(currentTheme);

        // Update button label
        changeThemeButton.querySelector('span').textContent = 
            currentTheme === "light" ? "Dark" : "Light";
    });
});

// Save theme
function setTheme(theme) {
    localStorage.setItem("theme", theme);
}

// Load theme
function getTheme() {
    let theme = localStorage.getItem("theme");
    return theme ? theme : "light";
}

const buttons = document.querySelectorAll(".careers-button");
const descriptions = document.querySelectorAll(".careers-description");
const display = document.getElementById("jobDisplay");

buttons.forEach((btn, index) => {
    btn.addEventListener("click", () => {
        display.innerHTML = descriptions[index].innerHTML;
    });
});
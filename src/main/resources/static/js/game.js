(() => {
    const timeDisplay = document.getElementById("time");
    const answerInput = document.getElementById("answer");
    const timeoutForm = document.getElementById("timeoutForm");
    const hintButton = document.getElementById("hintButton");
    const hintModal = document.getElementById("hintModal");
    const closeHint = document.getElementById("closeHint");

    if (hintButton && hintModal) {
        hintButton.addEventListener("click", () => {
            hintModal.classList.add("show");
        });

        if (closeHint) {
            closeHint.addEventListener("click", () => {
                hintModal.classList.remove("show");
            });
        }

        hintModal.addEventListener("click", event => {
            if (event.target === hintModal) {
                hintModal.classList.remove("show");
            }
        });
    }

    if (timeDisplay && timeoutForm && answerInput) {
        let remaining = 15;

        const timer = window.setInterval(() => {
            remaining -= 1;
            timeDisplay.textContent = remaining;

            if (remaining <= 0) {
                window.clearInterval(timer);
                answerInput.disabled = true;
                timeoutForm.submit();
            }
        }, 1000);
    }
})();
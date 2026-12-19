// 1. Przechwyć event kliknięcia myszą na całym elemencie body
document.body.addEventListener("click", function(e) {
    // 2. Wypisz cały obiekt event w konsoli
    console.log(e);

    // 3. Wypisz koordynaty punktu kliknięcia
    console.log("Koordynaty kliknięcia: X =", e.clientX, "Y =", e.clientY);

    // 4. Sprawdź, czy kliknięcie było na elemencie typu text input
    if (e.target.type === "text") {
        // Wypisz wartość tego pola tekstowego
        console.log("Wartość pola tekstowego:", e.target.value);
    }
});


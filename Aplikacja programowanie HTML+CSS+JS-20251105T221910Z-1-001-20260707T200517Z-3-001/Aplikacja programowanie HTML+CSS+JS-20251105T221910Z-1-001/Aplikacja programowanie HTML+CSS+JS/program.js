// Pobranie wartości od użytkownika
const input = prompt("Podaj numer dnia tygodnia (1-7):");

// Sprawdzenie poprawności wejścia
if (input === null || input.trim() === "" || isNaN(input)) {
    alert("Nieprawidłowe wejście. Podaj liczbę od 1 do 7.");
} else {
    const dayNumber = parseInt(input);

    // Instrukcja switch do przypisania nazw dnia tygodnia
    switch (dayNumber) {
        case 1:
            alert("Poniedziałek");
            console.log("Poniedziałek");
            break;
        case 2:
            alert("Wtorek");
            console.log("Wtorek");
            break;
        case 3:
            alert("Środa");
            console.log("Środa");
            break;
        case 4:
            alert("Czwartek");
            console.log("Czwartek");
            break;
        case 5:
            alert("Piątek");
            console.log("Piątek");
            break;
        case 6:
            alert("Sobota");
            console.log("Sobota");
            break;
        case 7:
            alert("Niedziela");
            console.log("Niedziela");
            break;
        default:
            alert("Nieprawidłowy numer dnia. Podaj liczbę od 1 do 7.");
            console.log("Nieprawidłowy numer dnia.");
    }
}


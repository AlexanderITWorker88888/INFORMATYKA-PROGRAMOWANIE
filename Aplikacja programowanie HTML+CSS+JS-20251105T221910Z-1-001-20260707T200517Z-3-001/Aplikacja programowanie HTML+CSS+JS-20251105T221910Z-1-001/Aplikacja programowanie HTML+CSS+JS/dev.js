for (let number = 2; number <= 50; number++) {
    let isPrime = true;

    for (let i = 2; i < number; i++) {
        switch (number % i) {
            case 0:
                isPrime = false; // liczba nie jest pierwsza
                break; // przerwij sprawdzanie dzielników
            default:
                continue; // przejdź do kolejnej iteracji pętli
        }
        if (!isPrime) break; // dodatkowe przerwanie, by skrócić sprawdzanie
    }

    if (isPrime) {
        console.log(number); // wypisz liczbę pierwszą
    }
}


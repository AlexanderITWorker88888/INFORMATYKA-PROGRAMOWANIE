function groupEvenOdd(numbers) {
    return {
      even: numbers.filter(num => num % 2 === 0), // Filtrujemy liczby parzyste
      odd: numbers.filter(num => num % 2 !== 0)  // Filtrujemy liczby nieparzyste
    };
}

  // Przykład użycia:
const numbers = [1, 2, 3, 4, 5, 6, 7, 8];
const result = groupEvenOdd(numbers);
console.log(result);
  // Wynik: { even: [ 2, 4, 6, 8 ], odd: [ 1, 3, 5, 7 ] }
function removeDuplicates(arr) {
    // Korzystamy z Set, który automatycznie eliminuje duplikaty
    return [...new Set(arr)];
}

  // Przykład użycia:
const arrayWithDuplicates = [1, 2, 2, 3, 4, 4, 5, 6, 6];
const uniqueArray = removeDuplicates(arrayWithDuplicates);
console.log(uniqueArray);
  // Wynik: [1, 2, 3, 4, 5, 6]


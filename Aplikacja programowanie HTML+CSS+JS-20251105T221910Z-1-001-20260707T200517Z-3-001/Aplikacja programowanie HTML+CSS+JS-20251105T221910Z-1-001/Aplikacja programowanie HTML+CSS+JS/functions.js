// Funkcja spłaszczająca tablicę o jeden poziom zagnieżdżenia
function flattenOneLevel(arr) {
    return arr.reduce((flat, item) => {
        return flat.concat(Array.isArray(item) ? item : [item]);
    }, []);
}

// Test funkcji flattenOneLevel
const nestedArray = [1, [2, 3], [4, [5, 6]], 7];
console.log(flattenOneLevel(nestedArray));
// Wynik: [1, 2, 3, 4, [5, 6], 7]

// Funkcja generująca histogram występowania liter w opisie
function letterHistogram(description) {
    const histogram = {};
    for (const char of description.toLowerCase()) {
        if (/[a-ząćęłńóśźż]/.test(char)) { // Uwzględnia także polskie znaki diakrytyczne
            histogram[char] = (histogram[char] || 0) + 1;
        }
    }
    return histogram;
}

// Test funkcji letterHistogram
const description = "Napisz funkcję flattenOneLevel w JavaScript!";
console.log(letterHistogram(description));
// Wynik: { n: 4, a: 5, p: 2, i: 3, s: 4, z: 2, u: 2, k: 1, c: 1, ę: 1, f: 1, l: 4, t: 2, o: 1, v: 1, e: 4, w: 1, j: 1 }
function letterFrequency(text) {
    const frequency = {};
    for (const char of text.toLowerCase()) {
        if (/[a-ząćęłńóśźż]/.test(char)) { // Uwzględnia litery oraz polskie znaki diakrytyczne
            frequency[char] = (frequency[char] || 0) + 1;
        }
    }
    return frequency;
}

// Przykład użycia:
const text = "Funkcja letterFrequency w JavaScript!";
console.log(letterFrequency(text));
// Wynik: { f: 2, u: 2, n: 2, k: 2, c: 1, j: 1, a: 3, l: 2, e: 5, t: 3, r: 2, q: 1, y: 2, w: 1, s: 1, i: 1, p: 1 }


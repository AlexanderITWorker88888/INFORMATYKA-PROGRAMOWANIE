// Zmienna imię (string)
let name = "Aleksander";

// Zmienna wiek (number)
let age = 30;

// Zmienna czy posiadasz prawo jazdy (boolean)
let hasDrivingLicense = true;

// Lista ulubionych języków programowania (array)
let favouriteLanguages = ["JavaScript", "Python", "C++"];

// Obiekt person, który zawiera imię, wiek i ulubione języki
let person = {
    name: "Aleksander",
    age: 30,
    favouriteLanguages: ["JavaScript", "Python", "C++"]
};

// Zmienna middleName (undefined)
let middleName;

// Zmienna luckyNumber (null)
let luckyNumber = null;

// Wypisanie wszystkich danych do konsoli
console.log("Name:", name);
console.log("Age:", age);
console.log("Has Driving License:", hasDrivingLicense);
console.log("Favourite Languages:", favouriteLanguages);
console.log("Person Object:", person);
console.log("Middle Name:", middleName);
console.log("Lucky Number:", luckyNumber);

// Sprawdzenie typów każdej zmiennej
console.log("Type of name:", typeof name);
console.log("Type of age:", typeof age);
console.log("Type of hasDrivingLicense:", typeof hasDrivingLicense);
console.log("Type of favouriteLanguages:", typeof favouriteLanguages);
console.log("Type of person:", typeof person);
console.log("Type of middleName:", typeof middleName);
console.log("Type of luckyNumber:", typeof luckyNumber);

// Zmiana wartości zmiennej age i ponowne wypisanie
age = 31;
console.log("Updated Age:", age);

// Dodanie nowego języka do tablicy favouriteLanguages
favouriteLanguages.push("Ruby");
console.log("Updated Favourite Languages:", favouriteLanguages);


class Article {
    constructor(title, content, author, publishedDate) {
    this.title = title;
    this.content = content;
    this.author = author;
    this.publishedDate = new Date(publishedDate);
    }

    getSummary() {
    return this.content.length > 100
        ? this.content.substring(0, 100) + "…"
        : this.content;
    }

    isRecent() {
    const now = new Date();
      const sevenDaysAgo = now.getTime() - 7 * 24 * 60 * 60 * 1000; // 7 dni w milisekundach
    return this.publishedDate.getTime() >= sevenDaysAgo;
    }
}

  // Tworzenie instancji klasy Article
const articles = [
    new Article(
    "Jak dbać o zdrowie psychiczne",
    "Zdrowie psychiczne jest równie ważne jak zdrowie fizyczne. Możemy o nie dbać poprzez medytację, rozmowy z bliskimi i regularne spacery.",
    "Anna Kowalska",
    "2025-04-20"
    ),
    new Article(
    "Nowinki technologiczne 2025",
    "Technologia rozwija się w zawrotnym tempie. Sztuczna inteligencja i rzeczywistość rozszerzona są teraz dostępne w każdej sferze życia.",
    "Jan Nowak",
    "2025-04-10"
    ),
    new Article(
    "Poradnik ogrodnika: wiosenne sadzenie",
    "Wiosną możemy zacząć od sadzenia cebulek tulipanów, krokusów czy żonkili. Przygotowanie gleby to kluczowy etap.",
    "Ewa Zielińska",
    "2025-04-22"
    ),
];

  // Wyświetlanie artykułów
articles.forEach(article => {
    console.log(`Tytuł: ${article.title}`);
    console.log(`Autor: ${article.author}`);
    console.log(`Czy jest świeży: ${article.isRecent()}`);
    console.log(`Skrócony opis: ${article.getSummary()}`);
    console.log("----------------------");
});


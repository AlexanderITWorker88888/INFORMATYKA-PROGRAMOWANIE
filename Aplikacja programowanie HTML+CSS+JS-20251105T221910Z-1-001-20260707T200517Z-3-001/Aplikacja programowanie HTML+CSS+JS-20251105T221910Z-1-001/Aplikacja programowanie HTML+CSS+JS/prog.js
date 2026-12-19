class Article {
    constructor(title, content, author, publishedDate) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.publishedDate = new Date(publishedDate);
    }

    getSummary() {
        return this.content.length > 100
            ? this.content.slice(0, 100) + "…"
            : this.content;
    }

    isRecent() {
        const now = new Date();
        const sevenDays = 7 * 24 * 60 * 60 * 1000; // 7 dni w milisekundach
        return now - this.publishedDate <= sevenDays;
    }
}

// Tworzenie trzech artykułów
const article1 = new Article(
    "Sztuczna inteligencja w 2025",
    "Rok 2025 przynosi wielki rozwój w dziedzinie AI, zmieniając sposób, w jaki pracujemy i żyjemy. Wprowadzenie Copilota... (kontynuacja tekstu)",
    "Aleksander Nowak",
    "2025-04-19"
);

const article2 = new Article(
    "Ciekawe miejsca w Polsce",
    "Polska to kraj pełen wspaniałych miejsc do odkrycia, od malowniczych gór po piękne wybrzeże Bałtyku. Każdy znajdzie tu coś dla siebie...",
    "Ewa Kowalska",
    "2025-04-10"
);

const article3 = new Article(
    "Nowoczesne technologie w domu",
    "Dzięki nowoczesnym technologiom nasze domy stają się bardziej komfortowe i inteligentne. Systemy automatyzacji... (kontynuacja tekstu)",
    "Jan Wiśniewski",
    "2025-04-21"
);

// Tablica z artykułami
const articles = [article1, article2, article3];

// Wypisanie w pętli
articles.forEach(article => {
    console.log(`Tytuł: ${article.title}`);
    console.log(`Autor: ${article.author}`);
    console.log(`Czy jest świeży: ${article.isRecent()}`);
    console.log(`Skrócony opis: ${article.getSummary()}`);
    console.log("---------------");
});



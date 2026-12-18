package com.example.afcattracker;

public final class Topics {
    private Topics() {}
    public static final String[][] SUBJECTS = {
        {"English",
            "Comprehension", "Grammar and error detection", "Sentence completion",
            "Synonyms and antonyms", "Cloze test", "Idioms and phrases", "Analogy",
            "Sentence rearrangement", "One-word substitution", "Homonyms"},
        {"General Awareness",
            "History", "Geography", "Sports", "Organisations", "Art and culture",
            "Personalities", "Environment", "Polity", "Economy", "Basic science",
            "Science and technology", "Current affairs", "Defence"},
        {"Numerical Ability",
            "Decimals", "Time and work", "Average and percentage", "Profit and loss",
            "Ratio and proportion", "SI and CI", "Time and distance",
            "Races, trains and boats", "Area and perimeter", "Probability",
            "Number system and series", "Mixture and allegation",
            "Square and cube roots", "HCF and LCM", "Mensuration",
            "Heights and distance", "Statistics", "Exponents and powers"},
        {"Reasoning",
            "Analogy and classification", "Coding-decoding", "Blood relations",
            "Direction and distance", "Ranking", "Series", "Venn diagrams",
            "Syllogism", "Figure series", "Mirror and water images",
            "Paper folding and cutting", "Embedded figures", "Pattern completion"}
    };
    public static int totalTopics() {
        int total = 0;
        for (String[] subject : SUBJECTS) total += subject.length - 1;
        return total;
    }
}

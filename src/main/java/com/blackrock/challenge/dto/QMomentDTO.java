package com.blackrock.challenge.dto;

public record QMomentDTO(
    String title,
    String description,
    String category,
    String suitableFor
) {
    public static QMomentDTOBuilder builder() {
        return new QMomentDTOBuilder();
    }

    public static class QMomentDTOBuilder {
        private String title;
        private String description;
        private String category;
        private String suitableFor;

        public QMomentDTOBuilder title(String title) { this.title = title; return this; }
        public QMomentDTOBuilder description(String description) { this.description = description; return this; }
        public QMomentDTOBuilder category(String category) { this.category = category; return this; }
        public QMomentDTOBuilder suitableFor(String suitableFor) { this.suitableFor = suitableFor; return this; }

        public QMomentDTO build() {
            return new QMomentDTO(title, description, category, suitableFor);
        }
    }
}

package com.blackrock.challenge.dto;

public record PMomentDTO(
    String title,
    String description,
    String category,
    String suitableFor
) {
    public static PMomentDTOBuilder builder() {
        return new PMomentDTOBuilder();
    }

    public static class PMomentDTOBuilder {
        private String title;
        private String description;
        private String category;
        private String suitableFor;

        public PMomentDTOBuilder title(String title) { this.title = title; return this; }
        public PMomentDTOBuilder description(String description) { this.description = description; return this; }
        public PMomentDTOBuilder category(String category) { this.category = category; return this; }
        public PMomentDTOBuilder suitableFor(String suitableFor) { this.suitableFor = suitableFor; return this; }

        public PMomentDTO build() {
            return new PMomentDTO(title, description, category, suitableFor);
        }
    }
}

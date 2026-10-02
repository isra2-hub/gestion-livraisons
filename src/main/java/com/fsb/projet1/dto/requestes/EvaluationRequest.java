package com.fsb.projet1.dto.requestes;

public class EvaluationRequest {

        private int note;
        private String commentaire;

        public int getNote() {
            return note;
        }

        public void setNote(int note) {
            this.note = note;
        }

        public String getCommentaire() {
            return commentaire;
        }

        public void setCommentaire(String commentaire) {
            this.commentaire = commentaire;
        }
}
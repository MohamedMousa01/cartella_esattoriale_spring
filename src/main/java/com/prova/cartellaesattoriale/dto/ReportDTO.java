package com.prova.cartellaesattoriale.dto;


import java.math.BigDecimal;

    public class ReportDTO {
        private BigDecimal totaleImportoCartelle;
        private BigDecimal totaleConclusoEPagato;
        private BigDecimal totaleInContenzioso;

        public ReportDTO(BigDecimal totaleImportoCartelle, BigDecimal totaleConclusoEPagato, BigDecimal totaleInContenzioso) {
            // Gestiamo eventuali null che il database restituisce se non ci sono record
            this.totaleImportoCartelle = totaleImportoCartelle != null ? totaleImportoCartelle : BigDecimal.ZERO;
            this.totaleConclusoEPagato = totaleConclusoEPagato != null ? totaleConclusoEPagato : BigDecimal.ZERO;
            this.totaleInContenzioso = totaleInContenzioso != null ? totaleInContenzioso : BigDecimal.ZERO;
        }

        public BigDecimal getTotaleImportoCartelle() {
            return totaleImportoCartelle;
        }

        public void setTotaleImportoCartelle(BigDecimal totaleImportoCartelle) {
            this.totaleImportoCartelle = totaleImportoCartelle;
        }

        public BigDecimal getTotaleConclusoEPagato() {
            return totaleConclusoEPagato;
        }

        public void setTotaleConclusoEPagato(BigDecimal totaleConclusoEPagato) {
            this.totaleConclusoEPagato = totaleConclusoEPagato;
        }

        public BigDecimal getTotaleInContenzioso() {
            return totaleInContenzioso;
        }

        public void setTotaleInContenzioso(BigDecimal totaleInContenzioso) {
            this.totaleInContenzioso = totaleInContenzioso;
        }

}

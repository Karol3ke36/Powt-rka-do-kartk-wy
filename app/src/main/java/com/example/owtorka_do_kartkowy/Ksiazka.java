package com.example.owtorka_do_kartkowy;

public class Ksiazka {
    private String tytul, autor, rodzaj;
    private float cena;
    private int promocja;

    public Ksiazka(String tytul, String rodzaj, float cena, int promocja, String autor) {
        this.tytul = tytul;
        this.rodzaj = rodzaj;
        this.cena = cena;
        this.promocja = promocja;
        this.autor = autor;
    }

    public String getTytul() {
        return tytul;
    }

    public void setTytul(String tytul) {
        this.tytul = tytul;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getRodzaj() {
        return rodzaj;
    }

    public void setRodzaj(String rodzaj) {
        this.rodzaj = rodzaj;
    }

    public float getCena() {
        return cena;
    }

    public void setCena(float cena) {
        this.cena = cena;
    }

    public int getPromocja() {
        return promocja;
    }

    public void setPromocja(int promocja) {
        this.promocja = promocja;
    }

    @Override
    public String toString() {
        return "Ksiazka{" +
                "tytul='" + tytul + '\'' +
                ", autor='" + autor + '\'' +
                ", rodzaj='" + rodzaj + '\'' +
                ", cena=" + cena +
                ", promocja=" + promocja +
                '}';
    }
}

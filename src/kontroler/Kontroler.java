/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import baza.DBBroker;
import java.util.ArrayList;
import java.util.List;
import model.Autor;
import model.Knjiga;
import model.Zanr;

/**
 *
 * @author Korisnik
 */
public class Kontroler {
    private List<Knjiga> listaKnjiga;
    private List<Autor> listaAutora;
    private DBBroker dbb;
    
    private static Kontroler instance;
    public static Kontroler getInstance(){
        if(instance==null){
            instance=new Kontroler();
        }
        return instance;
    }

    private Kontroler() {
        dbb=new DBBroker();
       /* Autor autor1=new Autor("Ivo", "Andric", 1892, "Biografija Ive Andrica");
        Autor autor2=new Autor("Danilo", "Kis", 1935, "Biografija Danila Kisa");
        Autor autor3=new Autor("Mesa", "Selimovic", 1910, "Biografija Mese Selimovica"); 
        
        Knjiga knjiga1=new Knjiga("Na Drini cuprija", autor1, "1234567890", 1945, Zanr.ROMAN);
        Knjiga knjiga2=new Knjiga("Basta,pepeo", autor2, "0978654321", 1982, Zanr.ISTORIJSKI);
        Knjiga knjiga3=new Knjiga("Tvrdjava", autor3, "11234565790", 1970, Zanr.POEZIJA);
        
        
        listaKnjiga=new ArrayList<>();
        listaAutora=new ArrayList<>();
        
        listaKnjiga.add(knjiga1);
        listaKnjiga.add(knjiga2);
        listaKnjiga.add(knjiga3);
        
        listaAutora.add(autor1);
        listaAutora.add(autor2);
        listaAutora.add(autor3);*/
    }

    public List<Knjiga> getListaKnjiga() {
        return listaKnjiga;
    }

    public void setListaKnjiga(List<Knjiga> listaKnjiga) {
        this.listaKnjiga = listaKnjiga;
    }

    public List<Autor> getListaAutora() {
        return listaAutora;
    }

    public void setListaAutora(List<Autor> listaAutora) {
        this.listaAutora = listaAutora;
    }

    public void obrisiKnjigu(int id) {
        dbb.obrisiKnjigu(id);
        
        
        
    }

    public void dodajKnjigu(Knjiga novaKnjiga) {
        dbb.dodajKnjigu(novaKnjiga);
        
        
        
        //listaKnjiga.add(novaKnjiga);
        //System.out.println("Knjiga je dodata");
        //System.out.println(listaKnjiga);
        
    }

    public List<Knjiga> ucitajKnjigeizBaze() {
        return dbb.vratiListuKnjiga();
    }

    public List<Autor> ucitajListuAutoraIzBaze() {
        return dbb.vratiListuAutoraIzBaze();
    }

    public void azurirajKnjigu(Knjiga knjigaZaIzmenu) {
        dbb.azurirajKnjigu(knjigaZaIzmenu);
        
    }

  
    
    
}

package com.sismos.sismos.service;
import com.sismos.sismos.entity.EventoSismico;
import com.sismos.sismos.repository.EventoSismicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Comparator;

@Service
public class GestorRegResEventoSismico {

    private ArrayList<EventoSismico> eventos;
    private ArrayList<EventoSismico> eventosAutoDetectados;

    // Repositorio para acceder a la base de datos
    @Autowired
    private EventoSismicoRepository eventoRepo;


    //Constructor
    public GestorRegResEventoSismico() {
        this.eventos = new ArrayList<>();
        this.eventosAutoDetectados = new ArrayList<>();
    }


    // Carga todos los eventos desde la base de datos al inicio de la sesión
    public void cargarEventosDesdeDB() {
        eventos = new ArrayList<>(eventoRepo.findAll());
    }


    public ArrayList<EventoSismico> opcRegResultadoRevisionManual(){
       return buscarEventosSismicosAutoDetectados();
    }

    public ArrayList<EventoSismico> buscarEventosSismicosAutoDetectados(){
        for (EventoSismico evento : eventos){
            if (evento.esAutoDetectado() && evento.esPendienteDeRevision()){
                evento.getDatosPrincipales();
                eventosAutoDetectados.add(evento);
            }
        }
        ordenarEventosSismicos();
        return eventosAutoDetectados;
    }

    public void ordenarEventosSismicos(){
        eventosAutoDetectados.sort(Comparator.comparing(EventoSismico::getFechaOcurrencia));
    }

}
























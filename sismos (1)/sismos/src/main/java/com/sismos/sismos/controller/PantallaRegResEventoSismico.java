package com.sismos.sismos.controller;
import com.sismos.sismos.entity.EventoSismico;
import com.sismos.sismos.service.GestorRegResEventoSismico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;

@Controller
public class PantallaRegResEventoSismico {

    @Autowired
    private GestorRegResEventoSismico gestorRegResEventoSismico;

    public PantallaRegResEventoSismico(GestorRegResEventoSismico gestorRegResEventoSismico) {
        this.gestorRegResEventoSismico = gestorRegResEventoSismico;
    }

    public void opcRegResultadoRevisionManual(){
        abrirVentana();
        gestorRegResEventoSismico.opcRegResultadoRevisionManual();
    }

    public String abrirVentana(){
        return "eventosAutoDetectados";
    }

    @GetMapping("/eventosAutoDetectados")
    public String mostrarEventosSismicosParaSeleccion(Model model) {
        gestorRegResEventoSismico.cargarEventosDesdeDB();
        ArrayList<EventoSismico> eventos = gestorRegResEventoSismico.opcRegResultadoRevisionManual();
        model.addAttribute("eventos", eventos);
        return abrirVentana(); // nombre de tu .html
    }
}

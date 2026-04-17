/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Controllers;


import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Repository.UsuarioRepository;
import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Repository.EventoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ConsultasController {

    private final UsuarioRepository usuarioRepository;
    private final EventoRepository eventoRepository;

    public ConsultasController(UsuarioRepository usuarioRepository, EventoRepository eventoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.eventoRepository = eventoRepository;
    }

    @GetMapping("/consultas")
    public String consultas(Model model) {
        model.addAttribute("usuariosActivos", usuarioRepository.findAll());
        model.addAttribute("eventosProximos", eventoRepository.findAll());
        return "consultas"; // busca consultas.html en templates
    }
}

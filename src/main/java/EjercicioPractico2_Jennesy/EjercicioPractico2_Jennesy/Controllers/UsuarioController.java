/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Controllers;

import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Domain.Usuario;
import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Repository.UsuarioRepository;
import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EmailService emailService;

    // Listar usuarios
    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "usuarios"; // Thymeleaf template: usuarios.html
    }

    // Mostrar formulario de nuevo usuario
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario_form"; // Thymeleaf template: usuario_form.html
    }

    // Guardar usuario
    @PostMapping
    public String guardarUsuario(@ModelAttribute Usuario usuario) {
        usuarioRepository.save(usuario);

        // Enviar correo de bienvenida usando el método correcto
        emailService.enviarCorreoBienvenida(usuario.getEmail(), usuario.getNombre());

        return "redirect:/usuarios";
    }

    // Eliminar usuario
    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
        return "redirect:/usuarios";
    }
}

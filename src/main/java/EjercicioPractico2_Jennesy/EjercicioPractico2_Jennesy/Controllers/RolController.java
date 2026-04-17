/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Controllers;



import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Domain.Rol;
import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Repository.RolRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")
public class RolController {

    private final RolRepository rolRepository;

    public RolController(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    // Listar roles
    @GetMapping
    public String listarRoles(Model model) {
        model.addAttribute("roles", rolRepository.findAll());
        return "roles";
    }

    // Formulario nuevo rol
    @GetMapping("/nuevo")
    public String nuevoRol(Model model) {
        model.addAttribute("rol", new Rol());
        return "rol_form";
    }

    // Guardar rol
    @PostMapping("/guardar")
    public String guardarRol(@ModelAttribute Rol rol) {
        rolRepository.save(rol);
        return "redirect:/roles";
    }

    // Editar rol
    @GetMapping("/editar/{id}")
    public String editarRol(@PathVariable Long id, Model model) {
        Rol rol = rolRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
        model.addAttribute("rol", rol);
        return "rol_form";
    }

    // Eliminar rol
    @GetMapping("/eliminar/{id}")
    public String eliminarRol(@PathVariable Long id) {
        rolRepository.deleteById(id);
        return "redirect:/roles";
    }
}

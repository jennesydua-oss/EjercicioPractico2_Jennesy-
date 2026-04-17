/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Repository;


import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import EjercicioPractico2_Jennesy.EjercicioPractico2_Jennesy.Domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}



package com.itsqmet.controlador;

import com.itsqmet.modelo.Paciente;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/historiaClinica")
public class PacienteController {

    // Leer pacientes (lista)
    @GetMapping
    public String listaPacientes() {
        return "pages/listaPacientes";
    }

    // Formulario de registro
    @GetMapping("/registro")
    public String formularioPaciente(Model model) {
        Paciente paciente = new Paciente();
        model.addAttribute("historiaClinica", paciente);
        return "pages/pacienteForms";
    }

    // Guardar paciente
    @PostMapping("/enviar")
    public String guardarPaciente(@Valid @ModelAttribute("historiaClinica") Paciente paciente,
                                  BindingResult bindingResult,
                                  Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("errores", bindingResult.getAllErrors());
            return "pages/pacienteForms";
        } else {
            model.addAttribute("historiaClinica", paciente);
            return "pages/listaPacientes";
        }
    }

}

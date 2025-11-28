package com.sistrans.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sistrans.dto.*;
import com.sistrans.entity.SolicitudServicio;
import com.sistrans.entity.Servicio;
import com.sistrans.service.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Map;

@Controller
public class WebController {

    @Autowired
    private CiudadService ciudadService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private VehiculoService vehiculoService;

    @Autowired
    private DisponibilidadService disponibilidadService;

    @Autowired
    private PuntoTrayectoService puntoTrayectoService;

    @Autowired
    private ServicioService servicioService;

    @Autowired
    private ResenaService resenaService;

    @Autowired
    private ReporteService reporteService;

    // ============== PÁGINAS PRINCIPALES ==============

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/rf")
    public String requisitos() {
        return "rf/index";
    }

    @GetMapping("/rfc")
    public String consultas() {
        return "rfc/index";
    }

    // ============== RF1 - USUARIO DE SERVICIOS ==============

    @GetMapping("/rf/usuario-servicio")
    public String usuarioServicioForm(Model model) {
        model.addAttribute("usuario", new UsuarioServicioDTO());
        return "rf/usuario-servicio";
    }

    @PostMapping("/rf/usuario-servicio")
    public String usuarioServicioSubmit(@ModelAttribute UsuarioServicioDTO usuario,
            @RequestParam(value = "numeroTarjeta", required = false) String numeroTarjeta,
            @RequestParam(value = "nombreTarjeta", required = false) String nombreTarjeta,
            @RequestParam(value = "fechaVencimiento", required = false) String fechaVencimiento,
            @RequestParam(value = "codigoSeguridad", required = false) String codigoSeguridad,
            RedirectAttributes redirectAttributes) {
        try {
            if (numeroTarjeta != null && !numeroTarjeta.isBlank()) {
                TarjetaCreditoDTO tarjeta = new TarjetaCreditoDTO();
                tarjeta.setNumero(numeroTarjeta);
                tarjeta.setNombreTarjeta(nombreTarjeta);
                if (fechaVencimiento != null && !fechaVencimiento.isBlank()) {
                    tarjeta.setFechaVencimiento(java.time.LocalDate.parse(fechaVencimiento));
                }
                tarjeta.setCodigoSeguridad(codigoSeguridad);
                usuario.setTarjetaCredito(tarjeta);
            }

            usuarioService.crearUsuarioServicio(usuario);
            redirectAttributes.addFlashAttribute("success",
                    "Usuario de servicios registrado exitosamente: " + usuario.getNombre());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al registrar usuario: " + e.getMessage());
        }
        return "redirect:/rf/usuario-servicio";
    }

    // ============== RF2 - USUARIO CONDUCTOR ==============

    @GetMapping("/rf/usuario-conductor")
    public String usuarioConductorForm(Model model) {
        model.addAttribute("usuario", new UsuarioConductorDTO());
        return "rf/usuario-conductor";
    }

    @PostMapping("/rf/usuario-conductor")
    public String usuarioConductorSubmit(@ModelAttribute UsuarioConductorDTO usuario,
            RedirectAttributes redirectAttributes) {
        try {
            usuarioService.crearUsuarioConductor(usuario);
            redirectAttributes.addFlashAttribute("success",
                    "Usuario conductor registrado exitosamente: " + usuario.getNombre());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al registrar conductor: " + e.getMessage());
        }
        return "redirect:/rf/usuario-conductor";
    }

    // ============== RF3 - REGISTRAR VEHÍCULO ==============

    @GetMapping("/rf/vehiculo")
    public String vehiculoForm(Model model) {
        model.addAttribute("vehiculo", new VehiculoDTO());
        return "rf/vehiculo";
    }

    @PostMapping("/rf/vehiculo")
    public String vehiculoSubmit(@ModelAttribute VehiculoDTO vehiculo,
            RedirectAttributes redirectAttributes) {
        try {
            vehiculoService.crearVehiculo(vehiculo);
            redirectAttributes.addFlashAttribute("success", "Vehículo registrado exitosamente: " + vehiculo.getPlaca());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al registrar vehículo: " + e.getMessage());
        }
        return "redirect:/rf/vehiculo";
    }

    // ============== RF4 - RF7 - DISPONIBILIDAD ==============

    @GetMapping("/rf/disponibilidad")
    public String disponibilidadForm(Model model) {
        model.addAttribute("disponibilidad", new DisponibilidadDTO());
        return "rf/disponibilidad";
    }

    @PostMapping("/rf/disponibilidad")
    public String disponibilidadSubmit(@ModelAttribute DisponibilidadDTO disponibilidad,
            RedirectAttributes redirectAttributes) {
        try {
            Long id = disponibilidadService.crearDisponibilidad(disponibilidad);
            redirectAttributes.addFlashAttribute("success", "Disponibilidad registrada exitosamente con ID: " + id);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al registrar disponibilidad: " + e.getMessage());
        }
        return "redirect:/rf/disponibilidad";
    }

    @GetMapping("/rf/disponibilidad/modificar")
    public String disponibilidadModificarForm(Model model) {
        model.addAttribute("disponibilidad", new DisponibilidadDTO());
        return "rf/disponibilidad-modificar";
    }

    @PostMapping("/rf/disponibilidad/modificar")
    public String disponibilidadModificarSubmit(@ModelAttribute DisponibilidadDTO disponibilidad,
            RedirectAttributes redirectAttributes) {
        try {
            disponibilidadService.modificarDisponibilidad(disponibilidad);
            redirectAttributes.addFlashAttribute("success", "Disponibilidad modificada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al modificar disponibilidad: " + e.getMessage());
        }
        return "redirect:/rf/disponibilidad/modificar";
    }

    // ============== SOLICITAR SERVICIO ==============

    @GetMapping("/rf/servicio")
    public String servicioForm(Model model) {
        model.addAttribute("solicitud", new SolicitudServicio());
        return "rf/servicio";
    }

    @PostMapping("/rf/servicio")
    public String servicioSubmit(@ModelAttribute SolicitudServicio solicitud,
            RedirectAttributes redirectAttributes) {
        try {
            var servicio = servicioService.crearServicio(solicitud);
            redirectAttributes.addFlashAttribute("success", "Servicio creado exitosamente con ID: " + servicio.getId());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear servicio: " + e.getMessage());
        }
        return "redirect:/rf/servicio";
    }

    // ============== REGISTRAR VIAJE (FINALIZAR) ==============

    @GetMapping("/rf/servicio/finalizar")
    public String servicioFinalizarForm(Model model) {
        return "rf/servicio-finalizar";
    }

    @PostMapping("/rf/servicio/finalizar")
    public String servicioFinalizarSubmit(@RequestParam("idServicio") Long idServicio,
            RedirectAttributes redirectAttributes) {
        try {
            Servicio servicio = servicioService.finalizarServicio(idServicio);
            redirectAttributes.addFlashAttribute("success",
                    String.format("Servicio finalizado. Distancia: %s, Costo: $%.2f",
                            servicio.getDistancia(), servicio.getCostoTotal()));
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al finalizar servicio: " + e.getMessage());
        }
        return "redirect:/rf/servicio/finalizar";
    }

    // ============== RFC1 - HISTORIAL DE SERVICIOS ==============

    @GetMapping("/rfc/historial")
    public String historialForm(Model model) {
        return "rfc/historial";
    }

    @PostMapping("/rfc/historial")
    public String historialSubmit(@RequestParam("cedula") String cedula,
            @RequestParam("limite") Integer limite,
            Model model) {
        try {
            var historial = reporteService.rfc1(cedula, limite);
            model.addAttribute("historial", historial);
            model.addAttribute("cedula", cedula);
            model.addAttribute("success", true);
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener historial: " + e.getMessage());
        }
        return "rfc/historial";
    }

    // ============== RFC2 - TOP 20 CONDUCTORES ==============

    @GetMapping("/rfc/top-conductores")
    public String topConductores(Model model) {
        try {
            var topConductores = reporteService.rfc2(20);
            model.addAttribute("conductores", topConductores);
            model.addAttribute("success", true);
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener datos: " + e.getMessage());
        }
        return "rfc/top-conductores";
    }

    // ============== RFC3 - USO DEL SERVICIO POR CIUDAD ==============

    @GetMapping("/rfc/uso-servicio")
    public String usoServicioForm(Model model) {
        return "rfc/uso-servicio";
    }

    @PostMapping("/rfc/uso-servicio")
    public String usoServicioSubmit(@RequestParam("desde") String desde,
            @RequestParam("hasta") String hasta,
            @RequestParam(value = "ciudad", required = false) String ciudad,
            Model model) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
            LocalDateTime desdeDate = LocalDateTime.parse(desde, formatter);
            LocalDateTime hastaDate = LocalDateTime.parse(hasta, formatter);

            var usoServicio = reporteService.rfc4(desdeDate, hastaDate, ciudad);
            model.addAttribute("usoServicio", usoServicio);
            model.addAttribute("desde", desde);
            model.addAttribute("hasta", hasta);
            model.addAttribute("ciudad", ciudad);
            model.addAttribute("success", true);
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener estadísticas: " + e.getMessage());
        }
        return "rfc/uso-servicio";
    }
}
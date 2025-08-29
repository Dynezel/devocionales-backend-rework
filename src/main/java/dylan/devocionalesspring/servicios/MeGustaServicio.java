package dylan.devocionalesspring.servicios;

import dylan.devocionalesspring.dto.MeGustaDTO;
import dylan.devocionalesspring.dto.MeGustaResponse;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.MeGusta;
import dylan.devocionalesspring.entidades.Notificacion;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.repositorios.DevocionalRepositorio;
import dylan.devocionalesspring.repositorios.MeGustaRepositorio;
import dylan.devocionalesspring.repositorios.NotificacionRepositorio;
import dylan.devocionalesspring.repositorios.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MeGustaServicio {

    @Autowired
    private NotificacionServicio notificacionServicio;

    @Autowired
    private MeGustaRepositorio meGustaRepositorio;

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private NotificacionRepositorio notificacionRepositorio;

    @Autowired
    private DevocionalRepositorio devocionalRepositorio;


    public MeGustaResponse toggleMeGusta(Long devocionalId, Authentication auth) {
        Usuario usuario = usuarioRepositorio.buscarPorEmail(auth.getName());
        Devocional devocional = devocionalRepositorio.findById(devocionalId)
                .orElseThrow(() -> new RuntimeException("Devocional no encontrado"));

        Optional<MeGusta> existente = meGustaRepositorio.findByUsuarioAndDevocional(usuario, devocional);
        boolean meGustaAhora;

        if (existente.isPresent()) {
            meGustaRepositorio.delete(existente.get());
            meGustaAhora = false;
        } else {
            MeGusta nuevo = new MeGusta();
            nuevo.setUsuario(usuario);
            nuevo.setDevocional(devocional);
            meGustaRepositorio.save(nuevo);
            meGustaAhora = true;
        }

        // Contar likes directamente desde la base de datos
        long total = meGustaRepositorio.countByDevocionalId(devocionalId);
        return new MeGustaResponse(meGustaAhora, total);
    }
    public long contarMeGustas(Long devocionalId) {
        return meGustaRepositorio.countByDevocionalId(devocionalId);
    }

    public List<MeGusta> obtenerMeGustasPorDevocional(Devocional devocional) {
        return meGustaRepositorio.findByDevocional(devocional);
    }
    public List<MeGusta> obtenerMeGustasPorUsuario(Usuario usuario) {
        return meGustaRepositorio.findByUsuario(usuario);
    }
}

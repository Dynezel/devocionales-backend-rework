package dylan.devocionalesspring.controladores;

import dylan.devocionalesspring.dto.MeGustaDTO;
import dylan.devocionalesspring.dto.MeGustaResponse;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.excepciones.UsuarioNoEncontradoExcepcion;
import dylan.devocionalesspring.servicios.DevocionalServicio;
import dylan.devocionalesspring.servicios.MeGustaServicio;
import dylan.devocionalesspring.servicios.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/devocionales")
public class MeGustaControlador {

    @Autowired
    private MeGustaServicio meGustaServicio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    @Autowired
    private DevocionalServicio devocionalServicio;
    @PostMapping("/{devocionalId}")
    public ResponseEntity<MeGustaResponse> toggleMeGusta(
            @PathVariable Long devocionalId,
            Authentication authentication
    ) throws Exception {
        MeGustaResponse response = meGustaServicio.toggleMeGusta(devocionalId, authentication);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{devocionalId}/megusta")
    public List<MeGustaDTO> obtenerMeGustasPorDevocional(@PathVariable Long devocionalId) {
        Devocional devocional = devocionalServicio.obtenerPorId(devocionalId);
        return meGustaServicio.obtenerMeGustasPorDevocional(devocional)
                .stream()
                .map(mg -> new MeGustaDTO(mg.getId(), mg.getUsuario(), mg.getDevocional()))
                .toList();
    }

    @GetMapping("/usuarios/{usuarioId}/megusta")
    public List<MeGustaDTO> obtenerMeGustasPorUsuario(@PathVariable Long usuarioId)
            throws UsuarioNoEncontradoExcepcion {
        Usuario usuario = usuarioServicio.obtenerUsuarioPorId(usuarioId);
        return meGustaServicio.obtenerMeGustasPorUsuario(usuario)
                .stream()
                .map(mg -> new MeGustaDTO(mg.getId(), mg.getUsuario(), mg.getDevocional()))
                .toList();
    }
}

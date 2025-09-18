package br.pucrs.constrsw.demoestudante.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

// import br.pucrs.constrsw.demoentidades.dto.EstudanteDTO;

@RestController
@RequestMapping("/estudantes")
@RequiredArgsConstructor
@Tag(name = "Estudantes", description = "Operações relacionadas a estudantes")
public class EstudanteController {

    private ArrayList<EstudanteDTO> estudantes = new ArrayList<>();

    // Exemplo de endpoint GET
    @SuppressWarnings("unchecked")
    @Operation(operationId = "listarEstudantes", 
               summary = "Lista de estudantes", 
               description = "Busca lista de todos os estudantes.", 
               tags = {}, 
               responses = {@ApiResponse(responseCode = "200", description = "", 
                                         content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Object.class))}
                                        ),
                            }
            )
    @GetMapping
    public List<EstudanteDTO> listarEstudantes() {
        return (ArrayList<EstudanteDTO>) estudantes.clone();
    }

     /**
     * POST /estudantes : Cadatra Estudante
     * Cadastra um estudante no sistema.
     *
     * @return  (status code 200)
     *         or  (status code 500)
     */
    @Operation(
        operationId = "criarEstudante",
        summary = "Cadatra Estudante",
        description = "Cadastra um estudante no sistema.",
        tags = {  },
        responses = {
            @ApiResponse(responseCode = "200", description = "", content = {
                @Content(mediaType = "application/json", schema = @Schema(implementation = EstudanteDTO.class))
            }),
            @ApiResponse(responseCode = "500", description = "")
        }
    )
    @PostMapping
    public String criarEstudante() {
        return "Estudante criado";
    }
}

package com.essencials.CadastroDeDobradores.UI;

import com.essencials.CadastroDeDobradores.Dobradores.DobradorDTO;
import com.essencials.CadastroDeDobradores.Dobradores.DobradorService;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dobrador/ui")
public class DobradorControllerUI {

    private final DobradorService dobradorService;

    public DobradorControllerUI(DobradorService dobradorService) {
        this.dobradorService = dobradorService;
    }

    @GetMapping("/listar")
    public String listarNinjas(Model model){

        List<DobradorDTO> dobradores = dobradorService.listarDobradores();
        model.addAttribute("dobradores", dobradores);
        return "ListarDobradores";
    }

    @GetMapping("/delete/{id}")
    public String deletarDobrador(@PathVariable Long id){
        dobradorService.deletaDobradorPorId(id);
        return "redirect:/dobrador/ui/listar";
    }

    @GetMapping("/listar/{id}") // colocar / atrás
    public String listarDobrador(@PathVariable Long id, Model model){
        DobradorDTO dobradorDTO = dobradorService.listarDobradorPorId(id);
        model.addAttribute("dobrador", dobradorDTO);
        return "DetalharDobrador";
    }

    @PostMapping("/cadastrar")
    public String cadastrarDobrador(@ModelAttribute DobradorDTO dobradorDTO, Model model){
        dobradorService.criarDobrador(dobradorDTO);
        model.addAttribute(dobradorDTO);
        return "redirect:/dobrador/ui/listar";
    }

    @GetMapping("/cadastrar") // colocar / atrás
    public String cadastrarDobrador(Model model){
        model.addAttribute("dobrador", new DobradorDTO());
        return "CadastrarDobrador";
    }


    @GetMapping("/atualizar/{id}")
    public String atualizarDobrador(@PathVariable Long id, Model model) {
        DobradorDTO dobradorDTO = dobradorService.listarDobradorPorId(id);
        model.addAttribute("dobrador", dobradorDTO);
        return "AtualizarDobrador";
    }

    @PostMapping("/atualizar/{id}") // TODO: analisar futuramnete
    public String atualizarDobrador(Model model, @ModelAttribute DobradorDTO dobradorDTO,@PathVariable Long id){
        dobradorService.atualizarDobradorPorId(dobradorDTO, id);
        model.addAttribute("dobrador", dobradorDTO);
        return "redirect:/dobrador/ui/listar";
    }

//    @GetMapping("alterar/{id}")
//    public String atualizarDobradorPorId(@PathVariable Long id, DobradorDTO dobradorDTO, Model model){
//        dobradorService.atualizarDobradorPorId(dobradorDTO, id);
//        model.addAttribute(dobradorDTO);
//        model.addAttribute(id);
//        return "redirect:/dobrador/ui/listar";
//    }
}

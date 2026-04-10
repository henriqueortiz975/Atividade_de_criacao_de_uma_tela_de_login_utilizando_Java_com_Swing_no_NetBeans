package DAO;

import DTO.UsuarioDTO;

public class ValidarUsuario {
    public String Validacao(UsuarioDTO usuario){
        String nome = "admin";
        String senha = "1234";
        
        if(usuario.getNome() == nome || usuario.getSenha() == senha){
            return "Login realizado com sucesso!";
        }else{
            return "Usuário ou senha incorretos!";
        }
    }
}

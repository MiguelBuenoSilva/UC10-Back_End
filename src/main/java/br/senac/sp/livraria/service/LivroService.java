package br.senac.sp.livraria.service;

import br.senac.sp.livraria.dto.request.LivroRequestDTO;
import br.senac.sp.livraria.dto.response.LivroResponseDTO;
import br.senac.sp.livraria.model.Livro;
import br.senac.sp.livraria.repository.LivroRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class LivroService {

    private LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {

        this.livroRepository = livroRepository;
    }

    //Metodo para cadastrar livro
//    public Livro salvar(Livro livro) {
//
//        return livroRepository.save(livro);
//    }
    public LivroResponseDTO salvar(LivroRequestDTO livroRequestDTO) {

        Livro livro = new Livro();


        try {
            BeanUtils.copyProperties(livroRequestDTO, livro);

        } catch (Exception e) {
            System.out.println("erro");
            e.printStackTrace();
        }

        Livro livroNovo = livroRepository.save(livro);

        //Obter a editora

        //Atribuir a editora ao novo livro
        return new LivroResponseDTO(livroNovo);
    }


    public Page<Livro> listarLivros(Pageable paginacao) {

        return livroRepository.findAll(paginacao);
    }

//    public Optional<Livro> buscarPorId(int id) {
//
//        return livroRepository.findById(id);
//    }

    public LivroResponseDTO buscarPorId(int id) {
        Optional<Livro> livroOptional = livroRepository.findById(id);

        if (livroOptional.isPresent()) {
            return new LivroResponseDTO(livroOptional.get());
        } else {
            throw new RuntimeException("Livro não existe!");
        }

    }

    public boolean excluirLivroPorId(int id) {
        //Verificar se o livro existe no banco de dados
        Optional<Livro> livroExcluir = livroRepository.findById(id);

        //Se o livro exister ele será apagado, caso contrário, retornamos false
        if (livroExcluir.isPresent()) {
            livroRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Livro atualizar(Livro novoLivro) {

        Optional<Livro> livroAtual = livroRepository.findById(novoLivro.getId());

        if (livroAtual.isPresent()) {
            return livroRepository.save(novoLivro);
        }

        return null;
    }

    public List<Livro> findByAnoEdicaoLessThan(int anoEdicao) {
        return livroRepository.findByAnoEdicaoLessThan(anoEdicao);
    }

    public List<Livro> findByAutorStartingWith(String autor) {
        return livroRepository.findByAutorStartingWith(autor);
    }

    public List<Livro> listarPrecoDeLivro(double valorInicial, double valorFinal) {

        return livroRepository.listarPrecoDeLivro(valorInicial, valorFinal);
    }

}

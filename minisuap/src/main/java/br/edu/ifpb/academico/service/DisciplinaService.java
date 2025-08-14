package br.edu.ifpb.academico.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.academico.entity.Disciplina;
import br.edu.ifpb.academico.repository.DisciplinaRepository;

@Service
public class DisciplinaService {

	@Autowired
	protected DisciplinaRepository disciplinaRepository;
	
// Método para salvar uma nova disciplina no sistema
	public Disciplina save(Disciplina disciplina) {
		return disciplinaRepository.save(disciplina);
	}
// Método para listar todas as disciplinas cadastradas
	public List<Disciplina> findAll() {
		return disciplinaRepository.findAll();
	}	
// Método para levar para a página de edição da disciplina indicada pelo id
	public Disciplina findById(Long id) {
		return disciplinaRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));
	}
// Método para editar uma disciplina existente no sistema
	public void deleteById(Long id) {
		if (!disciplinaRepository.existsById(id)) {
			throw new RuntimeException("Disciplina não encontrada");
		}
		disciplinaRepository.deleteById(id);
	}
	// Método para verificar se a disciplina já existe pelo código
	public boolean existsByCodigo(String codigo) {
		return disciplinaRepository.existsByCodigo(codigo);
	}
	
}



package br.com.ceneged.localizamarica.service;

import br.com.ceneged.localizamarica.model.InstalacaoModel;
import br.com.ceneged.localizamarica.repository.InstalacaoRepository;
import org.springframework.stereotype.Service;

@Service
public class InstalacaoService {

    private InstalacaoRepository instalacaoRepository;

    public InstalacaoService(InstalacaoRepository instalacaoRepository) {
        this.instalacaoRepository = instalacaoRepository;
    }

    public InstalacaoModel buscarPorInstalacao(Long numero) {
        return instalacaoRepository.findById(numero)
                .orElseThrow(() ->
                        new RuntimeException("Instalação não encontrada"));

    }


}

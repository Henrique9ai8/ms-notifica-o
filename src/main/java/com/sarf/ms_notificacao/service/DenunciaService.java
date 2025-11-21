package com.sarf.ms_notificacao.service;

import com.sarf.ms_notificacao.model.Denuncia;
import com.sarf.ms_notificacao.model.StatusDenuncia;
import com.sarf.ms_notificacao.repository.DenunciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

@Service
public class DenunciaService {

    @Autowired
    private DenunciaRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${ms.reputacao.url}")
    private String reputacaoUrl;

    // Criar nova denúncia
    public Denuncia criarDenuncia(Denuncia denuncia) {
        // Salva a denúncia no banco
        Denuncia novaDenuncia = repository.save(denuncia);
        
        // Chama o MS-Reputação para registrar a denúncia
        try {
            String url = reputacaoUrl + "/api/reputacao/denunciar/" + denuncia.getChavePixGolpista();
            restTemplate.postForObject(url, null, String.class);
        } catch (Exception e) {
            System.err.println("Erro ao chamar MS-Reputação: " + e.getMessage());
            // Continua mesmo se falhar (o importante é salvar a denúncia)
        }
        
        return novaDenuncia;
    }

    // Listar todas as denúncias
    public List<Denuncia> listarTodas() {
        return repository.findAll();
    }

    // Buscar por CPF da vítima
    public List<Denuncia> buscarPorVitima(String cpfVitima) {
        return repository.findByCpfVitima(cpfVitima);
    }

    // Buscar por chave Pix do golpista
    public List<Denuncia> buscarPorGolpista(String chavePixGolpista) {
        return repository.findByChavePixGolpista(chavePixGolpista);
    }

    // Buscar por status
    public List<Denuncia> buscarPorStatus(StatusDenuncia status) {
        return repository.findByStatus(status);
    }

    // Atualizar status da denúncia
    public Denuncia atualizarStatus(Long id, StatusDenuncia novoStatus) {
        Denuncia denuncia = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Denúncia não encontrada"));
        
        denuncia.setStatus(novoStatus);
        return repository.save(denuncia);
    }

    // Estatísticas
    public Long contarPendentes() {
        return repository.countByStatus(StatusDenuncia.PENDENTE);
    }
}
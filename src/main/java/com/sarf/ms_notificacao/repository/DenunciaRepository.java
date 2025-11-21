package com.sarf.ms_notificacao.repository;

import com.sarf.ms_notificacao.model.Denuncia;
import com.sarf.ms_notificacao.model.StatusDenuncia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DenunciaRepository extends JpaRepository<Denuncia, Long> {
    
    // Buscar denúncias por CPF da vítima
    List<Denuncia> findByCpfVitima(String cpfVitima);
    
    // Buscar denúncias por chave Pix do golpista
    List<Denuncia> findByChavePixGolpista(String chavePixGolpista);
    
    // Buscar denúncias por status
    List<Denuncia> findByStatus(StatusDenuncia status);
    
    // Contar denúncias pendentes
    Long countByStatus(StatusDenuncia status);
}

package com.wilton.agendador.tarefas.Infrastructute.Repository;

import com.wilton.agendador.tarefas.Infrastructute.Entity.TarefasEntity;
import com.wilton.agendador.tarefas.Infrastructute.enums.StatusNotificationEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TarefasRepository extends MongoRepository<TarefasEntity, String> {


    List<TarefasEntity> findByDataEventoBetweenAndStatusNotificacao(
            LocalDateTime dataInicial,
            LocalDateTime dataFinal,
            StatusNotificationEnum status);

    List<TarefasEntity> findByEmailUsuario (String email);
}

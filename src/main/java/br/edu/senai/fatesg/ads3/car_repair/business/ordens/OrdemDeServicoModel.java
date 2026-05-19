package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.business.clientes.ClienteModel;
import br.edu.senai.fatesg.ads3.car_repair.business.mecanicos.MecanicoModel;
import br.edu.senai.fatesg.ads3.car_repair.business.usuarios.UsuarioModel;
import br.edu.senai.fatesg.ads3.car_repair.business.veiculos.VeiculoModel;
import br.edu.senai.fatesg.ads3.car_repair.core.domains.BaseModel;
import jakarta.persistence.*;

import java.util.Date;
import lombok.Data;

@Entity
@Table(name = "ordens_servico")
@Data
public class OrdemDeServicoModel extends BaseModel {

    @Column(name = "numero", length = 20)
    private String numero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private ClienteModel cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veiculo_id")
    private VeiculoModel veiculo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_responsavel_id")
    private UsuarioModel usuarioResponsavel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mecanico_responsavel_id")
    private MecanicoModel mecanicoResponsavel;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "data_abertura")
    private Date dataAbertura;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "data_previsao_entrega")
    private Date dataPrevisaoEntrega;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "data_finalizacao")
    private Date dataFinalizacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private StatusOrdem status;

    @Column(name = "descricao_problema")
    private String descricaoProblema;

    @Column(name = "observacoes")
    private String observacoes;
}

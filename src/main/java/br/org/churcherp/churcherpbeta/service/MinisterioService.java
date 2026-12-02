package br.org.churcherp.churcherpbeta.service;

import br.org.churcherp.churcherpbeta.dao.MembroDAO;
import br.org.churcherp.churcherpbeta.dao.MembroMinisterioDAO;
import br.org.churcherp.churcherpbeta.dao.MinisterioDAO;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.dto.MembroOfMinisterioFormDto;
import br.org.churcherp.churcherpbeta.dto.MinisterioDto;
import br.org.churcherp.churcherpbeta.enums.Cargo;
import br.org.churcherp.churcherpbeta.model.Membro;
import br.org.churcherp.churcherpbeta.model.MembroMinisterio;
import br.org.churcherp.churcherpbeta.model.Ministerio;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class MinisterioService {
    private MinisterioDAO ministerioDao;
    private MembroService membroService;
    private MembroDAO membroDAO;
    private MembroMinisterioDAO relMembroMinisterioDao;


    public MinisterioService(MinisterioDAO ministerioDao, MembroService serviceMembro, MembroDAO membroDAO, MembroMinisterioDAO relMembroMinisterioDao) {
        this.ministerioDao = ministerioDao;
        this.membroService = serviceMembro;
        this.membroDAO = membroDAO;
        this.relMembroMinisterioDao = relMembroMinisterioDao;
    }

    public ArrayList<MinisterioDto> findAll(){
        return listMinisterioEntityToListDto(ministerioDao.findAll());
    }

    public ArrayList<MinisterioDto> findByName(String nome){
        try{
            Objects.requireNonNull(nome);
            return listMinisterioEntityToListDto(ministerioDao.findByNome(nome));
        } catch (NullPointerException npe){
            throw new IllegalArgumentException(npe.getMessage() + "Erro (MinisterioService): Parametro nome de busca é nulo.");
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<MinisterioDto> findById(int id){
        try {
            if (id <= 0) throw new IllegalArgumentException();

            Optional<Ministerio> opMinisterio = ministerioDao.findById(Integer.valueOf(id));

            if (opMinisterio.isEmpty()) return Optional.empty();

            return Optional.of(ministerioEntityToDto(opMinisterio.get()));

        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException("Erro: Parâmetro Id ["+id+"] inválido.", iae);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean addMinisterioDto(MinisterioDto ministerioDto) throws IllegalArgumentException {
        try {
            Objects.requireNonNull(ministerioDto);

            HashSet<MembroDto> participantes = ministerioDto.getParticipantes();
            HashSet<MembroDto> lideres = ministerioDto.getLideres();

            Ministerio novoMinisterio = ministerioDtoToEntity(ministerioDto);
            boolean adicionadoSucesso = ministerioDao.add(novoMinisterio);

            if(!adicionadoSucesso){
                throw new RuntimeException("Erro: Falha ao adicionar ministerio ao banco de dados.");
            }

            ArrayList<Ministerio> list = ministerioDao.findAll();
            int idNovoMinisterio = list.get(list.size()-1).getId();

            for (MembroDto m : participantes){
                addMembroInMinisterio(idNovoMinisterio, m.getId(), Cargo.PARTICIPANTE_MINISTERIO);
            }

            for (MembroDto m : lideres){
                addMembroInMinisterio(idNovoMinisterio, m.getId(), Cargo.LIDER);
            }

            return true;

        } catch (NullPointerException npe) {
            throw new IllegalArgumentException(npe);
        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae.getMessage()+"\nErro (MinisterioService): Falha ao transformar objeto DTO na respectiva Entity", iae);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage()+"\nErro (MinisterioService): Erro de execução ao adicionar Ministerio.", e);
        }
    }

    private boolean addMembroInMinisterio(Integer ministerioId, Integer membroId, Cargo funcao){
        if (ministerioId <=0 || ministerioId == null){
            throw new IllegalArgumentException("Erro: Id de ministerio ["+ministerioId+"] inválido para adicionar relacionamento de mebro com ministerio.");
        }
        if (membroId <=0 || membroId == null){
            throw new IllegalArgumentException("Erro: Id de membro ["+membroId+"] inválido para adicionar relacionamento de mebro com ministerio.");
        }
        if (funcao == null){
            throw new IllegalArgumentException("Erro: Funcao de membro em ministerio ["+funcao+"] inválido para adicionar relacionamento de mebro com ministerio.");
        }

        try {
            Optional<Ministerio> ministerio = ministerioDao.findById(ministerioId);
            Optional<Membro> membro = membroDAO.findById(membroId);

            if (ministerio.isEmpty() || membro.isEmpty()){
                throw new IllegalArgumentException("Erro: Id de membro ["+membroId+"] ou id de ministerio ["+ministerioId+"] não corresponde a um id válido no banco de dados.");
            }

            MembroMinisterio rel = new MembroMinisterio(membro.get(), ministerio.get(), funcao, LocalDate.now());
            return relMembroMinisterioDao.add(rel);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean update(MinisterioDto ministerioDto){
        try {
            Objects.requireNonNull(ministerioDto);

            HashSet<MembroDto> participantes = ministerioDto.getParticipantes();
            HashSet<MembroDto> lideres = ministerioDto.getLideres();

            Ministerio ministerioEditado = ministerioDtoToEntity(ministerioDto);
            boolean editadoSucesso = ministerioDao.update(ministerioEditado);

            if(!editadoSucesso){
                throw new RuntimeException("Erro: Falha ao editar ministerio no banco de dados.");
            }

            int idMinisterioEditado = ministerioDto.getId();

            boolean removerRelacionamentosAntigos = relMembroMinisterioDao.removeAllByMinisterioId(idMinisterioEditado);

            if (!removerRelacionamentosAntigos){
                throw new RuntimeException("Erro: Falha ao remover ralcionamentos antigos com membros para adicionar os novos.");
            }

            for (MembroDto m : participantes){
                addMembroInMinisterio(idMinisterioEditado, m.getId(), Cargo.PARTICIPANTE_MINISTERIO);
            }

            for (MembroDto m : lideres){
                addMembroInMinisterio(idMinisterioEditado, m.getId(), Cargo.LIDER);
            }

            return true;

        } catch (NullPointerException npe) {
            throw new IllegalArgumentException(npe);
        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae.getMessage()+"\nErro (MinisterioService): Falha ao transformar objeto DTO na respectiva Entity", iae);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage()+"\nErro (MinisterioService): Erro de execução ao adicionar Ministerio.", e);
        }
    }

    public boolean removeById(int idMinisterio){
        if (idMinisterio <= 0){
            throw new IllegalArgumentException("Erro: Id de ministério inválido para excluir ministério.");
        }
        try {
            boolean removidoSucesso = ministerioDao.removeById(idMinisterio);

            if(!removidoSucesso){
                throw new RuntimeException("Erro: Falha ao remover ministério no banco de dados.");
            }

            boolean removidoRelacionamentos = relMembroMinisterioDao.removeAllByMinisterioId(idMinisterio);

            if (!removidoRelacionamentos){
                throw new RuntimeException("Erro: Falha ao remover ralcionamentos com membros antigos.");
            }

            return true;

        } catch (NullPointerException npe) {
            throw new IllegalArgumentException(npe);
        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae.getMessage()+"\nErro (MinisterioService): Falha ao transformar objeto DTO na respectiva Entity", iae);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage()+"\nErro (MinisterioService): Erro de execução ao adicionar Ministerio.", e);
        }
    }

    private Ministerio ministerioDtoToEntity(MinisterioDto ministerioDto) throws IllegalArgumentException {
        try {
            Ministerio.Builder builder = new Ministerio.Builder();
            HashSet<Membro> lideres = new HashSet<>();
            HashSet<Membro> participantes = new HashSet<>();

            for (MembroDto m : ministerioDto.getLideres()){
                membroDAO.findById(m.getId()).ifPresentOrElse(o -> lideres.add(o),
                        () -> {throw new NullPointerException("Erro ao buscar MembroDto com id ["+m.getId()+"] no banco . Id não cadastrado.");});
            }

            for (MembroDto m : ministerioDto.getParticipantes()){
                membroDAO.findById(m.getId()).ifPresentOrElse(o -> participantes.add(o),
                        () -> {throw new NullPointerException("Erro ao buscar MembroDto com id ["+m.getId()+"] no banco . Id não cadastrado.");});
            }

            builder.id(ministerioDto.getId())
                    .nome(ministerioDto.getNome())
                    .dtCriacao(ministerioDto.getDtCriacao());
//                    .observacoes(ministerioDto.getObservacoes());

            if(ministerioDto.getDtCadastro() != null){
                builder.dtCadastro(ministerioDto.getDtCadastro());
            }

            return builder.build();

        } catch (NullPointerException npe) {
            throw new IllegalArgumentException(npe.getMessage()+"\nErro (MinisterioService): Parametros obrigatorios nulos na geração de objeto Ministerio.", npe);
        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae.getMessage()+"\nErro (MinisterioService): Parametros ilegais na geração de objeto Ministerio", iae);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage()+"\nErro (MinisterioService): Erro de execução ao gerar objeto Ministerio a partir de MinisterioDto.", e);
        }
    }

    private MinisterioDto ministerioEntityToDto(Ministerio entity) {
        Objects.requireNonNull(entity);

        if (entity.getId() <= 0){
            throw new IllegalArgumentException("Erro: Id de ministerio ["+entity.getId()+"] inválido para gerar DTO.");
        }

        MinisterioDto.Builder builder = new MinisterioDto.Builder();
        HashSet<MembroDto> lideres = new HashSet<>();
        HashSet<MembroDto> participantes = new HashSet<>();

        int idMinisterio = entity.getId();

        for (MembroMinisterio mm : relMembroMinisterioDao.findByMinisterioId(idMinisterio)){
            if (mm.getFuncao() == Cargo.LIDER) {
                MembroDto dto =membroService.toMembroDto(mm.getMembro());
                lideres.add(dto);
            }

            if (mm.getFuncao() == Cargo.PARTICIPANTE_MINISTERIO) {
                MembroDto dto =membroService.toMembroDto(mm.getMembro());
                participantes.add(dto);
            }
        }

        builder.id(entity.getId())
                .nome(entity.getNome())
                .lideres(lideres)
                .participantes(participantes)
                .dtCriacao(entity.getDtCriacao())
                .observacoes(entity.getObservacoes())
                .dtCadastro(entity.getDtCadastro());

        return builder.build();
    }

    public ArrayList<MinisterioDto> listMinisterioEntityToListDto(Collection<Ministerio> collection) {
        Objects.requireNonNull(collection);

        ArrayList<MinisterioDto> listMinisterioDto = new ArrayList<>();
        for (Ministerio m : collection) {
            listMinisterioDto.add(ministerioEntityToDto(m));
        }

        return listMinisterioDto;
    }

    public ArrayList<MembroOfMinisterioFormDto> findMembroByNome(String nome){
        try {
            if (nome == null || nome.isBlank()) {
                throw new IllegalArgumentException("Nome ["+nome+"] não pode ser nulo ou vazio para pesquisar membro.");
            }

            ArrayList<Membro> set = membroDAO.findByName(nome);
            return toListMembroOfMinisterioFormDto(set);
        } catch (Exception e){
            throw new IllegalArgumentException("Erro ao buscar membro com o nome: ["+nome+"].", e);
        }
    }

    private ArrayList<MembroOfMinisterioFormDto> toListMembroOfMinisterioFormDto(Collection<Membro> collection){
        Objects.requireNonNull(collection);

        ArrayList<MembroOfMinisterioFormDto> listDto = new ArrayList<>();

        if (collection.isEmpty()) return listDto;

        for(Membro m : collection){
            listDto.add(toMembroOfMinisterioFormDto(m));
        }
        return listDto;
    }

    private MembroOfMinisterioFormDto toMembroOfMinisterioFormDto(Membro entity){
        Objects.requireNonNull(entity);

        MembroOfMinisterioFormDto.Builder builder = new MembroOfMinisterioFormDto.Builder();
        builder.id(entity.getId())
                .nome(entity.getNome())
                .dtNascimento(entity.getDtNascimento())
                .status(entity.getStatus())
                .cargo(entity.getCargoPrincipal());
        return builder.build();
    }

    public ArrayList<MembroOfMinisterioFormDto> findAllMembroOfMinisterioFormDto(){
        try {
            return toListMembroOfMinisterioFormDto(membroDAO.findAll());
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}

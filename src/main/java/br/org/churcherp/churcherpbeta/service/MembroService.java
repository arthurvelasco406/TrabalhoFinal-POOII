package br.org.churcherp.churcherpbeta.service;

import br.org.churcherp.churcherpbeta.dao.MembroDAO;
import br.org.churcherp.churcherpbeta.dao.MembroMinisterioDAO;
import br.org.churcherp.churcherpbeta.dto.MembroDto;
import br.org.churcherp.churcherpbeta.model.Membro;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;

@Service
public class MembroService {
    private MembroDAO membroDao;
    private MembroMinisterioDAO relMembroMinisterioDao;

    public MembroService(MembroDAO membroDao, MembroMinisterioDAO relMembroMinisterioDao) {
        this.membroDao = membroDao;
        this.relMembroMinisterioDao = relMembroMinisterioDao;
    }

    public boolean addMembroDto(MembroDto membroDto) throws IllegalArgumentException {
        try {
            Objects.requireNonNull(membroDto);
            Membro novoMembro = toMembro(membroDto);
            return membroDao.add(novoMembro);

        } catch (NullPointerException | IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<MembroDto> findAll() {
        try {
            ArrayList<Membro> membros = membroDao.findAll();
            return toListMembroDto(membros);

        } catch (Exception e) {
            throw new RuntimeException("Erro: Falha ao buscar todos os membros no banco de dados.", e);
        }
    }

    public ArrayList<MembroDto> findByNome(String nome) {
        return toListMembroDto(membroDao.findByName(nome));
    }

    public boolean updateMembroDto(MembroDto membroDto) throws IllegalArgumentException {
        try {
            return membroDao.update(toMembro(membroDto));

        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean removeById(int membroId) {
        try {
            boolean membroRemovido = membroDao.removeById(membroId);
            boolean relacionamentosRemovidos = relMembroMinisterioDao.removeAllByMembroId(membroId);
            return membroRemovido && relacionamentosRemovidos;

        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<MembroDto> findById(int id) {
        try {
            if (id <= 0) throw new IllegalArgumentException();

            Optional<Membro> opMembro = membroDao.findById(Integer.valueOf(id));

            if (opMembro.isEmpty()) return Optional.empty();

            return Optional.of(toMembroDto(opMembro.get()));

        } catch (IllegalArgumentException iae) {
            throw new IllegalArgumentException("Erro: Parâmetro Id [" + id + "] inválido.", iae);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Membro toMembro(MembroDto membroDto) throws IllegalArgumentException, RuntimeException{
        try {
            Objects.requireNonNull(membroDto);

            Membro.Builder builder = new Membro.Builder();
            builder.nome(membroDto.getNome())
                    .sexo(membroDto.getSexo())
                    .dtNascimento(membroDto.getDtNascimento())
                    .estadoCivil(membroDto.getEstadoCivil())
                    .status(membroDto.getStatus())
                    .id(membroDto.getId())
                    .dizimista(membroDto.isDizimista())
                    .telefone(membroDto.getTelefone())
                    .email(membroDto.getEmail())
                    .cpf(membroDto.getCpf())
                    .foto(membroDto.getFoto())
                    .endereco(membroDto.getEndereco())
                    .obs(membroDto.getObs())
                    .dtCadastro(membroDto.getDtCadastro())
                    .dtEntrada(membroDto.getDtEntrada())
                    .dtBatismo(membroDto.getDtBatismo())
                    .cargoPrincipal(membroDto.getCargo())
                    .dtCadastro(LocalDate.now());

            return builder.build();

        } catch (NullPointerException | IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae.getMessage() + "\nErro (MembroService): Parâmetro obrigatório inválido para criar Membro (MembroDtoToEntity)", iae);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage() + "\nErro (MembroService): Erro de execução ao gerar objeto Membro a partir de MembroDto.", e);
        }
    }

    public MembroDto toMembroDto(Membro entity) {
        try {
            Objects.requireNonNull(entity);

            MembroDto.Builder builder = new MembroDto.Builder();
            builder.nome(entity.getNome())
                    .sexo(entity.getSexo())
                    .dtNascimento(entity.getDtNascimento())
                    .estadoCivil(entity.getEstadoCivil())
                    .status(entity.getStatus())
                    .id(entity.getId())
                    .dizimista(entity.isDizimista())
                    .telefone(entity.getTelefone())
                    .email(entity.getEmail())
                    .cpf(entity.getCpf())
                    .foto(entity.getFoto())
                    .endereco(entity.getEndereco())
                    .obs(entity.getObs())
                    .dtCadastro(entity.getDtCadastro())
                    .dtEntrada(entity.getDtEntrada())
                    .dtBatismo(entity.getDtBatismo())
                    .cargo(entity.getCargoPrincipal());
            return builder.build();

        } catch (NullPointerException | IllegalArgumentException iae) {
            throw new IllegalArgumentException("Erro (MembroService): Parâmetro obrigatório inválido para criar Membro (entityToMembroDto)", iae);
        } catch (Exception e) {
            throw new RuntimeException("Erro (MembroService): Erro de execução ao gerar objeto MembroDto a partir de Membro.", e);
        }
    }

    private ArrayList<Membro> toListMembro(Collection<MembroDto> listDto) {
        try {
            Objects.requireNonNull(listDto);

            ArrayList<Membro> listEntity = new ArrayList<>();
            for (MembroDto m : listDto) {
                listEntity.add(toMembro(m));
            }
            return listEntity;

        } catch (NullPointerException | IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<MembroDto> toListMembroDto(Collection<Membro> entities) {
        try {
            Objects.requireNonNull(entities);

            ArrayList<MembroDto> listDto = new ArrayList<>();
            for (Membro m : entities) {
                listDto.add(toMembroDto(m));
            }
            return listDto;

        } catch (NullPointerException | IllegalArgumentException iae) {
            throw new IllegalArgumentException(iae);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

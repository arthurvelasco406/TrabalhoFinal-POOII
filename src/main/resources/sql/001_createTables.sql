
CREATE TABLE IF NOT EXISTS membro(
    id_membro INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    data_nascimento TEXT NOT NULL,
    sexo TEXT NOT NULL,
    is_dizimista INTEGER NOT NULL CHECK (is_dizimista = 0 OR is_dizimista = 1), /*0 = FALSE; 1 = TRUE*/
    estado_civil TEXT NOT NULL,
    status TEXT NOT NULL,
    data_cadastro TEXT NOT NULL,
    data_entrada TEXT,
    is_batizado INTEGER NOT NULL CHECK (is_batizado = 0 or is_batizado = 1), /*0 = FALSE; 1 = TRUE*/
    data_batismo TEXT,
    telefone TEXT,
    email TEXT,
    cpf TEXT,
    foto BLOB,
    endereco TEXT,
    observacoes TEXT,
    cargo_principal TEXT
);

CREATE TABLE IF NOT EXISTS ministerio(
    id_ministerio INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    data_criacao TEXT,
    data_cadastro TEXT NOT NULL,
    observacoes TEXT
);

CREATE TABLE IF NOT EXISTS rel_membro_ministerio(
    id_rel_membro_ministerio INTEGER PRIMARY KEY AUTOINCREMENT,
    id_membro INTEGER NOT NULL,
    id_ministerio INTEGER NOT NULL,
    cargo TEXT NOT NULL,
    data_cadastro TEXT NOT NULL,

    FOREIGN KEY (id_membro) REFERENCES membro(id_membro)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (id_ministerio) REFERENCES ministerio(id_ministerio)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);
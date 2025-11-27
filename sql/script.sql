DROP DATABASE IF EXISTS biblioteca_db;
CREATE DATABASE biblioteca_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE biblioteca_db;

-- Tabelas
CREATE TABLE funcionarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cargo VARCHAR(80),
    login VARCHAR(60) UNIQUE,
    senha VARCHAR(255),
    email VARCHAR(150),
    telefone VARCHAR(40),
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150),
    cpf VARCHAR(20),
    telefone VARCHAR(40),
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE livros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(150),
    editora VARCHAR(120),
    genero VARCHAR(80),
    ano INT,
    isbn VARCHAR(50),
    quantidade_disponivel INT DEFAULT 1,
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE emprestimos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    livro_id INT NOT NULL,
    usuario_id INT NOT NULL,
    data_emprestimo DATE NOT NULL,
    data_devolucao DATE NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'pendente',
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (livro_id) REFERENCES livros(id) ON DELETE CASCADE,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

-- Tabela de auditoria
CREATE TABLE auditoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    acao VARCHAR(50),
    tabela_afetada VARCHAR(50),
    registro_id INT,
    funcionario_nome VARCHAR(150),
    usuario_alvo VARCHAR(150),
    data_hora TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    detalhe TEXT
);

-- Dados de exemplo
INSERT INTO funcionarios (nome, cargo, login, senha, email, telefone) VALUES
('Ana Silva','Bibliotecária','ana','123','ana@uni.com','(66)99999-0000'),
('Carlos Souza','Atendente','carlos','123','carlos@uni.com','(66)98888-0000');

INSERT INTO usuarios (nome, email, cpf, telefone) VALUES
('João Pereira','joao@email.com','111.111.111-11','(66)97777-0000'),
('Maria Oliveira','maria@email.com','222.222.222-22','(66)96666-0000');

INSERT INTO livros (titulo, autor, editora, genero, ano, isbn, quantidade_disponivel) VALUES
('Algoritmos e Estruturas de Dados','Thomas H. Cormen','Pearson','Computação',2009,'978-0',3),
('Física Básica','Halliday','LTC','Ciências',2012,'978-1',2),
('Programação Java','Deitel','Campus','Computação',2018,'978-2',5);

-- Empréstimos de exemplo
INSERT INTO emprestimos (livro_id, usuario_id, data_emprestimo, data_devolucao, status) VALUES
(1, 1, CURDATE() - INTERVAL 10 DAY, CURDATE() - INTERVAL 3 DAY, 'pendente'),
(2, 2, CURDATE() - INTERVAL 5 DAY, CURDATE() + INTERVAL 2 DAY, 'pendente');

-- VIEWS (pelo menos 3)
-- 1) Livros disponíveis para empréstimo (quantidade_disponivel > 0)
CREATE VIEW v_livros_disponiveis AS
SELECT id, titulo, autor, editora, genero, ano, isbn, quantidade_disponivel
FROM livros
WHERE quantidade_disponivel > 0;

-- 2) Histórico de empréstimos por usuário (usar join)
CREATE VIEW v_historico_emprestimos AS
SELECT e.id AS emprestimo_id, u.id AS usuario_id, u.nome AS usuario_nome, l.id AS livro_id, l.titulo, e.data_emprestimo, e.data_devolucao, e.status
FROM emprestimos e
JOIN usuarios u ON u.id = e.usuario_id
JOIN livros l ON l.id = e.livro_id
ORDER BY e.data_emprestimo DESC;

-- 3) Empréstimos vencidos (data_devolucao < hoje e status = 'pendente')
CREATE VIEW v_emprestimos_vencidos AS
SELECT e.id, u.nome AS usuario_nome, l.titulo, e.data_emprestimo, e.data_devolucao, e.status
FROM emprestimos e
JOIN usuarios u ON u.id = e.usuario_id
JOIN livros l ON l.id = e.livro_id
WHERE e.data_devolucao < CURDATE() AND e.status = 'pendente';

-- Stored Procedures (pelo menos 2)
DELIMITER //
CREATE PROCEDURE RegistrarEmprestimo(IN p_livro INT, IN p_usuario INT, IN p_funcionario_nome VARCHAR(150))
BEGIN
    DECLARE qtd INT;
    SELECT quantidade_disponivel INTO qtd FROM livros WHERE id = p_livro FOR UPDATE;
    IF qtd IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Livro não encontrado';
    ELSEIF qtd <= 0 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Livro sem exemplares disponíveis';
    ELSE
        UPDATE livros SET quantidade_disponivel = quantidade_disponivel - 1 WHERE id = p_livro;
        INSERT INTO emprestimos (livro_id, usuario_id, data_emprestimo, data_devolucao, status) VALUES (p_livro, p_usuario, CURDATE(), CURDATE() + INTERVAL 7 DAY, 'pendente');
        INSERT INTO auditoria (acao, tabela_afetada, registro_id, funcionario_nome, usuario_alvo, detalhe) VALUES ('INSERT','emprestimos', LAST_INSERT_ID(), p_funcionario_nome, (SELECT nome FROM usuarios WHERE id = p_usuario), CONCAT('Emprestimo do livro id=',p_livro));
    END IF;
END//
CREATE PROCEDURE RegistrarDevolucao(IN p_emprestimo INT, IN p_funcionario_nome VARCHAR(150))
BEGIN
    DECLARE v_livro INT;
    DECLARE v_usuario INT;
    SELECT livro_id, usuario_id INTO v_livro, v_usuario FROM emprestimos WHERE id = p_emprestimo;
    IF v_livro IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Empréstimo não encontrado';
    ELSE
        UPDATE emprestimos SET status = 'devolvido', data_devolucao = CURDATE() WHERE id = p_emprestimo;
        UPDATE livros SET quantidade_disponivel = quantidade_disponivel + 1 WHERE id = v_livro;
        INSERT INTO auditoria (acao, tabela_afetada, registro_id, funcionario_nome, usuario_alvo, detalhe) VALUES ('UPDATE','emprestimos', p_emprestimo, p_funcionario_nome, (SELECT nome FROM usuarios WHERE id = v_usuario), 'Devolucao registrada');
    END IF;
END//
DELIMITER ;

-- TRIGGERS (auditoria)
DELIMITER //
CREATE TRIGGER trg_emprestimo_insert AFTER INSERT ON emprestimos
FOR EACH ROW
BEGIN
    DECLARE fname VARCHAR(150);
    SET fname = 'sistema'; -- se tiver login, ajustar aqui
    INSERT INTO auditoria (acao, tabela_afetada, registro_id, funcionario_nome, usuario_alvo, detalhe)
    VALUES ('INSERT', 'emprestimos', NEW.id, fname, (SELECT nome FROM usuarios WHERE id = NEW.usuario_id), CONCAT('Emprestimo inserido livro_id=', NEW.livro_id));
END//
CREATE TRIGGER trg_emprestimo_update AFTER UPDATE ON emprestimos
FOR EACH ROW
BEGIN
    DECLARE fname VARCHAR(150);
    SET fname = 'sistema';
    INSERT INTO auditoria (acao, tabela_afetada, registro_id, funcionario_nome, usuario_alvo, detalhe)
    VALUES ('UPDATE', 'emprestimos', NEW.id, fname, (SELECT nome FROM usuarios WHERE id = NEW.usuario_id), CONCAT('Emprestimo atualizado status=', NEW.status));
END//
CREATE TRIGGER trg_emprestimo_delete AFTER DELETE ON emprestimos
FOR EACH ROW
BEGIN
    DECLARE fname VARCHAR(150);
    SET fname = 'sistema';
    INSERT INTO auditoria (acao, tabela_afetada, registro_id, funcionario_nome, usuario_alvo, detalhe)
    VALUES ('DELETE', 'emprestimos', OLD.id, fname, (SELECT nome FROM usuarios WHERE id = OLD.usuario_id), CONCAT('Emprestimo removido livro_id=', OLD.livro_id));
END//
DELIMITER ;

-- Testes rápidos: consultas
SELECT * FROM v_livros_disponiveis;
SELECT * FROM v_historico_emprestimos LIMIT 10;
SELECT * FROM v_emprestimos_vencidos;
SELECT * FROM auditoria ORDER BY data_hora DESC LIMIT 10;

DROP DATABASE IF EXISTS criarte;
CREATE DATABASE criarte CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE criarte;

CREATE TABLE criarte.usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    senha VARCHAR(255) NOT NULL,
    tipo ENUM('ADMIN', 'USUARIO') NOT NULL DEFAULT 'USUARIO',
    foto_perfil VARCHAR(255),
    sexo VARCHAR(30) CHECK (sexo IN ('Masculino', 'Feminino', 'Outro', 'Prefiro não informar')),
    contato VARCHAR(50),
    aceita_termos BOOLEAN DEFAULT TRUE,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    ultimo_acesso TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE criarte.loja (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT UNIQUE NOT NULL,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    foto_perfil VARCHAR(255),
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_usuario_loja FOREIGN KEY (usuario_id) REFERENCES criarte.usuario(id) ON DELETE CASCADE
);

CREATE TABLE criarte.receita (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    codigo VARCHAR(7) UNIQUE NOT NULL,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) CHECK (tipo IN ('Costura', 'Crochê', 'Tricô', 'Bordado', 'Cerâmica', 'Escultura', 'Desenho', 'Outros')),
    preco DECIMAL(10,2) NOT NULL CHECK (preco >= 0),
    descricao TEXT,
    resumo VARCHAR(100),
    materiais TEXT,
    url_video VARCHAR(255),
    url_pdf VARCHAR(255),
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_receita_usuario FOREIGN KEY (usuario_id) REFERENCES criarte.usuario(id) ON DELETE CASCADE
);

CREATE TABLE criarte.galeria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    receita_id INT NOT NULL,
    url_imagem VARCHAR(255) NOT NULL,
    CONSTRAINT fk_galeria_receita FOREIGN KEY (receita_id) REFERENCES criarte.receita(id) ON DELETE CASCADE
);



DELIMITER $$

CREATE FUNCTION criarte.gerar_codigo_receita() RETURNS VARCHAR(7)
NOT DETERMINISTIC NO SQL
BEGIN
    DECLARE alfabeto VARCHAR(36) DEFAULT 'ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789';
    DECLARE resultado VARCHAR(7) DEFAULT '';
    DECLARE i INT DEFAULT 1;
    WHILE i <= 5 DO
        SET resultado = CONCAT(resultado, SUBSTRING(alfabeto, FLOOR(1 + RAND() * 36), 1));
        SET i = i + 1;
    END WHILE;
    RETURN resultado;
END$$

CREATE TRIGGER criarte.trg_receita_codigo
BEFORE INSERT ON criarte.receita
FOR EACH ROW
BEGIN
    IF NEW.codigo IS NULL OR NEW.codigo = '' THEN
        REPEAT
            SET NEW.codigo = criarte.gerar_codigo_receita();
        UNTIL NOT EXISTS (SELECT 1 FROM criarte.receita WHERE codigo = NEW.codigo) END REPEAT;
    END IF;
END$$

DELIMITER ;

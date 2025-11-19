CREATE DATABASE escola;
USE escola;

CREATE TABLE aluno (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100),
    email VARCHAR(100)
);

SELECT * FROM aluno;

USE escola;

ALTER TABLE aluno ADD idade INT;

USE escola;

DROP TABLE IF EXISTS curso;

-- 2. Crie a tabela usando o nome de coluna esperado pelo código Java (carga_horaria)
CREATE TABLE curso (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100),
    carga_horaria INT  -- Este nome deve ser idêntico ao usado no Java
);

-- 3. (Opcional) Verifique a estrutura para confirmar
DESCRIBE curso;

SELECT * FROM curso

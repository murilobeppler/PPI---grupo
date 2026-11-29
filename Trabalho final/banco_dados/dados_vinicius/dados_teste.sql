USE criarte;
SET NAMES utf8mb4;

DELETE FROM usuario WHERE username = 'vinicius';


INSERT INTO usuario (nome, username, email, senha, sexo, contato, foto_perfil, aceita_termos) VALUES
('Vinicius', 'vinicius', 'vinicius@criarte.com', '$2a$12$FmevDHFRXXq5fkIgSUoAb.e56a.MaSBPBTOpOhybUwuD7qA/4Xipq', 'Outro', '34999990006', 'uploads/Vinicius.jpeg', TRUE);
SET @usuario = LAST_INSERT_ID();


INSERT INTO loja (usuario_id, nome, descricao, foto_perfil) VALUES
(@usuario, 'Vini Handmade', 'Projetos variados de artesanato para o dia a dia.', 'uploads/loja6_vini_handmade.png');


INSERT INTO receita (usuario_id, nome, tipo, preco, descricao, resumo, materiais, url_video, url_pdf) VALUES
(@usuario, 'Porta-copos de crochê', 'Crochê', 12.00,
 'Jogo de 4 porta-copos de crochê em barbante.', 'Porta-copos em barbante.',
 'Barbante nº 6, agulha 3 mm', 'https://www.youtube.com/watch?v=xpY8zGX2UrA', 'uploads/REC016_porta-copos.pdf');
SET @portacopos = LAST_INSERT_ID();

INSERT INTO receita (usuario_id, nome, tipo, preco, descricao, resumo, materiais, url_video, url_pdf) VALUES
(@usuario, 'Chaveiro de feltro', 'Outros', 9.90,
 'Chaveiros de feltro costurados à mão em formatos variados.', 'Chaveiros de feltro costurados à mão.',
 'Feltro, linha, enchimento, argola', NULL, NULL);
SET @chaveiro = LAST_INSERT_ID();


INSERT INTO galeria (receita_id, url_imagem) VALUES
(@portacopos, 'uploads/receita16_portacopos_1_materiais.png'),
(@portacopos, 'uploads/receita16_portacopos_2_anel.png'),
(@portacopos, 'uploads/receita16_portacopos_3_pronto.png'),
(@chaveiro,   'uploads/receita17_chaveiro_pronto.png');

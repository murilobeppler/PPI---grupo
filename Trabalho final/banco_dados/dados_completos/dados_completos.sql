-- =====================================================================
-- CriArte - DADOS COMPLETOS (todos os usuarios, lojas, receitas e galeria)
-- Use para ter na sua maquina o mesmo banco da apresentacao.
--
-- COMO USAR (MySQL Workbench):
--   1) Rode o banco_dados/tabelas.sql (cria o banco criarte vazio).
--   2) Rode este arquivo inteiro.
--   3) Copie TODOS os arquivos da pasta "arquivos" (ao lado deste .sql) para
--      a pasta <Tomcat>\criarte_uploads  (ex.: C:\Tomcat9\criarte_uploads).
--      Sem isso, fotos e PDFs aparecem quebrados.
--
-- ATENCAO: apaga os dados das 4 tabelas antes de inserir.
-- Senha de todas as contas: 1234
-- =====================================================================

USE criarte;
SET NAMES utf8mb4;
SET SQL_SAFE_UPDATES = 0;   -- o Workbench bloqueia DELETE sem WHERE no "safe mode"

-- ---------------------------------------------------------------------
-- 0) LIMPEZA (ordem: filhas -> pais)
-- ---------------------------------------------------------------------
DELETE FROM galeria;
DELETE FROM receita;
DELETE FROM loja;
DELETE FROM usuario;
ALTER TABLE galeria AUTO_INCREMENT = 1;
ALTER TABLE receita AUTO_INCREMENT = 1;
ALTER TABLE loja    AUTO_INCREMENT = 1;
ALTER TABLE usuario AUTO_INCREMENT = 1;

-- ---------------------------------------------------------------------
-- 1) USUARIOS
-- ---------------------------------------------------------------------
INSERT INTO usuario (id, nome, username, email, senha, foto_perfil, sexo, contato, aceita_termos, ativo, criado_em) VALUES
(1, 'Ayato', 'ayato', 'ayato@criarte.com', '$2a$12$XfjaWpG8cpEUH/ZEAqYnbONbJMflARkK8lciEZJzR2RUFGkVSJVoy', 'uploads/1795787646644_Ayato.jpg', 'Prefiro não informar', '34999990001', TRUE, TRUE, '2026-11-27 10:54:06'),
(2, 'Erick', 'erick', 'erick@criarte.com', '$2a$12$ZSnrwxvX7g2CpMctBcJu4ecGGqppqZqtvq5WwOeVg4oml3.aEo.12', 'uploads/1795787696279_Erick.jpeg', 'Prefiro não informar', '34999990002', TRUE, TRUE, '2026-11-27 10:54:56'),
(3, 'Luis Felipe', 'luisfelipe', 'luisfelipe@criarte.com', '$2a$12$.bfhASG/CjgBy/ZcSaWz7.2h2KxkCPb.ePZoHeOCXBzuHB32CsAk6', 'uploads/1795787735240_Luis_Felipe.jpg', 'Prefiro não informar', '34999990003', TRUE, TRUE, '2026-11-27 10:55:35'),
(4, 'Maria Rita', 'mariarita', 'mariarita@criarte.com', '$2a$12$AZMo.vzbZhgNLPEMLU5eHOXWVisYThIkb/mxdJG2bdiJx4VDjwCui', 'uploads/1795787792439_Maria_Rita.jpeg', 'Feminino', '34999990004', TRUE, TRUE, '2026-11-27 10:56:32'),
(5, 'Murilo', 'murilo', 'murilo@criarte.com', '$2a$12$tbfg/oocXjlktCzitnIe2OxliS8LfHAOu.h6FedbYd0d3QEojojui', 'uploads/1795787827430_Murilo.jpg', 'Masculino', '34999990005', TRUE, TRUE, '2026-11-27 10:57:07');

-- ---------------------------------------------------------------------
-- 2) LOJAS (1:1 com usuario)
-- ---------------------------------------------------------------------
INSERT INTO loja (id, usuario_id, nome, descricao, foto_perfil, ativo, criado_em) VALUES
(1, 1, 'Ateliê Ayato', 'Peças de cerâmica e esculturas feitas à mão.', 'uploads/1795788168125_loja1_atelie_ayato.png', TRUE, '2026-11-27 11:02:48'),
(2, 2, 'Erick Costuras', 'Costura criativa e reaproveitamento de tecidos.', 'uploads/1795788215439_loja2_erick_costuras.png', TRUE, '2026-11-27 11:03:35'),
(3, 3, 'Fios do Luis', 'Tricô e crochê para iniciantes e intermediários.', 'uploads/1795788241992_loja3_fios_do_luis.png', TRUE, '2026-11-27 11:04:01'),
(4, 4, 'Ponto da Maria Rita', 'Bordados livres e amigurumis.', 'uploads/1795788281156_loja4_ponto_maria_rita.png', TRUE, '2026-11-27 11:04:41'),
(5, 5, 'Murilo Arte & Traço', 'Desenho, ilustração e pintura.', 'uploads/1795788304032_loja5_murilo_arte_traco.png', TRUE, '2026-11-27 11:05:04');

-- ---------------------------------------------------------------------
-- 3) RECEITAS (1:N com usuario)
-- ---------------------------------------------------------------------
INSERT INTO receita (id, usuario_id, codigo, nome, tipo, preco, descricao, resumo, materiais, url_video, url_pdf, criado_em) VALUES
(1, 1, 'FI2I1', 'Vaso de cerâmica rústico', 'Cerâmica', 19.90, 'Passo a passo para modelar um vaso rústico com a técnica de rolinhos.', 'Vaso modelado com rolinhos de argila.', 'Argila, estecas, esponja, água', 'https://www.youtube.com/watch?v=Bu7nluhenv8', 'uploads/1795789791918_REC001_vaso.pdf', '2026-11-27 11:29:51'),
(2, 1, 'KGAV5', 'Mini escultura de gato', 'Escultura', 32.99, 'Escultura pequena de gato em argila de secagem ao ar.', 'Gatinho de argila para decorar.', 'Argila de secagem ao ar, palito, tinta acrílica', '', NULL, '2026-11-27 11:34:14'),
(3, 2, 'WRVQV', 'Ecobag de tecido reaproveitado', 'Costura', 9.99, 'Ecobag costurada a partir de retalhos e calça jeans usada.', 'Ecobag sustentável com retalhos.', 'Jeans usado, linha, agulha, tesoura', 'https://www.youtube.com/watch?v=fpzm_JZW23I', 'uploads/1795790134835_REC004_ecobag.pdf', '2026-11-27 11:35:34'),
(4, 2, 'S3THP', 'Necessaire com zíper', 'Costura', 12.99, 'Necessaire forrada com zíper, ideal para quem já domina o básico.', 'Necessaire forrada com zíper.', 'Tecido, forro, zíper 20 cm, máquina de costura', '', NULL, '2026-11-27 11:36:19'),
(5, 3, 'VVJS0', 'Cachecol de tricô básico', 'Tricô', 22.90, 'Cachecol em ponto meia e ponto tricô, ótimo para iniciantes.', 'Primeiro projeto de tricô.', 'Lã 200 g, agulhas 6 mm', 'https://www.youtube.com/watch?v=Te1uPneI8bk', 'uploads/1795790239071_REC007_cachecol.pdf', '2026-11-27 11:37:19'),
(6, 3, 'FWUAM', 'Gorro de tricô canelado', 'Tricô', 64.90, 'Gorro em ponto canelado com acabamento em pompom.', 'Gorro canelado com pompom.', 'Lã 150 g, agulha circular 5 mm', '', NULL, '2026-11-27 11:38:14'),
(7, 4, 'YN38N', 'Blusa de crochê', 'Crochê', 37.90, 'Blusa cropped em crochê com ponto leque.', 'Blusa cropped em ponto leque.', 'Linha de algodão 300 g, agulha 3,5 mm', 'https://www.youtube.com/watch?v=aAl1V_oBu0E', 'uploads/1795790362709_REC010_blusa.pdf', '2026-11-27 11:39:22'),
(8, 4, 'A818Q', 'Urso de Amigurumi', 'Crochê', 5.99, 'Amigurumi com enchimento e olhos de segurança.', 'Amigurumi com olhos de segurança.', '1 novelo amigurumi cor canário, 1 novelo cor cereja, 1 novelo cor branco, 1 novelo cor preto, enchimento, agulha 2,5 mm', '', NULL, '2026-11-27 11:40:18'),
(9, 5, 'P2X80', 'Retrato a grafite', 'Desenho', 3.90, 'Técnicas de proporção e sombreamento para retratos a grafite.', 'Retrato realista a grafite.', 'Lápis 2B, 4B e 6B, esfuminho, papel 180 g', 'https://www.youtube.com/watch?v=oSKtTQRfl80', 'uploads/1795790495068_REC013_retrato.pdf', '2026-11-27 11:41:35'),
(10, 5, '37GB0', 'Aquarela de paisagem', 'Desenho', 45.99, 'Paisagem em aquarela com técnica molhado no molhado.', 'Paisagem em aquarela.', 'Aquarela, pincéis redondos, papel 300 g', '', NULL, '2026-11-27 11:42:15');

-- ---------------------------------------------------------------------
-- 4) GALERIA (1:N com receita)
-- ---------------------------------------------------------------------
INSERT INTO galeria (id, receita_id, url_imagem) VALUES
(1, 1, 'uploads/1795791509811_79100_receita01_vaso_1_materiais.png'),
(2, 1, 'uploads/1795791509813_36600_receita01_vaso_2_rolinhos.png'),
(3, 1, 'uploads/1795791509813_44700_receita01_vaso_3_pronto.png'),
(4, 2, 'uploads/1795791520245_54400_receita02_gato_pronto.png'),
(5, 3, 'uploads/1795791534054_4400_receita04_ecobag_1_materiais.png'),
(6, 3, 'uploads/1795791534054_19600_receita04_ecobag_2_costura.png'),
(7, 3, 'uploads/1795791534055_46200_receita04_ecobag_3_pronto.png'),
(8, 4, 'uploads/1795791543497_56600_receita05_necessaire_pronto.png'),
(9, 5, 'uploads/1795791558213_69900_receita07_cachecol_1_materiais.png'),
(10, 5, 'uploads/1795791558213_71400_receita07_cachecol_2_tricotando.png'),
(11, 5, 'uploads/1795791558214_95100_receita07_cachecol_3_pronto.png'),
(12, 6, 'uploads/1795791568344_81400_receita08_gorro_pronto.png'),
(13, 7, 'uploads/1795791581780_38400_receita10_blusa_1_materiais.png'),
(14, 7, 'uploads/1795791581781_23700_receita10_blusa_2_ponto_leque.png'),
(15, 7, 'uploads/1795791581781_87700_receita10_blusa_3_pronta.png'),
(16, 8, 'uploads/1795791591643_98900_receita11_amigurumi_pronto.png'),
(17, 9, 'uploads/1795791607051_62200_receita13_retrato_1_materiais.png'),
(18, 9, 'uploads/1795791607052_15300_receita13_retrato_2_guias.png'),
(19, 9, 'uploads/1795791607052_25500_receita13_retrato_3_pronto.png'),
(20, 10, 'uploads/1795791619976_31600_receita14_aquarela_pronta.png');

-- ---------------------------------------------------------------------
-- 5) VINICIUS (mesmo conteudo de dados_vinicius/dados_teste.sql)
--    O codigo das receitas e gerado pelo banco (trigger).
-- ---------------------------------------------------------------------
INSERT INTO usuario (nome, username, email, senha, sexo, contato, foto_perfil, aceita_termos) VALUES
('Vinicius', 'vinicius', 'vinicius@criarte.com', '$2a$12$KItIclPh8mKtr/Xc0iMZ/ODhHHTB9Gh4c.kJAho2XFAzeeVxAHvS2', 'Outro', '34999990006', 'uploads/Vinicius.jpeg', TRUE);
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

UPDATE criarte.usuario
SET tipo = 'ADMIN'
WHERE username = 'ayato';

SET SQL_SAFE_UPDATES = 1;

-- ---------------------------------------------------------------------
-- 6) CONFERENCIA (esperado: 6 usuarios, 6 lojas, 12 receitas, 24 imagens)
-- ---------------------------------------------------------------------
SELECT (SELECT COUNT(*) FROM usuario) AS usuarios,
       (SELECT COUNT(*) FROM loja)    AS lojas,
       (SELECT COUNT(*) FROM receita) AS receitas,
       (SELECT COUNT(*) FROM galeria) AS imagens;

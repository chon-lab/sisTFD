-- phpMyAdmin SQL Dump
-- version 3.3.9
-- http://www.phpmyadmin.net
--
-- Servidor: localhost
-- Tempo de Geração: Jun 27, 2016 as 04:09 AM
-- Versão do Servidor: 5.5.8
-- Versão do PHP: 5.3.5

SET SQL_MODE="NO_AUTO_VALUE_ON_ZERO";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

--
-- Banco de Dados: `sistfd`
--

-- --------------------------------------------------------

--
-- Estrutura da tabela `administrador`
--

CREATE TABLE IF NOT EXISTS `administrador` (
  `id_servidor` bigint(20) NOT NULL,
  PRIMARY KEY (`id_servidor`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `administrador`
--

INSERT INTO `administrador` (`id_servidor`) VALUES
(2);

-- --------------------------------------------------------

--
-- Estrutura da tabela `agendamento`
--

CREATE TABLE IF NOT EXISTS `agendamento` (
  `id_agendamento` bigint(20) NOT NULL,
  `dataAgendamento` date NOT NULL,
  `observacao` varchar(255) DEFAULT NULL,
  `id_servidor` bigint(20) NOT NULL,
  `id_tm` bigint(20) NOT NULL,
  `id_unidadeSaude` bigint(20) NOT NULL,
  PRIMARY KEY (`id_agendamento`),
  KEY `FK5ev1s7bypg11q71410mm1uwit` (`id_servidor`),
  KEY `FK66vpywlmt3llmyo1k7jiwa896` (`id_tm`),
  KEY `FKpiyvdee5bhqe7lkthy0jlueg7` (`id_unidadeSaude`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `agendamento`
--

INSERT INTO `agendamento` (`id_agendamento`, `dataAgendamento`, `observacao`, `id_servidor`, `id_tm`, `id_unidadeSaude`) VALUES
(9, '2016-08-24', 'teste', 1, 6, 8),
(13, '2016-06-30', 'teste', 1, 6, 8);

-- --------------------------------------------------------

--
-- Estrutura da tabela `agendamentotm`
--

CREATE TABLE IF NOT EXISTS `agendamentotm` (
  `hora` varchar(255) NOT NULL,
  `origemAgendamento` varchar(255) NOT NULL,
  `id_agendamento` bigint(20) NOT NULL,
  PRIMARY KEY (`id_agendamento`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `agendamentotm`
--

INSERT INTO `agendamentotm` (`hora`, `origemAgendamento`, `id_agendamento`) VALUES
('09:50', 'oficio', 9);

-- --------------------------------------------------------

--
-- Estrutura da tabela `agendamentotransporte`
--

CREATE TABLE IF NOT EXISTS `agendamentotransporte` (
  `acompanhante` varchar(255) NOT NULL,
  `dataSolicitacao` date NOT NULL,
  `id_agendamento` bigint(20) NOT NULL,
  PRIMARY KEY (`id_agendamento`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `agendamentotransporte`
--

INSERT INTO `agendamentotransporte` (`acompanhante`, `dataSolicitacao`, `id_agendamento`) VALUES
('sim', '2016-06-27', 13);

-- --------------------------------------------------------

--
-- Estrutura da tabela `atendente`
--

CREATE TABLE IF NOT EXISTS `atendente` (
  `id_servidor` bigint(20) NOT NULL,
  PRIMARY KEY (`id_servidor`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `atendente`
--

INSERT INTO `atendente` (`id_servidor`) VALUES
(1);

-- --------------------------------------------------------

--
-- Estrutura da tabela `hibernate_sequence`
--

CREATE TABLE IF NOT EXISTS `hibernate_sequence` (
  `next_val` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `hibernate_sequence`
--

INSERT INTO `hibernate_sequence` (`next_val`) VALUES
(14),
(14),
(14),
(14),
(14),
(14),
(14),
(14),
(14);

-- --------------------------------------------------------

--
-- Estrutura da tabela `notafiscal`
--

CREATE TABLE IF NOT EXISTS `notafiscal` (
  `id_notafiscal` bigint(20) NOT NULL,
  `dataDespesa` date NOT NULL,
  `tipoDespesa` varchar(255) NOT NULL,
  `valor` float NOT NULL,
  `reembolso_ID` bigint(20) NOT NULL,
  PRIMARY KEY (`id_notafiscal`),
  KEY `FKd6k0sl899tuihg6ovu409j4wr` (`reembolso_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `notafiscal`
--

INSERT INTO `notafiscal` (`id_notafiscal`, `dataDespesa`, `tipoDespesa`, `valor`, `reembolso_ID`) VALUES
(11, '2016-06-15', 'hospedagem', 200, 10),
(12, '2016-06-13', 'transporte', 50, 10);

-- --------------------------------------------------------

--
-- Estrutura da tabela `paciente`
--

CREATE TABLE IF NOT EXISTS `paciente` (
  `id_paciente` bigint(20) NOT NULL,
  `CEP` varchar(255) NOT NULL,
  `CNS` varchar(255) NOT NULL,
  `CPF` varchar(255) DEFAULT NULL,
  `bairro` varchar(255) NOT NULL,
  `complemento` varchar(255) DEFAULT NULL,
  `dataCadastro` date NOT NULL,
  `dataNascimento` date NOT NULL,
  `endereco` varchar(255) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `nomeMae` varchar(255) NOT NULL,
  `nomePai` varchar(255) NOT NULL,
  `numero` varchar(255) NOT NULL,
  `sexo` char(1) NOT NULL,
  PRIMARY KEY (`id_paciente`),
  UNIQUE KEY `UK_pawy4a12pvixkc7sab8awdhjv` (`CNS`),
  UNIQUE KEY `UK_q2ukesm5gsup1s708wpogf75m` (`nome`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `paciente`
--

INSERT INTO `paciente` (`id_paciente`, `CEP`, `CNS`, `CPF`, `bairro`, `complemento`, `dataCadastro`, `dataNascimento`, `endereco`, `nome`, `nomeMae`, `nomePai`, `numero`, `sexo`) VALUES
(3, '89898-098', '878.947.829.7489.32', '789.789.789-70', 'teste', '', '2016-06-27', '1989-11-09', 'Teste teste', 'Tielle Alexandre', 'Tielle Alexandre', 'Tielle Alexandre', 's/n', 'F');

-- --------------------------------------------------------

--
-- Estrutura da tabela `parametrosconfiguracao`
--

CREATE TABLE IF NOT EXISTS `parametrosconfiguracao` (
  `id_pConfiguracao` bigint(20) NOT NULL,
  `qtdMaxPassageiros` int(11) NOT NULL,
  `valorMaximoReembolso` float NOT NULL,
  PRIMARY KEY (`id_pConfiguracao`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `parametrosconfiguracao`
--


-- --------------------------------------------------------

--
-- Estrutura da tabela `reembolso`
--

CREATE TABLE IF NOT EXISTS `reembolso` (
  `id_reembolso` bigint(20) NOT NULL,
  `acompanhante` varchar(255) NOT NULL,
  `dataSolicitacao` date NOT NULL,
  `valorTotal` float NOT NULL,
  `paciente_id` bigint(20) NOT NULL,
  `tm_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id_reembolso`),
  KEY `FK4pvkkefj9k51c9q74bt98iflf` (`paciente_id`),
  KEY `FKg1r3m1hq1h0mj1qmrhbs2p5tc` (`tm_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `reembolso`
--

INSERT INTO `reembolso` (`id_reembolso`, `acompanhante`, `dataSolicitacao`, `valorTotal`, `paciente_id`, `tm_id`) VALUES
(10, 'sim', '2016-06-27', 250, 3, 6);

-- --------------------------------------------------------

--
-- Estrutura da tabela `servidor`
--

CREATE TABLE IF NOT EXISTS `servidor` (
  `id_servidor` bigint(20) NOT NULL,
  `login` varchar(255) NOT NULL,
  `matricula` varchar(255) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `senha` varchar(255) NOT NULL,
  PRIMARY KEY (`id_servidor`),
  UNIQUE KEY `UK_hxdccag5vdrj86swmttodmajb` (`login`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `servidor`
--

INSERT INTO `servidor` (`id_servidor`, `login`, `matricula`, `nome`, `senha`) VALUES
(1, 'Tielle', '867866-0', 'TielleSA', '123456'),
(2, 'TielleSA', '6426374-9', 'Tielle sa', '123456');

-- --------------------------------------------------------

--
-- Estrutura da tabela `telefone`
--

CREATE TABLE IF NOT EXISTS `telefone` (
  `id_telefone` bigint(20) NOT NULL,
  `numero` varchar(255) NOT NULL,
  `tipo` varchar(255) NOT NULL,
  `paciente_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id_telefone`),
  KEY `FK3u8rh792itqwtj2qxg1de9u34` (`paciente_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `telefone`
--

INSERT INTO `telefone` (`id_telefone`, `numero`, `tipo`, `paciente_id`) VALUES
(4, '(22) 87897-8978', 'celular', 3),
(5, '(22) 68968-9780', 'outros', 3);

-- --------------------------------------------------------

--
-- Estrutura da tabela `tratamentomedico`
--

CREATE TABLE IF NOT EXISTS `tratamentomedico` (
  `id_tm` bigint(20) NOT NULL,
  `dataSolicitacao` date NOT NULL,
  `diagnosticoProvavel` varchar(255) NOT NULL,
  `especialidade` varchar(255) NOT NULL,
  `examesRealizados` varchar(255) NOT NULL,
  `medicoSolicitante` varchar(255) NOT NULL,
  `numeroTFD` varchar(255) NOT NULL,
  `patologiaMonitorada` varchar(255) NOT NULL,
  `status` varchar(255) NOT NULL,
  `tratamentoIndicado` varchar(255) NOT NULL,
  `paciente_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id_tm`),
  UNIQUE KEY `UK_4kkl7x8pv7ltm5uso66er2r6n` (`numeroTFD`),
  KEY `FKl9tn0dq1nmspgyv443ybnn3sv` (`paciente_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `tratamentomedico`
--

INSERT INTO `tratamentomedico` (`id_tm`, `dataSolicitacao`, `diagnosticoProvavel`, `especialidade`, `examesRealizados`, `medicoSolicitante`, `numeroTFD`, `patologiaMonitorada`, `status`, `tratamentoIndicado`, `paciente_id`) VALUES
(6, '2016-06-27', 'teste', 'cardiologista', 'teste', 'teste', '200/2016', 'nenhuma', 'agendado', 'teste', 3),
(7, '2016-06-27', 'teste', 'dermatologista', 'teste', 'teste', '300/2016', 'nenhuma', 'aguardando agendamento', 'teste', 3);

-- --------------------------------------------------------

--
-- Estrutura da tabela `unidadesaude`
--

CREATE TABLE IF NOT EXISTS `unidadesaude` (
  `id_unidadeSaude` bigint(20) NOT NULL,
  `bairro` varchar(255) NOT NULL,
  `cep` varchar(255) NOT NULL,
  `complemento` varchar(255) DEFAULT NULL,
  `endereco` varchar(255) NOT NULL,
  `estado` varchar(255) NOT NULL,
  `municipio` varchar(255) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `numero` varchar(255) NOT NULL,
  PRIMARY KEY (`id_unidadeSaude`),
  UNIQUE KEY `UK_dv3h7bpbi6mspa449hxfc7t28` (`nome`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `unidadesaude`
--

INSERT INTO `unidadesaude` (`id_unidadeSaude`, `bairro`, `cep`, `complemento`, `endereco`, `estado`, `municipio`, `nome`, `numero`) VALUES
(8, 'teste', '70978-097', '', 'teste teste', 'es', 'teste', 'H. Lagoa', '8');

--
-- Restrições para as tabelas dumpadas
--

--
-- Restrições para a tabela `administrador`
--
ALTER TABLE `administrador`
  ADD CONSTRAINT `FKcpoaibmcpgwodosmqg0faeaxj` FOREIGN KEY (`id_servidor`) REFERENCES `servidor` (`id_servidor`);

--
-- Restrições para a tabela `agendamento`
--
ALTER TABLE `agendamento`
  ADD CONSTRAINT `FKpiyvdee5bhqe7lkthy0jlueg7` FOREIGN KEY (`id_unidadeSaude`) REFERENCES `unidadesaude` (`id_unidadeSaude`),
  ADD CONSTRAINT `FK5ev1s7bypg11q71410mm1uwit` FOREIGN KEY (`id_servidor`) REFERENCES `servidor` (`id_servidor`),
  ADD CONSTRAINT `FK66vpywlmt3llmyo1k7jiwa896` FOREIGN KEY (`id_tm`) REFERENCES `tratamentomedico` (`id_tm`);

--
-- Restrições para a tabela `agendamentotm`
--
ALTER TABLE `agendamentotm`
  ADD CONSTRAINT `FK92810p96riduj3fscxoyfrsj` FOREIGN KEY (`id_agendamento`) REFERENCES `agendamento` (`id_agendamento`);

--
-- Restrições para a tabela `agendamentotransporte`
--
ALTER TABLE `agendamentotransporte`
  ADD CONSTRAINT `FK3vru9qj4wr19cw2r5i2abkuh4` FOREIGN KEY (`id_agendamento`) REFERENCES `agendamento` (`id_agendamento`);

--
-- Restrições para a tabela `atendente`
--
ALTER TABLE `atendente`
  ADD CONSTRAINT `FKja5hr6w1h3m49cyg9xdxef4f9` FOREIGN KEY (`id_servidor`) REFERENCES `servidor` (`id_servidor`);

--
-- Restrições para a tabela `notafiscal`
--
ALTER TABLE `notafiscal`
  ADD CONSTRAINT `FKd6k0sl899tuihg6ovu409j4wr` FOREIGN KEY (`reembolso_ID`) REFERENCES `reembolso` (`id_reembolso`);

--
-- Restrições para a tabela `reembolso`
--
ALTER TABLE `reembolso`
  ADD CONSTRAINT `FKg1r3m1hq1h0mj1qmrhbs2p5tc` FOREIGN KEY (`tm_id`) REFERENCES `tratamentomedico` (`id_tm`),
  ADD CONSTRAINT `FK4pvkkefj9k51c9q74bt98iflf` FOREIGN KEY (`paciente_id`) REFERENCES `paciente` (`id_paciente`);

--
-- Restrições para a tabela `telefone`
--
ALTER TABLE `telefone`
  ADD CONSTRAINT `FK3u8rh792itqwtj2qxg1de9u34` FOREIGN KEY (`paciente_id`) REFERENCES `paciente` (`id_paciente`);

--
-- Restrições para a tabela `tratamentomedico`
--
ALTER TABLE `tratamentomedico`
  ADD CONSTRAINT `FKl9tn0dq1nmspgyv443ybnn3sv` FOREIGN KEY (`paciente_id`) REFERENCES `paciente` (`id_paciente`);

package cederj.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.hibernate.service.spi.ServiceException;

import cederj.entity.Paciente;
import cederj.entity.TratamentoMedico;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class GeracaoArquivoService {

	static Font fonteCabecalho = new Font(Font.FontFamily.COURIER, 15,
			Font.BOLD, new BaseColor(0, 0, 128));
	static Font fontePadrao = new Font(Font.FontFamily.TIMES_ROMAN, 12);
	static Font negrito = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD);

	public GeracaoArquivoService() {

	}

	public void gerarTMPorPaciente(Paciente paciente) {
		Document documento = new Document();
		try {

			File arq = new File(this.defineDiretorio());
			if (!arq.exists()) {
				arq.mkdirs();
			}
			PdfWriter.getInstance(documento, new FileOutputStream(this
					.defineDiretorio()
					+ "TratamentosMedicosPorPaciente.pdf"));
			documento.open();

			Paragraph titulo1 = new Paragraph(
					"Programa de Tratamento Fora de Domicílio de Nova Friburgo");
			titulo1.setAlignment(Element.ALIGN_CENTER);
			titulo1.add(new Paragraph("  "));
			Paragraph titulo = new Paragraph(
					"Relatório: Tratamentos médicos solicitados por um paciente",
					fonteCabecalho);
			titulo.setAlignment(Element.ALIGN_CENTER);
			titulo.add(new Paragraph("  "));
			titulo.add(new Paragraph("  "));
			documento.add(titulo1);
			documento.add(titulo);

			documento.add(new Paragraph("Dados do Paciente", fonteCabecalho));
			documento.add(new Paragraph("Paciente:   " + paciente.getNome()));
			documento.add(new Paragraph("Mãe:      " + paciente.getNomeMae()));
			documento.add(new Paragraph("CNS:   " + paciente.getCNS()));
			documento.add(new Paragraph("  "));
			documento.add(new Paragraph("  "));

			documento.add(new Paragraph("Tratamentos Solicitados",
					fonteCabecalho));
			documento.add(new Paragraph("  "));

			PdfPTable table = new PdfPTable(3);
			Paragraph p1 = new Paragraph("Número TFD", negrito);
			PdfPCell col1 = new PdfPCell(p1);
			col1.setBackgroundColor(new BaseColor(128, 128, 128));

			Paragraph p2 = new Paragraph("Tratamento Médico Indicado", negrito);
			PdfPCell col2 = new PdfPCell(p2);
			col2.setBackgroundColor(new BaseColor(128, 128, 128));

			Paragraph p3 = new Paragraph("Status", negrito);
			PdfPCell col3 = new PdfPCell(new Paragraph(p3));
			col3.setBackgroundColor(new BaseColor(128, 128, 128));

			table.addCell(col1);
			table.addCell(col2);
			table.addCell(col3);

			List<TratamentoMedico> listaTratamento = paciente.getListaTM();
			Iterator<TratamentoMedico> iTratamento = listaTratamento.iterator();
			while (iTratamento.hasNext()) {
				TratamentoMedico tm = iTratamento.next();

				Paragraph p4 = new Paragraph(tm.getNumeroTFD(), fontePadrao);
				table.addCell(new PdfPCell(p4));

				Paragraph p5 = new Paragraph(tm.getTratamentoIndicado(),
						fontePadrao);
				table.addCell(new PdfPCell(p5));

				Paragraph p6 = new Paragraph(tm.getStatus(), fontePadrao);
				table.addCell(new PdfPCell(p6));

			}

			documento.add(table);

		} catch (DocumentException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			documento.close();

		}

	}

	public void gerarTMPorSatus(List<TratamentoMedico> listaTM) {
		Document documento = new Document();
		try {

			File arq = new File(this.defineDiretorio());
			if (!arq.exists()) {
				arq.mkdirs();
			}
			PdfWriter.getInstance(documento, new FileOutputStream(this
					.defineDiretorio()
					+ "TMAguardando.pdf"));
			documento.open();

			Paragraph titulo1 = new Paragraph(
					"Programa de Tratamento Fora de Domicílio de Nova Friburgo");
			titulo1.setAlignment(Element.ALIGN_CENTER);
			titulo1.add(new Paragraph("  "));
			Paragraph titulo = new Paragraph(
					"Relatório: Tratamentos médicos aguardando agendamento.",
					fonteCabecalho);
			titulo.setAlignment(Element.ALIGN_CENTER);
			titulo.add(new Paragraph("  "));
			titulo.add(new Paragraph("  "));
			documento.add(titulo1);
			documento.add(titulo);

			PdfPTable table = new PdfPTable(4);
			Paragraph p1 = new Paragraph("Número TFD", negrito);
			PdfPCell col1 = new PdfPCell(p1);
			col1.setBackgroundColor(new BaseColor(128, 128, 128));

			Paragraph p2 = new Paragraph("Tratamento Médico Indicado", negrito);
			PdfPCell col2 = new PdfPCell(p2);
			col2.setBackgroundColor(new BaseColor(128, 128, 128));

			Paragraph p3 = new Paragraph("Diagnóstico Provável", negrito);
			PdfPCell col3 = new PdfPCell(new Paragraph(p3));
			col3.setBackgroundColor(new BaseColor(128, 128, 128));

			Paragraph p4 = new Paragraph("Especialidade", negrito);
			PdfPCell col4 = new PdfPCell(new Paragraph(p4));
			col4.setBackgroundColor(new BaseColor(128, 128, 128));

			table.addCell(col1);
			table.addCell(col2);
			table.addCell(col3);
			table.addCell(col4);

			Iterator<TratamentoMedico> iTratamento = listaTM.iterator();
			while (iTratamento.hasNext()) {
				TratamentoMedico tm = iTratamento.next();

				Paragraph p5 = new Paragraph(tm.getNumeroTFD(), fontePadrao);
				table.addCell(new PdfPCell(p5));

				Paragraph p6 = new Paragraph(tm.getTratamentoIndicado(),
						fontePadrao);
				table.addCell(new PdfPCell(p6));

				Paragraph p7 = new Paragraph(tm.getDiagnosticoProvavel(),
						fontePadrao);
				table.addCell(new PdfPCell(p7));

				Paragraph p8 = new Paragraph(tm.getEspecialidade(), fontePadrao);
				table.addCell(new PdfPCell(p8));

			}

			documento.add(table);

		} catch (DocumentException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			documento.close();

		}

	}

	public String identificaSO() throws ServiceException {
		String sO_identificado;

		String SO = System.getProperty("os.name");
		if (SO.contains("Windows")) {
			sO_identificado = "W";
		} else {
			if (SO.contains("Linux")) {
				sO_identificado = "L";
			} else {
				throw new ServiceException("Sistema Operacional incompatível: "
						+ SO);
			}
		}
		return sO_identificado;
	}

	public String defineDiretorio() throws ServiceException {
		String SO;
		String diretorio;

		SO = this.identificaSO();
		if (SO.equals("W")) {
			diretorio = "C:\\SISTFD\\";
		} else {
			diretorio = "\\opt\\SISTFD\\";
		}
		return diretorio;
	}

}

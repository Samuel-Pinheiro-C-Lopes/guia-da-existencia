package io.github.samuelpinheiroclopes.guia_da_existencia.commands;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;

import org.xml.sax.SAXException;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;

public interface BibleReadCommand {
	public Bible read() throws ParserConfigurationException, SAXException, IOException, XPathExpressionException ;
}

package io.github.samuelpinheiroclopes.guia_da_existencia.commands;

import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Service;

@Service
public class BlivTRReadCommand extends BlivnReadCommand {
	public static final String BIBLE_NAME = "bliv-tr";
	public static final String RESOURCE_PATH = "src/main/resources/static/bliv-tr_osis.xml";

	public BlivTRReadCommand() throws XPathExpressionException {
		super();
	}

	@Override
	protected String getBibleName() { return BIBLE_NAME; }
	@Override
	protected String getResourcePath() { return RESOURCE_PATH; }
}

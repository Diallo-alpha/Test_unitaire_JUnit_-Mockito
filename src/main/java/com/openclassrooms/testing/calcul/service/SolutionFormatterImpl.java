package com.openclassrooms.testing.calcul.service;

import java.util.Locale;

import javax.inject.Named;

@Named
public class SolutionFormatterImpl implements SolutionFormatter {

	@Override
	public String format(int solution) {
		String formatted = String.format(Locale.FRENCH, "%,d", solution);
		// Java Locale.FRENCH peut produire un espace insécable étroit (\u202F).
		// Les tests attendent un espace insécable normal (\u00A0). On remplace donc.
		return formatted.replace('\u202F', '\u00A0');
	}
}

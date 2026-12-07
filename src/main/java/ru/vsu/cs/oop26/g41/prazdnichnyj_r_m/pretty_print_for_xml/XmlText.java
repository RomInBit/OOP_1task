package ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml;

public class XmlText implements XmlNode {
    private final String text;

    public XmlText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public void format(int indentLevel, StringBuilder sb) {
        sb.append(text.trim());
    }
}
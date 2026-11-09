package ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml;

import java.util.*;

interface XmlNode {
    void format(int indentLevel, StringBuilder sb);
}

class XmlText implements XmlNode {
    private final String text;

    public XmlText(String text) {
        this.text = text;
    }

    @Override
    public void format(int indentLevel, StringBuilder sb) {
        sb.append(text.trim());
    }
}

class XmlElement implements XmlNode {
    private final String name;
    private final Map<String, String> attributes = new LinkedHashMap<>();
    private final List<XmlNode> children = new ArrayList<>();

    public XmlElement(String name) {
        this.name = name;
    }

    public void addAttribute(String key, String value) {
        attributes.put(key, value);
    }

    public void addChild(XmlNode child) {
        children.add(child);
    }

    @Override
    public void format(int indentLevel, StringBuilder sb) {
        String indent = "    ".repeat(indentLevel);
        sb.append(indent).append("<").append(name);

        for (Map.Entry<String, String> entry : attributes.entrySet()) {
            sb.append(" ").append(entry.getKey()).append("=\"").append(entry.getValue()).append("\"");
        }

        if (children.isEmpty()) {
            sb.append("/>\n");
        } else if (children.size() == 1 && children.get(0) instanceof XmlText) {
            sb.append(">");
            children.get(0).format(0, sb);
            sb.append("</").append(name).append(">\n");
        } else {
            sb.append(">\n");
            for (XmlNode child : children) {
                child.format(indentLevel + 1, sb);
            }
            sb.append(indent).append("</").append(name).append(">\n");
        }
    }
}
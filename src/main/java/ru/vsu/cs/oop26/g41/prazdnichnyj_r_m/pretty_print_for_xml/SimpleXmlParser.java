package ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml;

public class SimpleXmlParser {
    private final String xml;
    private int index = 0;

    private SimpleXmlParser(String xml) {
        this.xml = xml.trim();
    }

    public static XmlElement parse(String xml) {
        if (xml == null || xml.trim().isEmpty()) {
            return null;
        }
        SimpleXmlParser parser = new SimpleXmlParser(xml);
        return parser.parseInternal();
    }

    private XmlElement parseInternal() {
        skipWhitespace();
        return parseElement();
    }

    private void skipWhitespace() {
        while (index < xml.length() && Character.isWhitespace(xml.charAt(index))) {
            index++;
        }
    }

    private XmlElement parseElement() {
        skipWhitespace();
        if (index >= xml.length() || xml.charAt(index) != '<') return null;
        index++;

        int nameStart = index;
        while (index < xml.length() && !Character.isWhitespace(xml.charAt(index)) && xml.charAt(index) != '>' && xml.charAt(index) != '/') {
            index++;
        }
        String tagName = xml.substring(nameStart, index);
        XmlElement element = new XmlElement(tagName);

        skipWhitespace();
        while (index < xml.length() && xml.charAt(index) != '>' && xml.charAt(index) != '/') {
            int attrNameStart = index;
            while (index < xml.length() && xml.charAt(index) != '=' && !Character.isWhitespace(xml.charAt(index))) {
                index++;
            }
            String attrName = xml.substring(attrNameStart, index);
            skipWhitespace();

            if (index < xml.length() && xml.charAt(index) == '=') {
                index++;
                skipWhitespace();
                char quote = xml.charAt(index);
                index++;
                int valStart = index;
                while (index < xml.length() && xml.charAt(index) != quote) {
                    index++;
                }
                String attrVal = xml.substring(valStart, index);
                index++;
                element.addAttribute(attrName, attrVal);
            }
            skipWhitespace();
        }

        if (index < xml.length() && xml.charAt(index) == '/') {
            index += 2;
            return element;
        }

        index++;

        // Читаем содержимое тега (детей или текст)
        while (index < xml.length()) {
            skipWhitespace();
            if (xml.startsWith("</", index)) {
                // Закрывающий тег текущего элемента — завершаем парсинг этого элемента
                index = xml.indexOf('>', index) + 1;
                break;
            } else if (xml.charAt(index) == '<') {
                // Вложенный элемент
                XmlElement child = parseElement();
                if (child != null) {
                    element.addChild(child);
                }
            } else {
                // Текст внутри тега
                int textStart = index;
                while (index < xml.length() && xml.charAt(index) != '<') {
                    index++;
                }
                String text = xml.substring(textStart, index);
                if (!text.trim().isEmpty()) {
                    element.addChild(new XmlText(text));
                }
            }
        }

        return element;
    }
}
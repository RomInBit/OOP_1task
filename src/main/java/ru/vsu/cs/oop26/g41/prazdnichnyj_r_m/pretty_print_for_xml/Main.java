package ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml;

public class Main {
    public static void main(String[] args) {
//        String uglyXml = "<catalog><book id=\"1\"><title>Java Programming</title><price>49.99</price></book><book id=\"2\"><title>Clean Code</title><price>39.99</price></book></catalog>";
//        String uglyXml = "<catalog shop=\"Main\"><book id=\"1\" class=\"triler\"><title>Java Programming</title><price>49.99</price><br/></book><book id=\"2\"><title>Clean Code</title><price>39.99</price></book></catalog>";
        String uglyXml = "<catalog shop=\"Main\">\n" +
                "    <book id=\"1\">\n" +
                "        <title>   Java Programming   </title>\n" +
                "          <price>49.99</price>\n" +
                "          <br/>\n" +
                "    </book>\n" +
                "    <book id=\"2\">\n" +
                "<title>Clean Code</title>\n" +
                "          <price>39.99</price>\n" +
                "    </book>\n" +
                "</catalog>";
        System.out.println("=== Исходный XML ===");
        System.out.println(uglyXml);

        // 1. Парсим своим парсером в свое хранилище (дерево классов)
        SimpleXmlParser parser = new SimpleXmlParser(uglyXml);
        XmlElement rootElement = parser.parse();

        // 2. Форматируем результат
        StringBuilder sb = new StringBuilder();
        if (rootElement != null) {
            rootElement.format(0, sb);
        }

        System.out.println("\n=== Отформатированный XML (Свой парсер и хранилище) ===");
        System.out.print(sb.toString());
    }
}
package org.example;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    private static final String URL = "https://docs.google.com/document/d/e/2PACX-1vSvM5gDlNvt7npYHhp_XfsJvuntUhq184By5xO_pA4b_gCWeXb6dM6ZxwN8rE6S4ghUsCj2VKR21oEP/pub";

    public static void main(String[] args) throws IOException {
        connectToGoogleDocs();
    }


    private static void connectToGoogleDocs() throws IOException {
        Document document = Jsoup.connect(Main.URL).get();
        Elements rows = document.select("table tr");
        ArrayList<int[]> coords = new ArrayList<>();
        ArrayList<Character> chars = new ArrayList<>();
        for (int i = 1; i < rows.size(); i++) {
            Element row = rows.get(i);
            Elements cells = row.select("td");

            String x = cells.get(0).text();
            String character = cells.get(1).text();
            String y = cells.get(2).text();

            coords.add(new int[]{Integer.parseInt(x), Integer.parseInt(y)});
            chars.add(character.charAt(0));
        }

        int maxY = 0, maxX = 0;
        for (int[] cord : coords) {
            int x = cord[0];
            int y = cord[1];
            if (maxX < x) {
                maxX = x;
            }
            if (maxY < y) {
                maxY = y;
            }
        }

        char[][] grid = new char[maxY + 1][maxX + 1];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                grid[i][j] = ' ';
            }
        }

        for (int i = 0; i < coords.size(); i++) {
            int x = coords.get(i)[0];
            int y = coords.get(i)[1];
            grid[y][x] = chars.get(i);
        }

        for (int i = maxY; i >= 0; i--) {
            System.out.println(new String(grid[i]));
        }
    }

    private static void helpWatchHtml(Document document) {
        String html = document.html();
        System.out.println(html);
    }
}

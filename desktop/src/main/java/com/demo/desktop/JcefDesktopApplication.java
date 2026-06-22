package com.demo.desktop;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import me.friwi.jcefmaven.CefAppBuilder;
import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.browser.CefBrowser;

public final class JcefDesktopApplication {
    private static final String DEFAULT_URL = "http://localhost:4200";

    private JcefDesktopApplication() {
    }

    public static void main(String[] args) throws Exception {
        String startUrl = System.getProperty("desktop.startUrl", DEFAULT_URL);

        CefAppBuilder builder = new CefAppBuilder();
        builder.getCefSettings().windowless_rendering_enabled = false;
        CefApp cefApp = builder.build();
        CefClient client = cefApp.createClient();
        CefBrowser browser = client.createBrowser(startUrl, false, false);

        SwingUtilities.invokeLater(() -> createWindow(browser, startUrl));
    }

    private static void createWindow(CefBrowser browser, String startUrl) {
        JFrame frame = new JFrame("JCEF Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.add(browser.getUIComponent(), BorderLayout.CENTER);
        frame.setSize(1280, 800);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        browser.loadURL(startUrl);
    }
}

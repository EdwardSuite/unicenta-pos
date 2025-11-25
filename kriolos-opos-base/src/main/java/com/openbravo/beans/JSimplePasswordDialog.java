/*
 * Copyright (C) 2025 KriolOS
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.openbravo.beans;

import java.awt.*;
import javax.swing.*;

/**
 * Simple password dialog using standard JPasswordField for keyboard input
 * 
 * @author KriolOS
 */
public class JSimplePasswordDialog extends JDialog {

    private static final long serialVersionUID = 1L;

    private JPasswordField passwordField;
    private JLabel messageLabel;
    private JButton okButton;
    private JButton cancelButton;
    private boolean accepted = false;

    public JSimplePasswordDialog(Frame parent, String title, String message, Icon icon) {
        super(parent, title, true);
        initComponents(message, icon);
    }

    public JSimplePasswordDialog(Dialog parent, String title, String message, Icon icon) {
        super(parent, title, true);
        initComponents(message, icon);
    }

    private void initComponents(String message, Icon icon) {
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        // Header panel with message and icon
        JPanel headerPanel = new JPanel(new BorderLayout(10, 0));
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        messageLabel = new JLabel(message);
        if (icon != null) {
            messageLabel.setIcon(icon);
        }
        messageLabel.setFont(messageLabel.getFont().deriveFont(Font.BOLD, 14f));
        headerPanel.add(messageLabel, BorderLayout.CENTER);

        // Password field panel
        JPanel passwordPanel = new JPanel(new BorderLayout(5, 5));
        passwordPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordField.setPreferredSize(new Dimension(280, 35));
        passwordField.addActionListener(e -> acceptPassword());

        passwordPanel.add(passwordField, BorderLayout.CENTER);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        cancelButton = new JButton();
        cancelButton.setIcon(new ImageIcon(getClass().getResource("/com/openbravo/images/cancel.png")));
        cancelButton.setPreferredSize(new Dimension(80, 45));
        cancelButton.setMargin(new Insets(8, 16, 8, 16));
        cancelButton.addActionListener(e -> cancelPassword());

        okButton = new JButton();
        okButton.setIcon(new ImageIcon(getClass().getResource("/com/openbravo/images/ok.png")));
        okButton.setPreferredSize(new Dimension(80, 45));
        okButton.setMargin(new Insets(8, 16, 8, 16));
        okButton.addActionListener(e -> acceptPassword());

        buttonPanel.add(cancelButton);
        buttonPanel.add(okButton);

        // Add panels to dialog
        add(headerPanel, BorderLayout.NORTH);
        add(passwordPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Set default button
        getRootPane().setDefaultButton(okButton);

        // Pack and center
        pack();
        setLocationRelativeTo(getParent());

        // Request focus for password field
        SwingUtilities.invokeLater(() -> passwordField.requestFocusInWindow());
    }

    private void acceptPassword() {
        accepted = true;
        setVisible(false);
        dispose();
    }

    private void cancelPassword() {
        accepted = false;
        setVisible(false);
        dispose();
    }

    public String getPassword() {
        if (accepted && passwordField.getPassword().length > 0) {
            return new String(passwordField.getPassword());
        }
        return null;
    }

    public static String showDialog(Component parent, String title, String message, Icon icon) {
        Window window = getWindow(parent);

        JSimplePasswordDialog dialog;
        if (window instanceof Frame) {
            dialog = new JSimplePasswordDialog((Frame) window, title, message, icon);
        } else {
            dialog = new JSimplePasswordDialog((Dialog) window, title, message, icon);
        }

        dialog.setVisible(true);
        return dialog.getPassword();
    }

    private static Window getWindow(Component parent) {
        if (parent == null) {
            return new JFrame();
        } else if (parent instanceof Frame || parent instanceof Dialog) {
            return (Window) parent;
        } else {
            return getWindow(parent.getParent());
        }
    }
}

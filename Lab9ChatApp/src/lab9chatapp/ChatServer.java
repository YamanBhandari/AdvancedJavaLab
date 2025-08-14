package lab9chatapp;

import java.io.*;
import java.net.*;
import javax.swing.*;

public class ChatServer extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private PrintWriter out;

    public ChatServer() {
        setTitle("Server Chat");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, "Center");

        inputField = new JTextField();
        add(inputField, "South");

        setVisible(true);

        try {
            ServerSocket serverSocket = new ServerSocket(12345);
            chatArea.append("Waiting for client...\n");
            Socket socket = serverSocket.accept();
            chatArea.append("Client connected.\n");

            out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            inputField.addActionListener(e -> {
                String msg = inputField.getText();
                out.println(msg);
                chatArea.append("Me: " + msg + "\n");
                inputField.setText("");
            });

            new Thread(() -> {
                String received;
                try {
                    while ((received = in.readLine()) != null) {
                        chatArea.append("Client: " + received + "\n");
                    }
                } catch (IOException ex) {
                    chatArea.append("Client disconnected.\n");
                }
            }).start();

        } catch (IOException e) {
            chatArea.append("Error: " + e.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        new ChatServer();
    }
}

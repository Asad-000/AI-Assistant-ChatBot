
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

    public class Artificial_Intelligence_Chatbot extends JFrame {

        private JTextArea chatArea;
        private JTextField inputField;
        private JButton sendButton;

        // Knowledge Base (Training Data)
        private static final Map<String, String> knowledgeBase = new HashMap<>();

        static {
            knowledgeBase.put("hello hi hey", "Hello! How can I assist you?");
            knowledgeBase.put("how are you", "I am fine. Thanks for asking!");
            knowledgeBase.put("your name", "I am SmartBot, your AI assistant.");
            knowledgeBase.put("java", "Java is an object-oriented programming language.");
            knowledgeBase.put("oop", "OOP includes Encapsulation, Inheritance, Polymorphism, Abstraction.");
            knowledgeBase.put("ai chatbot", "A chatbot simulates human conversation using AI or rules.");
            knowledgeBase.put("help", "You can ask about Java, AI, or general questions.");
            knowledgeBase.put("bye", "Goodbye! Have a great day.");
        }

        public Artificial_Intelligence_Chatbot () {
            setTitle("🤖 Smart AI AsadChatbot");
            setSize(550, 550);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLayout(new BorderLayout());

            // Chat Area
            chatArea = new JTextArea();
            chatArea.setEditable(false);
            chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
            add(new JScrollPane(chatArea), BorderLayout.CENTER);

            // Input Panel
            JPanel panel = new JPanel(new BorderLayout());
            inputField = new JTextField();
            sendButton = new JButton("Send");

            panel.add(inputField, BorderLayout.CENTER);
            panel.add(sendButton, BorderLayout.EAST);

            add(panel, BorderLayout.SOUTH);

            // Events
            sendButton.addActionListener(e -> handleInput());
            inputField.addActionListener(e -> handleInput());

            setVisible(true);

            // Welcome Message
            chatArea.append("Bot: Hello! I am AsadBot 🤖\n");
            chatArea.append("Bot: Ask me anything!\n\n");
        }

        // Handle User Input
        private void handleInput() {
            String userInput = inputField.getText().trim();
            if (userInput.isEmpty()) return;

            chatArea.append("You: " + userInput + "\n");
            inputField.setText("");

            // Typing effect
            chatArea.append("Bot: typing...\n");

            new javax.swing.Timer(700, new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    // Remove "typing..."
                    chatArea.setText(chatArea.getText().replace("Bot: typing...\n", ""));

                    String response = generateResponse(userInput);
                    chatArea.append("Bot: " + response + "\n\n");

                }
            }) {{
                setRepeats(false);
                start();
            }};
        }

        // Smart NLP Logic
        private String generateResponse(String input) {
            input = input.toLowerCase();

            for (Map.Entry<String, String> entry : knowledgeBase.entrySet()) {
                String[] keywords = entry.getKey().split(" ");

                for (String keyword : keywords) {
                    if (input.contains(keyword)) {
                        return entry.getValue();
                    }
                }
            }

            // Fallback responses
            String[] fallback = {
                    "I didn't understand that. Try asking differently.",
                    "Can you rephrase your question?",
                    "I am still learning. Ask something simple.",
                    "Interesting! But I don't know that yet."
            };

            return fallback[new Random().nextInt(fallback.length)];
        }

        public static void main(String[] args) {
            new Artificial_Intelligence_Chatbot();
        }
    }
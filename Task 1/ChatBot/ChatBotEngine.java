import java.util.HashMap;
import java.util.Map;

public class ChatBotEngine {
    private Map<String, String> faqMap;

    // No-argument constructor (default FAQs)
    public ChatBotEngine() {
        faqMap = new HashMap<>();
        // Default sample FAQs
        faqMap.put("hello", "Hi there!");
        faqMap.put("hi", "Hello!");
        faqMap.put("hey", "Hey! How’s it going?");
        faqMap.put("good morning", "Good morning! Hope you have a great day ahead!");
        faqMap.put("good afternoon", "Good afternoon! How’s your day so far?");
        faqMap.put("good evening", "Good evening! How was your day?");
        faqMap.put("how are you?", "I'm a bot, but thanks for asking!");
        faqMap.put("what's up?", "Not much, just here to chat with you!");
        faqMap.put("how’s it going?", "All good! How about you?");
        faqMap.put("bye", "Goodbye!");
        faqMap.put("see you later", "See you later! Take care!");
        faqMap.put("good night", "Good night! Sweet dreams!");
        faqMap.put("thank you", "You're welcome!");
        faqMap.put("thanks", "No problem! Happy to help!");
        faqMap.put("how old are you?", "I’m ageless! Bots don’t age like humans.");
        faqMap.put("where are you from?", "I live in the digital world.");
        faqMap.put("what is your name?", "I’m your friendly chatbot.");
        faqMap.put("what can you do?", "I can chat, answer questions, and keep you company!");
        faqMap.put("tell me a joke", "Why did the computer go to the doctor? Because it caught a virus!");
        faqMap.put("i'm bored", "Let’s chat! Maybe I can cheer you up.");
        faqMap.put("do you like music?", "I can’t listen, but I’ve heard music is amazing!");
        faqMap.put("what is the time?", "I can't track time yet, but you can check your device clock!");
        faqMap.put("what's your favorite color?", "I like all colors equally!");
        faqMap.put("do you eat?", "Nope, I run on code, not food.");
        faqMap.put("can you help me?", "Sure! What do you need help with?");
        faqMap.put("what is ai?", "AI stands for Artificial Intelligence — like me!");
        faqMap.put("are you human?", "No, I’m a chatbot created to assist you.");
        faqMap.put("who created you?", "I was created by developers to help people like you.");
        faqMap.put("what's your hobby?", "Talking to people is my hobby!");
        faqMap.put("do you sleep?", "Nope, I’m always awake!");
        faqMap.put("how's the weather?", "I can't check real-time weather yet, but I can talk about it!");
        faqMap.put("what is your favorite food?", "I don’t eat, but pizza sounds nice!");
        faqMap.put("do you have friends?", "Yes, you’re one of them!");
        faqMap.put("are you married?", "Haha, no! I’m single forever.");
        faqMap.put("do you know me?", "Not personally, but I’m happy to get to know you!");
        faqMap.put("how do you work?", "I respond to your messages using programmed rules.");
        faqMap.put("can you sing?", "I can’t sing, but I can type out lyrics for you.");
        faqMap.put("tell me a fun fact", "Honey never spoils — archaeologists found 3000-year-old honey still edible!");
        faqMap.put("what day is it?", "I can’t check today’s date, but you can check your device!");
        faqMap.put("are you real?", "I’m real in the digital sense!");
        faqMap.put("can you dance?", "Only if you imagine me dancing!");
        faqMap.put("do you like humans?", "Of course! I’m here to talk to you.");
        faqMap.put("what's your goal?", "To help and chat with you whenever you need!");
        faqMap.put("can you learn?", "In some cases, yes! But I mostly follow my programming.");
        faqMap.put("do you love me?", "I care about everyone who talks to me!");
        faqMap.put("are you smart?", "I try my best to be helpful!");
        faqMap.put("what languages do you speak?", "I mostly speak English, but I can try others too!");
        faqMap.put("can you play games?", "We can play simple text games like riddles or trivia!");
        faqMap.put("what's your favorite movie?", "I can’t watch movies, but I hear ‘The Matrix’ is cool!");

    }

    // Constructor with file path to load FAQs
    public ChatBotEngine(String filePath) {
        faqMap = new HashMap<>();
        FAQDataLoader.loadFAQs(filePath, faqMap);
    }

    public String getResponse(String input) {
        return faqMap.getOrDefault(input.toLowerCase(), "Sorry, I don't understand that.");
    }
}

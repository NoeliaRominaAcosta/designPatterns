// ===================== SINGLETON PATTERN =====================
class ConfigurationManager {
    private static ConfigurationManager instance;
    private String apiKey;
    private boolean debugMode;
    
    private ConfigurationManager() {
        this.apiKey = "default-api-key-123";
        this.debugMode = true;
    }
    
    public static ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }
    
    public String getApiKey() { return apiKey; }
    public boolean isDebugMode() { return debugMode; }
    public void setDebugMode(boolean mode) { this.debugMode = mode; }
}

// ===================== STRATEGY PATTERN =====================
interface NotificationStrategy {
    void send(String recipient, String message);
}

class EmailStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("📧 Enviando EMAIL a: " + recipient);
        System.out.println("   Mensaje: " + message);
    }
}

class SMSStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("📱 Enviando SMS a: " + recipient);
        System.out.println("   Mensaje: " + message);
    }
}

class PushStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("🔔 Enviando PUSH a: " + recipient);
        System.out.println("   Mensaje: " + message);
    }
}

// ===================== FACTORY PATTERN =====================
abstract class Notification {
    protected String recipient;
    protected String message;
    protected NotificationStrategy strategy;
    
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
    
    public void send() {
        if (ConfigurationManager.getInstance().isDebugMode()) {
            System.out.println("[DEBUG] Enviando notificación...");
        }
        strategy.send(recipient, message);
    }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}

class EmailNotification extends Notification {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
        this.strategy = new EmailStrategy();
    }
}

class SMSNotification extends Notification {
    public SMSNotification(String recipient, String message) {
        super(recipient, message);
        this.strategy = new SMSStrategy();
    }
}

class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
        this.strategy = new PushStrategy();
    }
}

class NotificationFactory {
    public static Notification createNotification(String type, String recipient, String message) {
        switch (type.toLowerCase()) {
            case "email":
                return new EmailNotification(recipient, message);
            case "sms":
                return new SMSNotification(recipient, message);
            case "push":
                return new PushNotification(recipient, message);
            default:
                throw new IllegalArgumentException("Tipo de notificación no soportado: " + type);
        }
    }
}

// ===================== DECORATOR PATTERN =====================
abstract class NotificationDecorator extends Notification {
    protected Notification wrappedNotification;
    
    public NotificationDecorator(Notification notification) {
        super(notification.recipient, notification.message);
        this.wrappedNotification = notification;
        this.strategy = notification.strategy;
    }
}

class EncryptedNotification extends NotificationDecorator {
    public EncryptedNotification(Notification notification) {
        super(notification);
    }
    
    @Override
    public void send() {
        System.out.println("🔒 Encriptando mensaje...");
        wrappedNotification.send();
    }
}

class PriorityNotification extends NotificationDecorator {
    public PriorityNotification(Notification notification) {
        super(notification);
    }
    
    @Override
    public void send() {
        System.out.println("⚡ PRIORIDAD ALTA");
        wrappedNotification.send();
    }
}

class TimestampNotification extends NotificationDecorator {
    public TimestampNotification(Notification notification) {
        super(notification);
    }
    
    @Override
    public void send() {
        String timestamp = java.time.LocalDateTime.now().toString();
        System.out.println("⏰ Timestamp: " + timestamp);
        wrappedNotification.send();
    }
}

// ===================== OBSERVER PATTERN =====================
interface NotificationObserver {
    void update(String event);
}

class LoggingObserver implements NotificationObserver {
    @Override
    public void update(String event) {
        System.out.println("📝 [LOG] " + event);
    }
}

class AnalyticsObserver implements NotificationObserver {
    private int notificationCount = 0;
    
    @Override
    public void update(String event) {
        notificationCount++;
        System.out.println("📊 [ANALYTICS] Total notificaciones: " + notificationCount);
    }
}

class NotificationManager {
    private java.util.List<NotificationObserver> observers = new java.util.ArrayList<>();
    
    public void addObserver(NotificationObserver observer) {
        observers.add(observer);
    }
    
    public void removeObserver(NotificationObserver observer) {
        observers.remove(observer);
    }
    
    public void sendNotification(Notification notification) {
        notifyObservers("Preparando notificación para " + notification.recipient);
        notification.send();
        notifyObservers("Notificación enviada exitosamente");
        System.out.println();
    }
    
    private void notifyObservers(String event) {
        for (NotificationObserver observer : observers) {
            observer.update(event);
        }
    }
}

// ===================== APLICACIÓN PRINCIPAL =====================
public class NotificationApp {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE NOTIFICACIONES ===\n");
        
        // Singleton - Configuración global
        ConfigurationManager config = ConfigurationManager.getInstance();
        System.out.println("✓ Configuración inicializada (API Key: " + config.getApiKey() + ")\n");
        
        // Observer - Agregar observadores
        NotificationManager manager = new NotificationManager();
        manager.addObserver(new LoggingObserver());
        manager.addObserver(new AnalyticsObserver());
        
        // Factory - Crear notificaciones
        System.out.println("--- Ejemplo 1: Notificación Simple ---");
        Notification email = NotificationFactory.createNotification("email", 
            "usuario@ejemplo.com", "Bienvenido al sistema");
        manager.sendNotification(email);
        
        // Decorator - Agregar funcionalidades
        System.out.println("--- Ejemplo 2: Notificación con Decoradores ---");
        Notification sms = NotificationFactory.createNotification("sms", 
            "+54911234567", "Código de verificación: 123456");
        Notification encryptedSms = new EncryptedNotification(sms);
        Notification prioritySms = new PriorityNotification(encryptedSms);
        manager.sendNotification(prioritySms);
        
        System.out.println("--- Ejemplo 3: Notificación Push con Timestamp ---");
        Notification push = NotificationFactory.createNotification("push", 
            "device-token-abc", "Tienes un nuevo mensaje");
        Notification timestampPush = new TimestampNotification(push);
        manager.sendNotification(timestampPush);
        
        System.out.println("--- Ejemplo 4: Múltiples Decoradores ---");
        Notification complexEmail = NotificationFactory.createNotification("email",
            "admin@ejemplo.com", "Alerta de seguridad");
        complexEmail = new TimestampNotification(complexEmail);
        complexEmail = new EncryptedNotification(complexEmail);
        complexEmail = new PriorityNotification(complexEmail);
        manager.sendNotification(complexEmail);
        
        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}

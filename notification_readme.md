# 📬 Sistema de Gestión de Notificaciones

Una aplicación Java educativa que implementa 5 patrones de diseño fundamentales para gestionar el envío de notificaciones multi-canal.

## 🎯 Objetivo

Este proyecto tiene como objetivo demostrar de forma práctica la implementación de patrones de diseño clásicos en un contexto real y comprensible. Es ideal para estudiantes y desarrolladores que quieren mejorar sus habilidades en arquitectura de software.

## 🏗️ Patrones de Diseño Implementados

### 1. **Singleton Pattern** 
- **Clase:** `ConfigurationManager`
- **Propósito:** Garantiza una única instancia de configuración global en toda la aplicación
- **Uso:** Gestión centralizada de API keys y configuraciones del sistema

### 2. **Strategy Pattern**
- **Interfaces/Clases:** `NotificationStrategy`, `EmailStrategy`, `SMSStrategy`, `PushStrategy`
- **Propósito:** Define una familia de algoritmos intercambiables
- **Uso:** Permite cambiar el método de envío de notificaciones sin modificar la clase principal

### 3. **Factory Pattern**
- **Clase:** `NotificationFactory`
- **Propósito:** Centraliza la creación de objetos complejos
- **Uso:** Crea diferentes tipos de notificaciones según parámetros de entrada

### 4. **Decorator Pattern**
- **Clases:** `NotificationDecorator`, `EncryptedNotification`, `PriorityNotification`, `TimestampNotification`
- **Propósito:** Agrega funcionalidades a objetos dinámicamente sin modificar su estructura
- **Uso:** Permite combinar características como encriptación, prioridad y timestamps

### 5. **Observer Pattern**
- **Interfaces/Clases:** `NotificationObserver`, `LoggingObserver`, `AnalyticsObserver`, `NotificationManager`
- **Propósito:** Define una relación uno-a-muchos entre objetos
- **Uso:** Múltiples sistemas reaccionan a eventos de notificación (logging, analytics)

## 📁 Estructura del Proyecto

```
.
├── NotificationApp.java          # Archivo principal con todos los componentes
└── README.md                     # Este archivo
```

### Organización del Código

```
NotificationApp.java
├── ConfigurationManager          [Singleton]
├── NotificationStrategy          [Strategy]
│   ├── EmailStrategy
│   ├── SMSStrategy
│   └── PushStrategy
├── Notification                  [Base]
│   ├── EmailNotification
│   ├── SMSNotification
│   └── PushNotification
├── NotificationFactory           [Factory]
├── NotificationDecorator         [Decorator]
│   ├── EncryptedNotification
│   ├── PriorityNotification
│   └── TimestampNotification
├── NotificationObserver          [Observer]
│   ├── LoggingObserver
│   └── AnalyticsObserver
├── NotificationManager           [Observer Subject]
└── NotificationApp               [Main]
```

## 🚀 Instalación y Ejecución

### Requisitos Previos
- Java JDK 8 o superior
- Terminal o línea de comandos

### Pasos para ejecutar

1. **Clonar o descargar el archivo**
   ```bash
   # Si estás usando git
   git clone <tu-repositorio>
   cd notification-system
   ```

2. **Compilar el código**
   ```bash
   javac NotificationApp.java
   ```

3. **Ejecutar la aplicación**
   ```bash
   java NotificationApp
   ```

## 📊 Salida Esperada

```
=== SISTEMA DE GESTIÓN DE NOTIFICACIONES ===

✓ Configuración inicializada (API Key: default-api-key-123)

--- Ejemplo 1: Notificación Simple ---
📝 [LOG] Preparando notificación para usuario@ejemplo.com
📊 [ANALYTICS] Total notificaciones: 1
[DEBUG] Enviando notificación...
📧 Enviando EMAIL a: usuario@ejemplo.com
   Mensaje: Bienvenido al sistema
📝 [LOG] Notificación enviada exitosamente
📊 [ANALYTICS] Total notificaciones: 2

--- Ejemplo 2: Notificación con Decoradores ---
...
```

## 💡 Ejemplos de Uso

### Crear una notificación simple
```java
Notification email = NotificationFactory.createNotification(
    "email", 
    "usuario@ejemplo.com", 
    "Mensaje de prueba"
);
//email.send();
```

### Aplicar múltiples decoradores
```java
Notification sms = NotificationFactory.createNotification("sms", "+123456789", "Alerta");
//sms = new EncryptedNotification(sms);
//sms = new PriorityNotification(sms);
//sms = new TimestampNotification(sms);
//sms.send();
```

### Agregar observadores
```java
NotificationManager manager = new NotificationManager();
//manager.addObserver(new LoggingObserver());
//manager.addObserver(new AnalyticsObserver());
//manager.sendNotification(notification);
```

## 🔧 Extensibilidad

### Agregar un nuevo canal de notificación

1. **Crear la estrategia:**
```java
class WhatsAppStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("💬 Enviando WhatsApp a: " + recipient);
        System.out.println("   Mensaje: " + message);
    }
}
```

2. **Crear la notificación:**
```java
class WhatsAppNotification extends Notification {
    public WhatsAppNotification(String recipient, String message) {
        super(recipient, message);
        this.strategy = new WhatsAppStrategy();
    }
}
```

3. **Actualizar el factory:**
```java
/*
case "whatsapp":
    return new WhatsAppNotification(recipient, message);*/
```

### Agregar un nuevo decorador

```java
class RetryNotification extends NotificationDecorator {
    private int maxRetries = 3;
    
    public RetryNotification(Notification notification) {
        super(notification);
    }
    
    @Override
    public void send() {
        System.out.println("🔄 Intentando envío con reintentos...");
        wrappedNotification.send();
    }
}
```

### Agregar un nuevo observador

```java
class AlertObserver implements NotificationObserver {
    @Override
    public void update(String event) {
        if (event.contains("error") || event.contains("fallo")) {
            System.out.println("🚨 [ALERTA] " + event);
        }
    }
}
```

## 📚 Ejercicios Propuestos

### Nivel Principiante
1. Agrega un nuevo tipo de notificación (Telegram, Slack, Discord)
2. Crea un decorador que agregue un prefijo al mensaje
3. Implementa un observador que cuente notificaciones fallidas

### Nivel Intermedio
4. Agrega validación de formato según el tipo de notificación
5. Implementa un sistema de prioridades (Alta, Media, Baja)
6. Crea un decorador que limite la longitud del mensaje
7. Agrega persistencia de logs en archivo

### Nivel Avanzado
8. Implementa el patrón Builder para crear notificaciones complejas
9. Agrega el patrón Chain of Responsibility para filtros de notificaciones
10. Implementa un sistema de cola con el patrón Command
11. Agrega testing unitario con JUnit

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para cambios importantes:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📖 Recursos Adicionales

- [Refactoring Guru - Design Patterns](https://refactoring.guru/design-patterns)
- [Gang of Four - Design Patterns Book](https://en.wikipedia.org/wiki/Design_Patterns)
- [Java Design Patterns](https://java-design-patterns.com/)

## 📝 Licencia

Este proyecto es de código abierto y está disponible bajo la Licencia MIT.

## ✍️ Autor

Creado por Romina Acosta con fines educativos para practicar patrones de diseño en Java.

## 🙏 Agradecimientos

- A la comunidad de desarrolladores Java
- A los autores del libro "Design Patterns: Elements of Reusable Object-Oriented Software"
- A todos los que contribuyan a mejorar este proyecto educativo

---

⭐ Si este proyecto te ayudó a aprender patrones de diseño, considera darle una estrella

📧 Para preguntas o sugerencias, abre un issue en el repositorio
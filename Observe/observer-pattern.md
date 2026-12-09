# Topic-based Observer Pattern

The application subscribes users to topics. When an event is published to a topic, the channel sends it to the observers subscribed to that topic.

## UML class diagram

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +addObserver(topic, observer)
        +removeObserver(topic, observer)
        +notifyObservers(topic, event)
    }

    class Observer {
        <<interface>>
        +update(event)
    }

    class Channel {
        -observers: Map~String, Set~Observer~~
        +Channel(topics)
        +addObserver(topic, observer)
        +removeObserver(topic, observer)
        +notifyObservers(topic, event)
        +notifyAllObservers(event)
    }

    class User {
        -name: String
        +User(name)
        +update(event)
    }

    `class Application {
        +main(args)
    }`

    Subject <|.. Channel : implements
    Observer <|.. User : implements
    Channel --> "0..*" Observer : subscribers by topic
   ` Application ..> Channel : creates and publishes
    Application ..> User : creates and subscribes `
```

## UML sequence diagram

```mermaid
sequenceDiagram
    participant App as Application
    participant Channel
    participant User as Observer
    App->>Channel: addObserver("sports", user)
    App->>Channel: notifyObservers("sports", event)
    Channel->>User: update(event)
    User-->>Channel: return
    Channel-->>App: return
```

## Main roles

- **Subject** defines subscription and notification operations.
- **Channel** stores observers by topic and sends event messages.
- **Observer** defines the update operation.
- **User** receives and handles event messages.
- **Application** creates the channel and users, registers subscriptions, and publishes events.

The UML shows the recommended API with `notifyObservers(topic, event)`. The current Java implementation uses a one-argument notification method, so update the Java code to match if adopting this design.

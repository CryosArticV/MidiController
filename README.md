# MidiController

## Table of Contents

1. [About]()
2. [Requirements]()
3. [Resources]()
4. [Build Project]()

## About

## Data Handling

MIDI input has the:

1. midi key num: the midi key's code
2. pressing force (piano): How hard was the key pressed
3. Keybinding: Mouse or Key to be pressed or moved
4. isTogglable: is the key togglable
5. isToggled: is the key on or off

```java
public record MidiKey {
    int midiCode;
    float pressingForce;
    int keyBinding;
    boolean isTogglable;
    boolean isToggled;
}
```

Example:

```
KEY_A // keyboard --> A
64 // midi key - dont know what the actual num is
false // is key toggable
pressing force // piano-wise
```

## System Design

![MidiController_Overall_Design.svg](docs/res/MidiController_Overall_Design.svg)

### MIDI Receiver Design

![MidiController_MidiReceiver_Design.svg](docs/res/MidiController_MidiReceiver_Design.svg)

### MIDI Controller Design

### MIDI UI Design

### MIDI Storage Design

![MidiController_MidiStorage_Design.svg](docs/res/MidiController_MidiStorage_Design.svg)

### MIDI Mapper Design

![MidiController_MidiMapper_Design.svg](docs/res/MidiController_MidiMapper_Design.svg)

## Requirements

1. PowerShell 7.7 (Some CLI)
2. Java 25.0.2
3. Maven 3.10.2
4. JetBrains IntelliJ IDEA (or a Java IDE)

## Resources

1. [Set Java version in Maven](https://www.baeldung.com/maven-java-version) by Geeks For Geeks
2. [Java MIDI ShortMessage](https://docs.oracle.com/en/java/javase/25/docs//api/java.desktop/javax/sound/midi/ShortMessage.html)
   by Oracle
3. 
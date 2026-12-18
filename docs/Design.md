# Design

## MIDI Input

MIDI input has the:

1. key num,
2. pressing force (piano)
3. name
4. keybinding

Example:

```
KEY_A // keyboard --> A
64 // midi key - dont know what the actual num is
false // is key toggable
pressing force // piano-wise
```

## System Design

![MidiController.flowchart.drawio.svg](res/MidiController.flowchart.drawio.svg)
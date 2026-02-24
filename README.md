# Responsive Layout

## Overview
This project implements a single Jetpack Compose screen that dynamically adapts its layout based on available width.

The layout switches between a phone layout and a tablet/landscape layout using `BoxWithConstraints` and a width breakpoint.

---

## Layout Structure

### Phone (Portrait / Narrow)
A vertical `Column`:
1. Scrollable options list
2. Detail content panel

### Tablet / Landscape (Wide)
A horizontal `Row` with two panes:
- **Left pane:** navigation/options list (LazyColumn with Material 3 `ListItem`)
- **Right pane:** detail content panel (Box + Column composition)

---

## Screenshots

### Phone (Portrait)
![portrait Screen](orientation1.jpg)


### Tablet / Landscape
![landscape Screen](orientation2.jpg)

---

## AI Disclosure
AI tools were used to research responsive layout best practices, particularly determining an appropriate width breakpoint and choosing a constraint-based layout strategy. The guidance helped me understand how responsive Compose layouts should be structured and provided a starting template that I then implemented and adapted in my own code. It also helped me write this ReadMe.

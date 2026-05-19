# Drawer Fragments

Drawer Fragments is a compact Android app that demonstrates a Navigation Drawer controlling multiple fragments inside one activity. It keeps the lab structure visible while giving the drawer header, menu icons, and fragment screens a cleaner presentation.

## Screenshots

<img width="300" alt="fragment-one" src="https://github.com/user-attachments/assets/41bc68de-1cba-4be9-8e24-08a4b9959d6d" />
<img width="300" alt="drawer-menu" src="https://github.com/user-attachments/assets/53f637c8-9da9-41d5-a2b8-0788d61005de" />
<img width="300" alt="fragment-list" src="https://github.com/user-attachments/assets/e9cbd1c3-aa93-4cf7-9e58-3bef609dfbba" />


## Overview

The app uses one `MainActivity` with a `DrawerLayout`, `NavigationView`, and a `FrameLayout` content area. Selecting a drawer item replaces the current screen with a different fragment.

## Features

- Navigation Drawer with a custom header
- Drawer menu with three icon-based destinations
- Fragment replacement with `FragmentManager`
- Two simple color fragments
- `ListFragment` backed by an `ArrayAdapter`
- Toolbar drawer toggle

## Tech Stack

- Java
- XML layouts
- AndroidX AppCompat
- AndroidX DrawerLayout
- Material Components NavigationView
- Android Fragments

## App Screens

- **Fragment 1**: pink home-style fragment loaded by default.
- **Fragment 2**: blue fragment for practicing content replacement.
- **Fragment List**: list-based fragment showing drawer-related practice items.
- **Drawer Menu**: side navigation with icons and a polished lab header.

## Project Structure

```text
app/
  src/main/
    java/com/example/lab10/
      MainActivity.java
      BlankFragment.java
      BlankFragment2.java
      FragmentList.java
    res/
      layout/activity_main.xml
      layout/nav_header_main.xml
      layout/fragment_blank.xml
      layout/fragment_blank2.xml
      menu/activity_main_drawer.xml
      drawable/ic_home.xml
      drawable/ic_dashboard.xml
      drawable/ic_list.xml
docs/
  screenshots/
```

## Implementation

`MainActivity` configures the toolbar, drawer toggle, and navigation listener. Each selected menu item uses a fragment transaction to replace `R.id.contenu` with either a color fragment or the list fragment. The menu icons and header are local XML resources, keeping the project simple and self-contained.

## Build

```powershell
.\gradlew.bat assembleDebug
```

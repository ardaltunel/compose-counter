# Digital Counter App

A simple and user-friendly Android counter application developed with **Kotlin** and **Jetpack Compose**.

The application is designed to help users keep track of repetitive counting activities without losing focus or forgetting the current number. It can be used as a digital tally counter, habit counter, repetition tracker, or digital prayer counter.

---

## 📱 Project Overview

The main purpose of this application is to simplify repetitive counting tasks that users may find difficult to remember during their daily activities.

The application works similarly to a digital tally counter and provides controls for:

* Increasing the current count
* Decreasing the current count
* Resetting the count
* Entering information before starting the counting process
* Navigating between the welcome screen and the counter screen

Thanks to its simple interface, users can follow the counting process without distractions or calculation errors.

The application consists of two main screens:

1. **Welcome Screen**
   A clean introduction screen where the user can enter the required information and start the application.

2. **Counter Screen**
   The main screen where users can increase, decrease, and reset the counter value.

---

## ✨ Features

* Simple and intuitive user interface
* Increase counter functionality
* Decrease counter functionality
* Reset counter functionality
* Real-time counter updates
* Two-screen navigation structure
* Responsive layout created with Jetpack Compose
* Rounded and modern user interface components
* Clear text alignment and visual hierarchy

---

## 🛠️ Technologies Used

The project was developed using the following tools and technologies:

* **Android Studio**
* **Kotlin**
* **Jetpack Compose**
* **Material Design Components**

### Jetpack Compose Components

The following Compose components and APIs were used during development:

* `Text`
* `Button`
* `Column`
* `Row`
* `Spacer`
* `Surface`
* `Scaffold`
* `RoundedCornerShape`
* `ButtonDefaults`
* `Color`
* `FontWeight`
* `TextAlign`

---

## 🏗️ Design and Development Process

The application was developed through the following stages:

1. The initial user interface was sketched on paper.
2. The application flow and counter logic were planned.
3. Research was conducted on Kotlin and Jetpack Compose implementation.
4. The user interface was created using Compose components.
5. Counter operations and state management were implemented.
6. Errors and layout problems were identified and corrected.
7. The application was tested and refined.

During development, resources such as official documentation, community discussions, and Stack Overflow were used to understand and resolve implementation issues.

---

## 🧠 Application Logic

The counter value is managed through Jetpack Compose state management.

Whenever the user interacts with one of the counter buttons, the state is updated and the interface is automatically recomposed.

The main counter operations include:

```kotlin
counter++
```

```kotlin
counter--
```

```kotlin
counter = 0
```

This reactive structure ensures that the displayed counter value always reflects the application's current state.

---

## ⚠️ Challenges and Solutions

Several challenges were encountered during the development process.

### Missing Theme Reference

The project initially referenced `MyApplicationTheme`, but the required theme definition was not available.

**Solution:**
The missing theme reference was removed or replaced with the correct theme configuration available in the project.

### Incorrect Composable Function Usage

Some composable functions were called from invalid locations.

**Solution:**
Composable functions were moved into functions marked with the `@Composable` annotation and were called only within a valid Compose context.

### State Management Warnings

Warnings occurred because the counter state was not managed correctly.

**Solution:**
The counter value was stored using Compose state management tools such as `remember` and `mutableStateOf`.

Example:

```kotlin
var counter by remember {
    mutableStateOf(0)
}
```

### Multiline Text Alignment

Some multiline text elements were not displayed in the center as expected.

**Solution:**
Text alignment and layout modifiers were adjusted using properties such as:

```kotlin
textAlign = TextAlign.Center
```

and:

```kotlin
Modifier.fillMaxWidth()
```

---

## 📸 Application Screenshots

### Welcome Screen

<img width="1919" height="1021" alt="Welcome screen of the Digital Counter application" src="https://github.com/user-attachments/assets/f6e9ff01-0c45-4ded-9f7b-e412ea51e599" />

### Counter Screen

<img width="1919" height="1020" alt="Counter screen of the Digital Counter application" src="https://github.com/user-attachments/assets/2f49b09f-f860-4531-ad3f-08cc1477aad7" />

---

## 🚀 Installation

To run the application locally:

1. Clone the repository:

```bash
git clone https://github.com/your-username/your-repository-name.git
```

2. Open the project in **Android Studio**.

3. Wait for Gradle synchronization to complete.

4. Select an Android emulator or connect a physical Android device.

5. Run the application by clicking the **Run** button in Android Studio.

---

## 📋 Requirements

* Android Studio
* Kotlin support
* Android SDK
* Gradle
* Android emulator or physical Android device

---

## 🔮 Future Improvements

The following features may be added in future versions:

* Saving the counter value when the application is closed
* Creating multiple counters
* Adding custom counter names
* Adding vibration and sound feedback
* Supporting dark mode
* Adding daily counting goals
* Displaying counting history
* Adding animations
* Improving accessibility support
* Supporting multiple languages

---

## 📚 What I Learned

This project helped me better understand the fundamental concepts of Android application development.

Although the application has a relatively simple structure, it provided practical experience in several important areas:

* Building user interfaces with Jetpack Compose
* Managing application state
* Creating multiple screens
* Processing user interactions
* Providing real-time visual feedback
* Organizing layouts with rows and columns
* Debugging Compose-related errors
* Researching technical problems
* Improving the user experience through interface design

The challenges encountered during development initially appeared difficult. However, researching and solving these problems improved both my problem-solving skills and my understanding of how Android applications work.

Overall, this project allowed me to apply my Kotlin and Jetpack Compose knowledge in a functional mobile application.

---

## 👤 Author

Developed as an Android application development project using Kotlin and Jetpack Compose.

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

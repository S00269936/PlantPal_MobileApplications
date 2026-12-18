# PlantPal

## Overview

PlantPal is an Android application developed as part of my Mobile Applications module at ATU Sligo.

The purpose of PlantPal is to help users manage their plants and keep track of their watering schedules. Users can add plants, update their information, take photographs and receive watering reminders.

The application was developed using Kotlin and Jetpack Compose in Android Studio.

## Features

- Add, view, edit and delete plants.
- Store plant information locally using Room.
- View watering schedules.
- Mark plants as watered.
- Receive watering reminders using WorkManager.
- Enable or disable watering reminders.
- Capture and save plant photographs using CameraX.
- Monitor light levels using the light sensor.
- Monitor device movement using the accelerometer.
- Support for portrait and landscape layouts.
- Support for light and dark mode.
- Form validation.
- Automated unit, UI and navigation tests.

## Application Screens

- Dashboard
- My Plants
- Plant Details
- Add Plant
- Edit Plant
- Care Schedule
- Environment & Settings
- Plant Camera

## Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Programming language |
| Jetpack Compose | User interface |
| Material 3 | Application design |
| Room | Local database |
| ViewModel | Application logic and state management |
| StateFlow | Managing plant information |
| Coroutines | Asynchronous database operations |
| Navigation Compose | Navigation between screens |
| WorkManager | Background watering checks |
| CameraX | Camera preview and image capture |
| SensorManager | Accessing device sensors |
| SharedPreferences | Saving notification preferences |
| JUnit | Unit testing |
| Compose Testing | UI and navigation testing |

## Database

PlantPal uses a local Room database to store plant information.

Each plant record contains the following information.

- Plant ID
- Plant name
- Species
- Location
- Watering interval
- Last watered date
- Photograph file path

The application supports all four CRUD operations. Plant information is retained after closing and reopening the application.

Photographs are stored in the application's internal storage. The file path is stored in the database.

## Background Tasks

WorkManager is used to check whether any plants require watering.

A one-time background task is scheduled when the application is opened. The worker retrieves plant information from the database and checks the watering dates.

If a plant requires watering, a notification can be displayed. Users can disable these reminders through the Environment & Settings screen.

## Sensors

PlantPal uses two device sensors.

### Light Sensor

Displays the current light level in lux and provides feedback based on the amount of surrounding light.

### Accelerometer

Displays the current X-axis reading and provides feedback based on how the device is being held.

Both sensors can be tested using the virtual sensor controls in the Android Studio emulator.

## Adaptive Layouts

PlantPal uses WindowSizeClass to determine the available screen width.

Rows, columns and grids are used to adjust the layout depending on the available space.

The application also supports light and dark mode based on the device settings.

## How to Run

1. Clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Create or select an Android emulator.
5. Select the app configuration and press Run.
6. Grant camera and notification permissions when required.

The application was developed and tested using an Android API 36 emulator.

An internet connection is not required to use the main features of PlantPal.

## Testing

Both manual and automated testing were carried out during development.

### Unit Testing

- Watering date calculations.

### UI Testing

- Valid form input.
- Empty plant name.
- Empty watering interval.
- Zero watering interval.
- Negative watering interval.
- Invalid watering interval.

### Navigation Testing

- Dashboard starting destination.
- Navigation to My Plants.
- Navigation to Care Schedule.
- Navigation to Environment & Settings.
- Navigation to Add Plant.
- Returning to the dashboard.

### Manual Testing

- CRUD operations.
- Database persistence.
- Watering schedules.
- Background tasks.
- Notifications.
- Camera functionality.
- Sensor readings.
- Portrait and landscape layouts.
- Light and dark mode.

## Future Improvements

- Periodic watering reminders.
- Plant-specific care recommendations.
- Watering history.
- Multiple photographs per plant.
- Plant identification.
- Cloud storage and synchronisation.

## Prototype

The wireframes and clickable prototype were created using Penpot.

Prototype link: https://design.penpot.app/?screen=viewer&file-id=250bbed6-231d-8173-8009-1cf29770e4a0&page-id=250bbed6-231d-8173-8009-1cf29770e4a1&section=interactions&frame-id=64e8d56f-78a7-8098-8009-1cf571adfb4a&index=0&share-id=ecbd569b-bcfa-409d-973f-512a0e760f4b

## References

- Android Basics with Compose: https://developer.android.com/courses/android-basics-compose/course
- Android Developers: https://developer.android.com/
- Mobile Applications lecture material provided by ATU Sligo.

## Author

Name: Zac Herrity
Student ID: S00269936
Course: Software Development
Module: Mobile Applications
College: Atlantic Technological University Sligo

Year: 2026

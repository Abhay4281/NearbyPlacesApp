*MVVM Architecture (Android)*

The Android layer of this project follows a clear MVVM (Model–View–ViewModel) structure.
React Native is used strictly for UI rendering, while Android Native handles data and logic.

*Folder Structure*
android/app/src/main/java+kotlin/com/nearbyplacesapp/
 ├─ bridge/
 │   └─ PlacesModule.kt
 ├─ data/
 │   └─ PlacesRepository.kt
 ├─ location/
 │   └─ LocationProvider.kt
 ├─ model/
 │   └─ Place.kt
 ├─ viewmodel/
 │   └─ PlacesViewModel.kt

1. View (React Native)
   Implemented using React Native
   Responsible only for:
    1.Displaying the map and markers
    2.Showing place name and distance
    3.Handling user interactions
    4.No business logic or Android-specific code exists in React Native

2. ViewModel (viewmodel/PlacesViewModel.kt)
   Acts as the central coordinator for business logic
    1.Uses viewModelScope and coroutines for async operations
    2.Calls the repository to fetch nearby places
    3.Exposes results and errors via callbacks
    4.Does not directly interact with Android location APIs

3. Repositories
    location/LocationProvider.kt
    1.Handles fetching the current location using Android’s FusedLocationProviderClient
    2.Wraps location access in a suspend function
    3.Isolated from UI and React Native

    data/PlacesRepository.kt
    1.Fetches the user’s current location via LocationProvider
    2.Generates nearby places (mock data for demonstration)
    3.Returns domain models (Place) to the ViewModel

4. Model (model/Place.kt)
    Represents a nearby place with:
    1.id, name
    2.latitude, longitude
    3.distance
    4.Used across Repository, ViewModel, and Native Module
    5.Contains no UI or Android framework logic    

5. Native Bridge (bridge/PlacesModule.kt)
    1.Exposes Android functionality to React Native via a Native Module
    2.Instantiates the PlacesViewModel
    3.Converts Kotlin data models into JS-friendly objects
    4.Ensures React Native remains UI-only

Key Design Principles:
1. Clear separation of concerns
2. Async operations only (coroutines)
3. Android MVVM strictly followed
4. React Native used only for presentation    

*DATA FLOW*
React Native UI
       ↓
PlacesModule (Native Bridge)
       ↓
PlacesViewModel
       ↓
PlacesRepository
       ↓
LocationProvider

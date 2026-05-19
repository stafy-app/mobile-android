# Stafy Mobile: React Native to Kotlin/Jetpack Compose Migration Architecture Map

## Overview
This document provides a comprehensive architectural analysis of the existing React Native application (`stafy-mobile`) and proposes a target architecture for migration to Native Android using Kotlin and Jetpack Compose.

---

## 1. Repository Structure Analysis

### Current React Native Structure
```
stafy-mobile/
├── src/                 # Main source code directory
│   ├── components/      # Reusable UI components
│   ├── context/         # React Context providers
│   ├── hooks/           # Custom React hooks
│   ├── services/        # API services and business logic
│   ├── utils/           # Utility functions
│   └── assets/          # Static assets (images, icons)
├── app/                 # Expo Router file-based routing
│   ├── (auth)/          # Authentication routes (login, register)
│   └── (tabs)/          # Main app tabs (attendance, dashboard, history, profile)
├── android/             # Android project (ignored per instructions)
├── node_modules/        # Dependencies (ignored per instructions)
├── package.json         # Project dependencies and scripts
└── configuration files  # app.json, eas.json, tsconfig.json, etc.
```

### Target Android Structure (Proposed)
```
Stafyandroid/
├── app/src/main/java/com/example/stafy_android/
│   ├── data/            # Data layer (repositories, data sources, models)
│   │   ├── local/       # Local storage (Room, DataStore, SharedPreferences)
│   │   ├── remote/      # API services (Retrofit, OkHttp)
│   │   └── repository/ # Repository implementations
│   ├── domain/          # Domain layer (use cases, domain models)
│   │   ├── model/       # Domain entities
│   │   └── usecase/     # Business logic use cases
│   ├── ui/              # Presentation layer
│   │   ├── components/  # Reusable UI components
│   │   ├── screens/     # Screen composables
│   │   ├── navigation/  # Navigation setup
│   │   └── theme/        # Theme and styling
│   ├── di/              # Dependency injection (Hilt modules)
│   └── util/            # Utility functions
├── app/src/main/res/    # Resources (layouts, drawables, values)
└── build.gradle.kts    # Build configuration
```

---

## 2. Dependencies Analysis

### Current React Native Dependencies (package.json)
| Category | Library | Version | Purpose |
|----------|---------|---------|---------|
| UI Framework | react-native | 0.83.4 | Core framework |
| Build System | expo | ~55.0.11 | Development workflow |
| Navigation | @react-navigation/native | ^7.x | Navigation framework |
| Navigation | @react-navigation/bottom-tabs | ^7.x | Tab navigation |
| State | react | 19.x | React library |
| API Client | axios | ^1.15.0 | HTTP client |
| Storage | @react-native-async-storage/async-storage | ^2.x | Key-value storage |
| Storage | expo-secure-store | ^17.x | Secure storage |
| Icons | lucide-react-native | ^0.474.x | Icon library |
| Charts | react-native-gifted-charts | ^1.x | Chart visualization |
| Network | @react-native-community/netinfo | ^11.x | Network state |
| Gradients | expo-linear-gradient | ^14.x | Gradient backgrounds |
| TypeScript | typescript | ~5.9.2 | Type safety |

### Proposed Android Dependencies (build.gradle.kts)
| Category | Library | Version | Purpose |
|----------|---------|---------|---------|
| UI Framework | Jetpack Compose BOM | 2024.02.00 | Compose ecosystem |
| Navigation | Navigation Compose | 2.7.x | Navigation framework |
| DI | Hilt | 2.50 | Dependency injection |
| Networking | Retrofit | 2.9.0 | HTTP client |
| Networking | OkHttp | 4.12.0 | HTTP client |
| JSON | Kotlinx Serialization | 1.6.x | JSON parsing |
| Storage | Room | 2.6.x | Local database |
| Storage | DataStore | 1.0.0 | Preferences storage |
| Async | Kotlin Coroutines | 1.7.x | Async operations |
| Charts | Vico | 1.13.1 | Chart visualization |
| Icons | Material Icons | Built-in | Icon library |
| Lifecycle | Lifecycle | 2.7.x | Lifecycle-aware components |

---

## 3. Component Hierarchy & UI Analysis

### Core Components (React Native → Jetpack Compose)

| React Native Component | Jetpack Compose Equivalent | Notes |
|----------------------|---------------------------|-------|
| `View` | `Column`, `Row`, `Box` | Layout containers |
| `Text` | `Text` | Text display |
| `TextInput` | `OutlinedTextField` / `TextField` | User input |
| `TouchableOpacity` | `Clickable` / `Modifier.clickable` | Click handling |
| `ScrollView` | `LazyColumn` / `Column` with scroll | Scrollable content |
| `Modal` | `AlertDialog` / `Dialog` | Modal dialogs |
| `FlatList` | `LazyColumn` | Efficient lists |
| `Image` | `Image` | Image display |
| `Switch` | `Switch` | Toggle control |
| `ActivityIndicator` | `CircularProgressIndicator` | Loading indicator |

### Custom Themed Components Mapping

| React Native | Android Compose | File Location |
|-------------|-----------------|---------------|
| `ButtonThemed` | `ButtonThemed.kt` | ui/components |
| `TextInputThemed` | `TextInputThemed.kt` | ui/components |
| `DropdownThemed` | `DropdownThemed.kt` | ui/components |
| `PopupThemed` | `PopupThemed.kt` | ui/components |
| `HeaderThemed` | `HeaderThemed.kt` | ui/components |
| `FooterThemed` | `FooterThemed.kt` | ui/components |
| `SafeScreenWrapper` | `SafeScreenWrapper.kt` | ui/components |
| `StafyLogoBlock` | `StafyLogoBlock.kt` | ui/components |

### Feature-Specific Components

#### Attendance Module
| React Native | Android Compose | Purpose |
|-------------|-----------------|---------|
| `CalendarThemed` | `CalendarView` / Custom | Date selection |
| `ActivitySelectorThemed` | `ActivitySelector` | Activity dropdown |
| `TimeSelectorThemed` | `TimePickerDialog` | Time selection |
| `CalculatorThemed` | `CalculatorView` | Work hours calculator |
| `calculateWorkedTime` | `WorkedTimeCalculator` | Time calculation util |

#### Dashboard Module
| React Native | Android Compose | Purpose |
|-------------|-----------------|---------|
| `InfoCard` | `InfoCard` | Statistics display |
| `PieChartData` | `PieChart` | Chart visualization |

#### Profile Module
| React Native | Android Compose | Purpose |
|-------------|-----------------|---------|
| `ProfileInfo` | `ProfileInfo` | User profile display |
| `HourlyRateCard` | `HourlyRateCard` | Rate display |
| `PopupAddRate` | `AddRateDialog` | Add rate popup |
| `PopupEdit` | `EditProfileDialog` | Edit profile popup |

---

## 4. Navigation Patterns

### Current Implementation (Expo Router)
```
app/
├── _layout.tsx              # Root layout with auth check
├── index.tsx                # Redirect to login or tabs
├── (auth)/
│   ├── _layout.tsx          # Auth stack layout
│   ├── login.tsx            # Login screen
│   └── register.tsx         # Registration screen
└── (tabs)/
    ├── _layout.tsx          # Tab navigation setup
    ├── attendance.tsx      # Attendance tab
    ├── dashboard.tsx       # Dashboard tab
    ├── history.tsx         # History tab
    └── profile.tsx         # Profile tab
```

### Proposed Android Navigation (Jetpack Compose)

```kotlin
// Navigation structure
NavHost(
    navController = navController,
    startDestination = if (isLoggedIn) "main" else "login"
) {
    // Auth navigation graph
    navigation(
        startDestination = "login",
        route = "auth"
    ) {
        composable("login") { LoginScreen() }
        composable("register") { RegisterScreen() }
    }
    
    // Main navigation graph with bottom tabs
    navigation(
        startDestination = "dashboard",
        route = "main"
    ) {
        bottomSheet(
            route = "tabs",
            bottomBar = { BottomNavigationBar() }
        ) {
            composable("attendance") { AttendanceScreen() }
            composable("dashboard") { DashboardScreen() }
            composable("history") { HistoryScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}
```

### Navigation Library Mapping
| React Native (expo-router) | Android Compose | Notes |
|---------------------------|-----------------|-------|
| `Link` | `NavHost` + `composable` | Declarative routing |
| `router.push()` | `navController.navigate()` | Programmatic navigation |
| `router.replace()` | `navController.navigate()` with popUpTo | Replace current route |
| `useRouter` | `LocalNavigationController` | Router access in composables |
| `_layout.tsx` | `NavHost` with `navigation` | Layout wrapper |

---

## 5. State Management

### Current Implementation (React Context + Hooks)

```typescript
// UserContext.tsx - Authentication state
interface UserContextType {
    user: User | null;
    isLoading: boolean;
    login: (email: string, password: string) => Promise<void>;
    register: (data: RegisterData) => Promise<boolean>;
    logout: () => Promise<void>;
}

// useUser.tsx - Custom hook
const useUser = () => useContext(UserContext);
```

### Proposed Android Implementation (MVVM + StateFlow)

```kotlin
// UserViewModel.kt
@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()
    
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val user = userRepository.login(email, password)
                _uiState.value = UserUiState.Success(user)
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error(e.message)
            }
        }
    }
}

sealed class UserUiState {
    data object Loading : UserUiState()
    data class Success(val user: User) : UserUiState()
    data class Error(val message: String) : UserUiState()
}
```

### State Management Mapping
| React Native | Android Compose | Notes |
|-------------|-----------------|-------|
| `useState` | `mutableStateOf` / `MutableStateFlow` | Local state |
| `useReducer` | `viewModelScope` + `StateFlow` | Complex state logic |
| `useContext` | `hiltViewModel()` + `collectAsState()` | Shared state |
| `useEffect` | `LaunchedEffect` / `DisposableEffect` | Side effects |
| `useCallback` | `remember { }` / lambdas | Memoization |

---

## 6. API Interactions & Offline Synchronization

### Current Implementation

#### API Service (api.ts)
```typescript
// Axios instance with interceptors
export const api = axios.create({
    baseURL: BASE_URL,
    headers: { 'Content-Type': 'application/json' }
});

// Token interceptor
api.interceptors.request.use((config) => {
    const token = getToken();
    if (token) config.headers.Authorization = `Bearer ${token}`;
    return config;
});
```

#### Offline Manager (OfflineManager.ts)
```typescript
// Key methods:
- apiGet(endpoint): Caches responses, serves from cache when offline
- apiPost(endpoint, data): Queues when offline, sends when online
- apiSync(): Processes queued requests when connection restored
- Uses GLOBAL_QUEUE_KEY for request queue storage
- Implements locking to prevent concurrent syncs
```

### Proposed Android Implementation

#### API Service (Retrofit)
```kotlin
// ApiService.kt
interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @GET("dashboard/employee")
    suspend fun getDashboard(): Response<DashboardResponse>
    
    @POST("dashboard/employee/time-entry")
    suspend fun addTimeEntry(@Body request: TimeEntryRequest): Response<Unit>
}

// Auth Interceptor
class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = tokenManager.getToken()
        val request = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer $token")
            .build()
        return chain.proceed(request)
    }
}
```

#### Offline Manager (Repository Pattern)
```kotlin
// OfflineManager.kt
class OfflineRepository @Inject constructor(
    private val apiService: ApiService,
    private val localDatabase: AppDatabase,
    private val networkMonitor: NetworkMonitor
) {
    suspend fun apiGet(endpoint: String): Result<Response> {
        return if (networkMonitor.isOnline()) {
            try {
                val response = apiService.get(endpoint)
                // Cache response
                localDatabase.cacheResponse(endpoint, response)
                Result.success(response)
            } catch (e: Exception) {
                // Try to get from cache
                localDatabase.getCachedResponse(endpoint)
            }
        } else {
            // Offline - return cached
            localDatabase.getCachedResponse(endpoint)
        }
    }
    
    suspend fun apiPost(endpoint: String, data: Any): Result<Response> {
        return if (networkMonitor.isOnline()) {
            apiService.post(endpoint, data)
        } else {
            // Queue for later
            localDatabase.queueRequest(endpoint, data)
            Result.success(Response(null)) // Placeholder
        }
    }
    
    suspend fun syncQueuedRequests() {
        val queuedRequests = localDatabase.getQueuedRequests()
        queuedRequests.forEach { request ->
            try {
                apiService.post(request.endpoint, request.data)
                localDatabase.removeFromQueue(request.id)
            } catch (e: Exception) {
                // Keep in queue
            }
        }
    }
}
```

### API & Storage Mapping
| React Native | Android Compose | Notes |
|-------------|-----------------|-------|
| `axios` | `Retrofit` + `OkHttp` | HTTP client |
| `AsyncStorage` | `DataStore` / `Room` | Key-value / database |
| `expo-secure-store` | `EncryptedSharedPreferences` | Secure storage |
| `@react-native-community/netinfo` | `ConnectivityManager` | Network state |
| Custom OfflineManager | Repository + Room | Offline sync |

---

## 7. Screen-by-Screen Analysis

### Authentication Screens

#### Login Screen (login.tsx)
- **Components**: StafyLogoBlock, TextInputThemed (email, password), ButtonThemed
- **State**: email, password, isLoading
- **Actions**: login() via useUser hook, navigation to /attendance on success
- **UI**: Centered layout with logo, input fields, submit button, register link

#### Register Screen (register.tsx)
- **Components**: All form inputs, DropdownThemed (role selection), PopupThemed (success)
- **State**: name, surname, email, phone, role, password, registerOk, isLoading
- **Actions**: register() via useUser hook, show success popup, navigate to login
- **UI**: Scrollable form with validation

### Main Tab Screens

#### Attendance Screen (attendance.tsx)
- **Components**: HeaderThemed, CalendarThemed, ActivitySelectorThemed, TimeSelectorThemed, CalculatorThemed, PopupThemed
- **State**: activityName, rate, startTime, stopTime, showSuccess
- **Actions**: handleDateSelection, handleSaveToDb (via OfflineManager.apiPost)
- **Features**: Date selection, activity selection, time range, calculation, save to DB

#### Dashboard Screen (dashboard.tsx)
- **Components**: HeaderThemed, InfoCard (hours, money), PieChartData
- **State**: totalHours, totalMoney, timeEntries
- **Actions**: Fetch data on focus via OfflineManager.apiGet
- **Features**: Display statistics, pie chart of time distribution

#### History Screen (history.tsx)
- **Components**: HistoryTable (not fully analyzed)
- **Purpose**: Display historical time entries

#### Profile Screen (profile.tsx)
- **Components**: ProfileInfo, HourlyRateCard, PopupAddRate, PopupEdit
- **Purpose**: User profile management, rate configuration

---

## 8. Implementation Priority

### Phase 1: Foundation
1. Set up project with Gradle wrapper
2. Configure Hilt dependency injection
3. Set up Retrofit API service with interceptors
4. Implement Room database for offline storage
5. Create theme and base UI components

### Phase 2: Authentication
1. Implement Login screen with validation
2. Implement Register screen with role selection
3. Create UserViewModel with StateFlow
4. Set up token storage with EncryptedSharedPreferences
5. Implement auth navigation flow

### Phase 3: Core Features
1. Implement Dashboard screen with stats
2. Implement Attendance screen with calendar
3. Implement History screen with list
4. Implement Profile screen with editing

### Phase 4: Offline Support
1. Implement caching in repositories
2. Implement request queue for offline
3. Add network monitoring
4. Implement sync mechanism

---

## 9. Key Technical Decisions

### Architecture Pattern
- **MVVM** (Model-View-ViewModel) with Clean Architecture layers
- **Repository Pattern** for data access abstraction
- **Use Cases** for business logic encapsulation

### Dependency Injection
- **Hilt** for dependency injection (matches React Native's service locator pattern)

### State Management
- **StateFlow** for UI state (matches React's useState)
- **SharedFlow** for events (matches React's callbacks)
- **ViewModel** scope for coroutines (matches useEffect cleanup)

### Navigation
- **Jetpack Navigation Compose** with type-safe arguments
- **Bottom Navigation** for tab interface

### Data Persistence
- **Room** for structured data (time entries, user data cache)
- **DataStore** for preferences
- **EncryptedSharedPreferences** for tokens

---

## 10. Summary

This migration requires translating React Native concepts to their Kotlin/Jetpack Compose equivalents:

| Category | React Native | Android |
|----------|-------------|---------|
| UI | JSX + Tailwind | Composable functions + Material 3 |
| State | useState, useContext | StateFlow, ViewModel |
| Navigation | expo-router | Navigation Compose |
| API | Axios | Retrofit + OkHttp |
| Storage | AsyncStorage | Room + DataStore |
| DI | Manual / Context | Hilt |
| Async | async/await | Coroutines + Flow |

The architecture maintains the same functional behavior while leveraging Android-specific best practices for a native, performant application.
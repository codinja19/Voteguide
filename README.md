# 🗳️ ElectraGuide – Smart Election Assistant
### Complete Android App | Jetpack Compose | Material 3 | MVVM

---

## 📱 App Overview

ElectraGuide is a **beginner-friendly, hackathon-ready** Android app that helps first-time voters and citizens understand the Indian election process through:

| Feature | Description |
|---|---|
| 🤖 AI Chat Assistant | Chat with ElectraBot about anything election-related |
| 🧭 Guided Election Flow | 5 topic sections with step-by-step breakdowns |
| 📅 Interactive Timeline | 8-phase election timeline with expandable details |
| ✅ Eligibility Checker | Interactive form → instant eligibility result |
| 📄 Document Guide | Complete list of accepted voter IDs |
| 🌙 Dark Mode | Toggle between light and dark themes |
| ✨ Animations | Splash screen, page transitions, typing indicators |

---

## 🏗️ Project Structure

```
ElectraGuide/
├── app/
│   ├── build.gradle.kts               ← App dependencies (Compose, Navigation, etc.)
│   └── src/main/
│       ├── AndroidManifest.xml        ← App entry point declaration
│       ├── res/values/
│       │   ├── themes.xml             ← XML theme (for status bar color)
│       │   └── colors.xml             ← XML colors (used by Android system)
│       └── java/com/electraguide/
│           │
│           ├── MainActivity.kt        ← ENTRY POINT: hosts NavGraph + dark mode state
│           │
│           ├── data/
│           │   └── MockData.kt        ← All static data + MockAI chat engine
│           │
│           ├── viewmodel/
│           │   └── ChatViewModel.kt   ← MVVM: manages chat state + AI responses
│           │
│           ├── navigation/
│           │   ├── Navigation.kt      ← Route definitions (sealed class)
│           │   └── NavGraph.kt        ← Wires ALL screens to routes
│           │
│           ├── ui/
│           │   ├── theme/
│           │   │   ├── Color.kt       ← Full brand color palette
│           │   │   ├── Theme.kt       ← Material 3 light/dark theme setup
│           │   │   └── Typography.kt  ← Text size/weight hierarchy
│           │   │
│           │   ├── components/
│           │   │   ├── CommonComponents.kt ← Reusable: Cards, StepCard, StatCard, etc.
│           │   │   └── BottomNavBar.kt     ← 4-tab bottom navigation bar
│           │   │
│           │   └── screens/
│           │       ├── SplashScreen.kt     ← Animated launch screen
│           │       ├── HomeScreen.kt       ← Main dashboard
│           │       ├── GuideScreen.kt      ← Topic hub (5 clickable cards)
│           │       ├── ChatScreen.kt       ← AI chatbot interface
│           │       ├── ProfileScreen.kt    ← Eligibility checker + settings
│           │       └── detail/
│           │           ├── FirstTimeVoterScreen.kt  ← Registration walkthrough
│           │           ├── EligibilityScreen.kt     ← Full eligibility checker
│           │           ├── VotingProcessScreen.kt   ← Voting day steps
│           │           ├── DocumentsScreen.kt       ← Documents to carry
│           │           └── TimelineScreen.kt        ← 8-phase election timeline
│           
├── build.gradle.kts               ← Project-level plugins
├── settings.gradle.kts            ← Project name + module config
└── gradle/
    └── libs.versions.toml         ← Version catalog for all libraries
```

---

## 🚀 Step-by-Step Setup Guide

### Prerequisites
Make sure you have these installed:
- **Android Studio** (Latest stable: Ladybug 2024.2.x or newer)
- **JDK 11+** (Android Studio includes this)
- **Android SDK** with API Level 35

---

### Step 1: Create the Android Project

1. Open **Android Studio**
2. Click **New Project**
3. Select **Empty Activity** template
4. Fill in:
   - **Name:** `ElectraGuide`
   - **Package name:** `com.electraguide`
   - **Save location:** Your preferred folder
   - **Language:** `Kotlin`
   - **Minimum SDK:** `API 24 (Android 7.0)`
   - **Build configuration language:** `Kotlin DSL (build.gradle.kts)`
5. Click **Finish** and wait for Gradle sync

---

### Step 2: Replace the Build Files

Replace these files with the ones provided:

1. `app/build.gradle.kts` → Paste our version (adds Compose, Navigation, ViewModel deps)
2. `build.gradle.kts` (root) → Paste our version
3. `settings.gradle.kts` → Paste our version
4. `gradle/libs.versions.toml` → Paste our version

Then click **Sync Now** in Android Studio.

---

### Step 3: Set Up the Folder Structure

In Android Studio's **Project** panel (left side), right-click on `com.electraguide` and create these packages:

```
com.electraguide
├── data
├── viewmodel
├── navigation
└── ui
    ├── theme
    ├── components
    └── screens
        └── detail
```

**How to create a package:**
Right-click on parent package → New → Package → Type the name

---

### Step 4: Create All Files

For each `.kt` file:
1. Right-click on the correct package
2. Select **New → Kotlin Class/File**
3. Name it (without `.kt`)
4. Paste the provided code

**File creation order (follow this to avoid errors):**

```
Order | File                              | Package
  1   | Color.kt                          | ui.theme
  2   | Typography.kt                     | ui.theme
  3   | Theme.kt                          | ui.theme
  4   | MockData.kt                       | data
  5   | Navigation.kt                     | navigation
  6   | ChatViewModel.kt                  | viewmodel
  7   | CommonComponents.kt               | ui.components
  8   | BottomNavBar.kt                   | ui.components
  9   | SplashScreen.kt                   | ui.screens
  10  | HomeScreen.kt                     | ui.screens
  11  | GuideScreen.kt                    | ui.screens
  12  | ChatScreen.kt                     | ui.screens
  13  | ProfileScreen.kt                  | ui.screens
  14  | FirstTimeVoterScreen.kt           | ui.screens.detail
  15  | EligibilityScreen.kt              | ui.screens.detail
  16  | VotingProcessScreen.kt            | ui.screens.detail
  17  | DocumentsScreen.kt                | ui.screens.detail
  18  | TimelineScreen.kt                 | ui.screens.detail
  19  | NavGraph.kt                       | navigation
  20  | MainActivity.kt                   | com.electraguide (root)
```

---

### Step 5: Replace XML Resources

1. Open `app/src/main/res/values/themes.xml` → Replace with our version
2. Open `app/src/main/res/values/colors.xml` → Replace with our version
3. Open `app/src/main/AndroidManifest.xml` → Replace with our version

---

### Step 6: Run the App

1. Connect an Android phone (USB debugging ON) **OR** start an emulator
2. Click the **Run ▶ button** in Android Studio
3. Select your device
4. App builds and launches! 🎉

**First launch experience:**
- You'll see the **blue gradient splash screen** with the 🗳️ emoji + animated dots
- After ~2.5 seconds it transitions to the **Home dashboard**
- All 4 bottom tabs are clickable
- All cards and buttons navigate correctly

---

## 🧩 How Each Part Works

### 🎨 Theme System (ui/theme/)

```
Color.kt      → Defines all brand colors as Kotlin constants
Typography.kt → Defines text sizes (displayLarge → labelSmall)
Theme.kt      → Combines colors + typography into MaterialTheme
```

The app uses **Material 3** (M3), Google's latest design system. M3 provides:
- `MaterialTheme.colorScheme.primary` → main blue
- `MaterialTheme.colorScheme.surface` → card background
- `MaterialTheme.colorScheme.onSurface` → text on cards

Dark mode works by switching between `lightColorScheme()` and `darkColorScheme()`.

---

### 🗺️ Navigation (navigation/)

```kotlin
// In Navigation.kt — each screen is a route string:
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Chat : Screen("chat")
    // etc.
}

// In NavGraph.kt — each route is registered:
composable("home") { HomeScreen(...) }
composable("chat") { ChatScreen(...) }

// To navigate anywhere in the app:
navController.navigate("chat")
```

The **NavController** is created in `MainActivity` and passed down to the NavGraph. Each screen gets access to it to trigger navigation.

---

### 🤖 AI Chat (MVVM Pattern)

```
User types → ChatScreen (View)
          → calls chatViewModel.sendMessage()
          
ChatViewModel → adds user message to _messages state
             → sets _isTyping = true
             → delays 1.2–2.0 seconds (simulates AI thinking)
             → calls MockAI.getResponse(query)
             → adds AI response to _messages
             → sets _isTyping = false
             
ChatScreen → observes _messages via collectAsState()
           → LazyColumn recomposes showing new message
```

**Why ViewModel?**
If you rotate the phone, the Activity is destroyed. But ViewModel survives! So chat history isn't lost.

---

### 🔄 State Management

```kotlin
// In ViewModel:
private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

// In Composable (read-only access):
val messages by chatViewModel.messages.collectAsState()
// → Whenever _messages changes, LazyColumn recomposes automatically
```

`StateFlow` is like a live data stream. When the ViewModel updates it, every Composable observing it re-renders.

---

### ✨ Animations Used

| Animation | Where | How |
|---|---|---|
| Scale + fade in | Splash screen logo | `animateFloatAsState` + `spring()` |
| Fade in | Splash text | `animateFloatAsState` + `tween()` |
| Bouncing dots | Splash loading | `rememberInfiniteTransition` |
| Slide + fade | Screen transitions | `NavHost enterTransition` |
| Color animation | Bottom nav tab | `animateColorAsState` |
| Slide in | Chat messages | `AnimatedVisibility` |
| Reveal | FAQ cards | `if (expanded)` recomposition |

---

## 🧪 How to Test Each Feature

### Test 1: Splash → Home Navigation
- Launch app → splash screen appears → auto-navigates in ~2.5s ✅

### Test 2: Bottom Navigation
- Tap each tab: Home, Guide, Chat, Profile ✅
- Each tab should highlight with filled icon ✅

### Test 3: Guide → Detail Screens
- Open Guide tab → tap each card ✅
- Each card opens its detail screen ✅
- Back button returns to Guide ✅

### Test 4: AI Chat
- Open Chat tab
- Type "How do I vote?" → Send ✅
- Typing indicator appears for ~1.5 seconds ✅
- AI response appears with step-by-step format ✅
- Try: "What documents do I need?", "What is NOTA?" ✅

### Test 5: Eligibility Checker
- Open Profile tab (or Guide → Check Eligibility)
- Enter age: 20, Citizen: Yes, Registered: Yes ✅
- Tap Check → shows "Eligible!" result ✅
- Enter age: 16 → shows "Not Eligible" with reason ✅

### Test 6: Dark Mode
- Tap 🌙 button in Home header or Profile toggle ✅
- Entire app switches to dark theme ✅

### Test 7: Timeline
- Open Guide → Election Timeline ✅
- Tap any phase card → expands with details ✅
- Tap again → collapses ✅

---

## 🐛 Common Errors & Fixes

### Error: "Unresolved reference: Icons.Filled.DeleteOutline"
**Fix:** Make sure `material-icons-extended` dependency is in `build.gradle.kts`
```kotlin
implementation("androidx.compose.material:material-icons-extended")
```

### Error: "Cannot access class 'NavHostController'"
**Fix:** Add Navigation Compose dependency:
```kotlin
implementation("androidx.navigation:navigation-compose:2.8.5")
```

### Error: "Cannot find symbol viewModel()"
**Fix:** Add ViewModel Compose dependency:
```kotlin
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
```

### Error: Gradle sync fails with version mismatch
**Fix:** Make sure `libs.versions.toml` versions match exactly as provided.
Delete `.gradle` cache folder and re-sync.

### Warning: "Jetpack Compose requires API 21+"
This is fine — our `minSdk = 24` already satisfies this.

---

## 🎯 How to Connect Real AI (Future Upgrade)

Currently the app uses `MockAI` (keyword matching). To use a real AI:

1. Add HTTP client: `implementation("com.squareup.okhttp3:okhttp:4.12.0")`
2. In `ChatViewModel.kt`, replace:
```kotlin
val response = MockAI.getResponse(userText)
```
With:
```kotlin
val response = callGeminiAPI(userText)  // or OpenAI, Claude API
```

The rest of the architecture stays exactly the same!

---

## 🏆 Why This App Wins Hackathons

| Criterion | What We Did |
|---|---|
| **UI/UX** | Material 3 + custom gradients + brand colors + animations |
| **Functionality** | All buttons work + AI chat + eligibility checker |
| **Architecture** | MVVM + clean folder structure + separation of concerns |
| **Beginner Impact** | Step-by-step guides + simple language + visual hierarchy |
| **Completeness** | 10 screens + navigation + dark mode + 8 AI responses |
| **Code Quality** | Every file commented + consistent naming + no dead code |

---

## 📊 App Stats

- **Total Files:** 27 Kotlin/XML files
- **Total Screens:** 10 (Splash + 4 main + 5 detail)
- **AI Responses:** 9 unique topic handlers in MockAI
- **UI Components:** 8+ reusable composables
- **Lines of Code:** ~2,000+ lines (all commented)
- **Min Android Version:** API 24 (Android 7.0) → covers 95% of devices
- **Target SDK:** API 35 (Android 15)

---

*Built for OpenEnv Hackathon 2025 by Scaler School × Meta*
*🇮🇳 Empowering every voter with knowledge*

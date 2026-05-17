# Karunada-Kala — Android Studio Kotlin Project
## MindMatrix VTU Internship — Project #90

---

## 📁 Project Structure

```
KarunadaKala/
├── app/
│   ├── build.gradle                         ← App dependencies
│   └── src/main/
│       ├── AndroidManifest.xml              ← Permissions + Activities
│       ├── java/com/karunadakala/
│       │   ├── data/
│       │   │   └── DataRepository.kt        ← All app data (arts, artisans, events)
│       │   ├── model/
│       │   │   └── Models.kt                ← Data classes (ArtForm, Artisan, Event)
│       │   └── ui/
│       │       ├── SplashActivity.kt        ← Splash screen (2.5 sec)
│       │       ├── MainActivity.kt          ← Host with Bottom Nav
│       │       ├── NotificationsFragment.kt
│       │       ├── home/
│       │       │   ├── HomeFragment.kt
│       │       │   └── HomeAdapters.kt      ← Artisan + Event preview adapters
│       │       ├── explore/
│       │       │   ├── ExploreFragment.kt
│       │       │   └── ArtGridAdapter.kt
│       │       ├── map/
│       │       │   ├── MapFragment.kt
│       │       │   └── ArtisanCardAdapter.kt
│       │       ├── events/
│       │       │   ├── EventsFragment.kt
│       │       │   └── EventsAdapter.kt
│       │       ├── learn/
│       │       │   └── LearnFragment.kt
│       │       └── artdetail/
│       │           ├── ArtDetailFragment.kt ← Used in Navigation
│       │           └── ArtDetailActivity.kt ← Standalone version
│       └── res/
│           ├── layout/                      ← All XML layouts
│           ├── drawable/                    ← Shapes, selectors
│           ├── values/                      ← colors, strings, themes, styles
│           ├── color/                       ← State-list color selectors
│           ├── menu/                        ← Bottom nav menu
│           └── navigation/                  ← Nav graph
├── build.gradle                             ← Project-level
├── settings.gradle
└── gradle.properties
```

---

## 🚀 Android Studio Setup — Step by Step

### Step 1: Install Android Studio
Download from: https://developer.android.com/studio
- Recommended: **Android Studio Hedgehog (2023.1)** or newer
- During setup, install **Android SDK** and an **Android Virtual Device (AVD)**

---

### Step 2: Open the Project
1. Open Android Studio
2. Click **"Open"** (not "New Project")
3. Navigate to the `KarunadaKala` folder → Click **OK**
4. Wait for **Gradle sync** to complete (first time takes 2-5 minutes)
   - Watch the bottom status bar — it says "Gradle sync finished" when done

---

### Step 3: Set Up an Emulator (if no physical device)
1. Go to **Tools → Device Manager**
2. Click **"Create Device"**
3. Select **Pixel 6** → Next
4. Select **API 34 (Android 14)** → Download if needed → Next
5. Click **Finish**

---

### Step 4: Run the App
1. Select your emulator/device in the top toolbar dropdown
2. Click the **▶ Run button** (green play icon) or press **Shift+F10**
3. App will build and launch on the emulator

---

## ⚠️ Common Errors & Fixes

### Error: "Gradle sync failed"
**Fix:** Go to **File → Project Structure → SDK Location**
Make sure Android SDK path is set correctly (usually `C:\Users\YourName\AppData\Local\Android\Sdk` on Windows)

### Error: "Unresolved reference: R"
**Fix:** Go to **Build → Clean Project**, then **Build → Rebuild Project**

### Error: "compileSdk 34 requires JDK 17"
**Fix:** Go to **File → Project Structure → SDK Location → JDK Location**
Set to JDK 17 (Android Studio usually bundles it at `C:\Program Files\Android\Android Studio\jbr`)

### Error: "minSdk version X is too low" on emulator
**Fix:** The project uses minSdk 24 (Android 7). Use an emulator with API 24 or higher.

### Error: "AAPT: error: resource color/nav_selector not found"
**Fix:** Make sure the `res/color/` folder exists with `nav_selector.xml` and `filter_text_selector.xml`

---

## 🎨 Tech Stack Used

| Layer | Technology |
|---|---|
| Language | **Kotlin** |
| UI | **XML Layouts** + **ViewBinding** |
| Navigation | **Navigation Component** (Jetpack) |
| List Views | **RecyclerView** + custom Adapters |
| Architecture | **Fragment-based** with **DataRepository** |
| Dependency | **Gradle (Kotlin DSL)** |
| Min SDK | **API 24** (Android 7.0) |
| Target SDK | **API 34** (Android 14) |

---

## 📱 Screens & Features

| Screen | Fragment/Activity | What it does |
|---|---|---|
| Splash | `SplashActivity` | Karnataka red splash with loader bar, 2.5s |
| Home | `HomeFragment` | Header, search, art chips, artisan list, event preview |
| Explore | `ExploreFragment` | Grid of all 8 art forms, filter by category |
| Map | `MapFragment` | Karnataka map with emoji pins + artisan cards |
| Events | `EventsFragment` | Full event list with filter (All/Performance/Workshop/Free) |
| Learn | `LearnFragment` | Workshop signup form with validation |
| Art Detail | `ArtDetailFragment` | Full art info — description, history, video title |
| Notifications | `NotificationsFragment` | 3 static notifications |

---


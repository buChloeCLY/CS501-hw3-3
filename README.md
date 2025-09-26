**CS501-HW3 Q3 LazyColumn with Sticky Headers**
- Name: Leyan Chen
- Email: buchloe@bu.edu

**Description**
This Android application demonstrates a contact list, and:
- The contact list is grouped alphabetically.
- The current letter is visible as the list scrolls.
- The floating action button appears after scrolling 10 items.

**How to Run**
1. Clone this repository
2. Open the project in Android Studio.
3. Build and Run the application on an Android device or emulator
4. Scroll past item 10 and FAB appears
5. Tap the FAB to smoothly scroll back to the top

**Technical Implementation**
- LazyColumn** with stickyHeaders() for efficient list rendering
- LazyListState to track scroll position and control scrolling
- ExperimentalFoundationApi and stickyHeader for Sticky Headers
- Coroutine scope for smooth scroll animations
# Android Versions App

**Course:** Mobile App Development 1  
**Assignment:** Assignment 2 — Android Versions App  
**Student:** Dana Nijim  
**Instructor:** Ibrahim O. Kaware

## Overview
An Android application built with Java and XML that showcases 12 Android releases (from Donut 1.6 to Oreo 8.1) using `RecyclerView`, `CardView`, and `ConstraintLayout`.

## Implemented Features
- **RecyclerView with LinearLayoutManager:** Displays the 12 Android versions vertically in a smooth scrolling list.
- **Custom Responsive Card Layout:** Uses `CardView` (with rounded `20dp` corners) containing a `ConstraintLayout` with the version logo (`ImageView`), code name (`TextView`), and version number (`TextView`).
- **Local Drawable Resources:** Includes 12 local Android version logos stored in `res/drawable`.
- **Item Click Handling:** Clicking any card displays a `Toast` message showing the selected code name and version number (e.g., `You selected: Lollipop (5.0 - 5.1.1)`).
- **Alternate Row Colors:** Alternates card background colors between white and soft purple (`#F3E5F5`) for better readability.
- **Dynamic Sorting:** Includes a Sort button that toggles between default (version ascending), alphabetical (A–Z, handling accented names like *Éclair*), and version descending.

## Project Structure
- `AndroidVersion.java` — Data model holding `imageResId`, `codeName`, and `version`.
- `VersionAdapter.java` — Custom `RecyclerView.Adapter` binding data, alternating row colors, and handling item clicks.
- `MainActivity.java` — Initializes the dataset, configures the `RecyclerView`, and handles `Toast` notifications and sorting.
- `res/layout/activity_main.xml` — Main screen layout with header, sort button, and `RecyclerView`.
- `res/layout/item_version.xml` — Custom `CardView` + `ConstraintLayout` item layout.
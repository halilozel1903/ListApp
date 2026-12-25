# ListApp

[![CI](https://github.com/halilozel1903/ListApp/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/ListApp/actions/workflows/ci.yml)

The smallest useful Android list, in Java: the twelve months in a `ListView`, fed by an `ArrayAdapter`. Tapping a row shows its name in a toast.

| The list | A tap shows a toast |
| :---: | :---: |
| <img src="docs/screenshots/list.png" width="220" alt="The list"> | <img src="docs/screenshots/tapped.png" width="220" alt="A tap shows a toast"> |

## How it works

1. The months are a `string-array` in `res/values/strings.xml`, so they can be translated without touching the code.
2. An `ArrayAdapter` turns each string into a row with the built-in `android.R.layout.simple_list_item_1` layout.
3. `setOnItemClickListener` receives the position of the tapped row.

For long lists or rows with their own layout, use `RecyclerView` instead. The [RecyclerView](https://github.com/halilozel1903/RecyclerView) sample shows how.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/ListApp.git
cd ListApp
./gradlew installDebug
```

The app needs Android 7.0 (API 24) or newer.

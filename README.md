# Movies App

Android აპლიკაცია, რომელიც საშუალებას გაძლევს შეინახო და მართო შენი საყვარელი ფილმების სია.

---

## აღწერა

Movies არის მარტივი Android აპლიკაცია ფილმების სამართავად. შეგიძლია დაამატო ფილმი (სახელი, ჟანრი, წელი, რეიტინგი), მონიშნო ფავორიტად, დაალაგო სახელის ან რეიტინგის მიხედვით და წაშალო. ფავორიტი ფილმები ცალკე გვერდზე ჩანს.

---

## ფუნქციონალი

- ფილმების სიის ნახვა (RecyclerView)
- ახალი ფილმის დამატება (სახელი, ჟანრი, წელი, რეიტინგი)
- ფილმის წაშლა
- ფავორიტად მონიშვნა / მოხსნა
- სორტირება: სახელის ან რეიტინგის მიხედვით
- ფავორიტების ცალკე ნახვა
- Navigation Drawer მენიუ

---

## ტექნიკური დეტალები

### არქიტექტურა
**MVVM** (Model-View-ViewModel)

```
data/
  local/       — Room database (Entity, DAO, Database)
  preferences/ — DataStore Preferences
  repository/  — MovieRepository (ერთი წყარო ViewModel-ისთვის)
ui/
  movies/      — MoviesFragment + MoviesViewModel + MovieAdapter
  favorites/   — FavoritesFragment + FavoritesViewModel
  add/         — AddMovieFragment
  MainActivity
```

### გამოყენებული ტექნოლოგიები

| ტექნოლოგია | მიზანი |
|---|---|
| **Room** | ლოკალური SQLite ბაზა |
| **ViewModel + LiveData** | UI state management |
| **Navigation Component** | Fragment navigation |
| **Navigation Drawer** | გვერდული მენიუ |
| **DataStore Preferences** | სორტის პარამეტრის შენახვა |
| **Kotlin Coroutines** | async ოპერაციები |
| **RecyclerView + ListAdapter** | ფილმების სია DiffUtil-ით |
| **Material Design 3** | UI კომპონენტები |

### უნიკალური ფუნქციონალი — DataStore Preferences

სორტის არჩევანი (სახელით / რეიტინგით) ინახება **Jetpack DataStore**-ში. ეს არის SharedPreferences-ის თანამედროვე ჩანაცვლება, რომელიც Kotlin Coroutines-ზე და Flow-ზეა დაფუძნებული. აპლიკაციის გადატვირთვის შემდეგაც გამახსოვრებული რჩება ბოლო სორტი.

### მინიმალური SDK
Android 7.0 (API 24)

---

## პროექტის გაშვება

1. გახსენი პროექტი Android Studio-ში
2. დაელოდე Gradle Sync-ს
3. გაუშვი ემულატორზე ან ფიზიკურ მოწყობილობაზე (API 24+)

---

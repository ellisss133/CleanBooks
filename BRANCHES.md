# Инструкции по веткам (пункты 5–8)

## Пункт 5: Создание веток

После открытия проекта в Android Studio выполни в терминале:

```bash
git init
git add .
git commit -m "initial: clean architecture layer-based"

git checkout -b layer-based   # пункт 6
git checkout -b feature-based # пункт 7
git checkout -b combined      # пункт 8
```

---

## Пункт 6 — ветка `layer-based`

Текущая структура проекта **уже является layer-based**:

```
:app          ← точка входа
:core         ← общие утилиты
:domain       ← Entities + UseCases + Repository interfaces
:data         ← Repository implementations + API
:presentation ← ViewModels + Compose UI
```

Граф зависимостей:
```
app → presentation → domain ← data
app → data
app → core
presentation → core
data → core
```

**Правило зависимостей соблюдено**: стрелки направлены к domain,
domain ни от кого не зависит (кроме coroutines).

---

## Пункт 7 — ветка `feature-based`

В этой ветке каждая фича — отдельный модуль:

```
:app
:core
:feature-booklist      ← список книг (domain + data + ui внутри)
:feature-bookdetail    ← детали книги (domain + data + ui внутри)
:feature-favorites     ← избранное (domain + data + ui внутри)
```

### settings.gradle.kts для feature-based:
```kotlin
include(":app")
include(":core")
include(":feature-booklist")
include(":feature-bookdetail")
include(":feature-favorites")
```

### Структура feature-модуля (внутри :feature-booklist):
```
feature-booklist/
└── src/main/java/com/example/feature/booklist/
    ├── domain/
    │   ├── model/Book.kt
    │   ├── repository/IBookRepository.kt
    │   └── usecase/GetBooksUseCase.kt
    ├── data/
    │   ├── api/BookApiService.kt
    │   ├── dto/BookDto.kt
    │   ├── mapper/BookMapper.kt
    │   └── repository/BookRepositoryImpl.kt
    ├── di/
    │   └── BookListModule.kt    ← Hilt модуль фичи
    └── ui/
        ├── BookListScreen.kt
        └── BookListViewModel.kt
```

### Навигация без прямых зависимостей между фичами:
```kotlin
// :core:navigation содержит только маршруты
object AppRoutes {
    const val BOOK_LIST = "book_list"
    const val BOOK_DETAIL = "book_detail/{id}"
}

// :app собирает навигацию, зная о всех фичах
// :feature-booklist НЕ знает о :feature-bookdetail
// Фича только вызывает: navController.navigate(AppRoutes.bookDetail(id))
```

### Hilt в многомодульной структуре:
```kotlin
// В каждом feature-модуле свой @InstallIn(SingletonComponent::class) модуль
@Module
@InstallIn(SingletonComponent::class)
object BookListModule {
    @Provides fun provideGetBooksUseCase(...): GetBooksUseCase = ...
}
// Hilt автоматически найдёт все модули через @HiltAndroidApp в :app
```

---

## Пункт 8 — ветка `combined` (рекомендация Google)

Комбинированный подход: фичи + слои внутри каждой фичи:

```
:app
:core:common          ← общие утилиты
:core:network         ← сетевой клиент (Retrofit, OkHttp)
:core:navigation      ← маршруты навигации

:feature:booklist:api    ← публичный контракт фичи (интерфейсы)
:feature:booklist:impl   ← реализация (скрыта от других фич)
:feature:bookdetail:api
:feature:bookdetail:impl
:feature:favorites:api
:feature:favorites:impl
```

### settings.gradle.kts для combined:
```kotlin
include(":app")
include(":core:common")
include(":core:network")
include(":core:navigation")
include(":feature:booklist:api")
include(":feature:booklist:impl")
include(":feature:bookdetail:api")
include(":feature:bookdetail:impl")
```

### Зависимости в combined:
```kotlin
// :feature:bookdetail:impl зависит от :feature:booklist:api (не impl!)
// Это предотвращает утечку деталей реализации между фичами
dependencies {
    implementation(project(":feature:booklist:api"))  // ✅ только контракт
    // implementation(project(":feature:booklist:impl"))  // ❌ НЕЛЬЗЯ
}
```

### :feature:booklist:api содержит ТОЛЬКО:
```kotlin
// Интерфейс навигации к фиче
interface BookListNavigator {
    fun navigateToBookList(navController: NavController)
}

// Публичные модели (если нужно делиться между фичами)
data class BookSummary(val id: String, val title: String)
```

---

## Запуск Konsist тестов (пункт 9)

```bash
# Запуск всех архитектурных тестов
./gradlew :app:test

# Только архитектурные тесты
./gradlew :app:test --tests "com.example.app.architecture.*"

# С подробным выводом
./gradlew :app:test --info
```

Отчёт будет в: `app/build/reports/tests/test/index.html`

# ChatToggle

Forge 1.8.9 - hide or show the chat with one key. Mixin into GuiNewChat, two generations of the mod.

**Minecraft:** 1.8.9 · **Лоадер:** Forge

## Что делает

- Одна клавиша — чат исчез или вернулся
- Работает через миксин в GuiNewChat, а не костылём поверх
- Две версии в репо: 1.0 (исходная) и 3.1 (переписанная)

## 📦 Готовый файл

| Куда | Файл |
|---|---|
| `1.8.9-forge/bin` | `ChatToggle-1.0.jar` |
| `1.8.9-forge-v3.1/bin` | `ChatToggle-3.1.jar` |

## 🚀 Установка

1. Поставить **Forge** для Minecraft **1.8.9**.
2. Кинуть jar из `bin/` в `.minecraft/mods`.

## 🔨 Сборка

```powershell
cd '1.8.9-forge'
.\gradlew.bat build
```

```powershell
cd '1.8.9-forge-v3.1'
.\gradlew.bat build
```

Готовый jar появится в `build/libs/`.

> Нужен JDK: **21** для Fabric 1.21.x, **8** для Forge 1.16.5 и 1.8.9 (там ещё старый Gradle 4.5).

## 🗂 Структура

```
1.8.9-forge/   -> исходники + готовый jar
1.8.9-forge-v3.1/   -> исходники + готовый jar
```

## 📄 Лицензия

MIT — делай что хочешь, только сохрани копирайт. См. [LICENSE](LICENSE).

---

Часть коллекции **ZimSoft** → [все проекты](https://github.com/Zimberkik)

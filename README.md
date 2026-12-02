# SQL Runner

JavaFX alkalmazás, amely csatlakozik egy MySQL szerverhez és lefuttatja a beírt SQL utasítást.

## Futtatás

```bash
docker compose up -d
./mvnw javafx:run
docker compose down
```

Az űrlap alapértékei egy `.env` fájlból is betölthetők (minta: `.env.example`).
A mellékelt `compose.yaml` adatbázisa: `127.0.0.1:3306`, felhasználó `root`, jelszó nélkül, adatbázis `test`.

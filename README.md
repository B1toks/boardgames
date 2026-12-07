# boardgames — клієнт документно-орієнтованої бази даних MongoDB мовою Java

Практична робота №4 з дисципліни «Бази даних». Варіант: **пункт прокату настільних ігор** (програма `boardgames`).
Застосунок Spring Boot з Spring Data MongoDB і драйвером MongoDB для Java зберігає в хмарному кластері **MongoDB Atlas** рядки таблиці
«Облік бронювання ігор та кількості гравців» як документи колекції `boardgames` бази даних `boardgames-db`.

| Файл | Призначення |
|---|---|
| `src/main/resources/bookings.csv` | задана таблиця: назви колонок англійською, усі значення в подвійних лапках |
| `src/main/resources/application.properties` | `spring.data.mongodb.uri=${MONGO_URI}`, `spring.data.mongodb.database=boardgames-db` |
| `GameBooking.java` | клас документа, `@Document(collection = "boardgames")`, поля = колонки CSV |
| `GameBookingRepository.java` | репозиторій `MongoRepository<GameBooking, String>` |
| `BoardgamesApplication.java` | головний клас Spring Boot з меню команд 1–4 |

Колонки CSV: `bookingNumber` (Номер бронювання), `sessionDate` (Дата сеансу), `visitor` (Відвідувач), `game` (Гра),
`minAge` (Вік від, років), `publisher` (Видавець), `publisherCity` (Місто видавця), `players` (Гравців), `gameMechanics` (Механіки гри).

## Кроки для виконання
1. Встановіть Java Development Kit 17 і Maven 3.9 (`MAVEN_HOME`, `%MAVEN_HOME%in` у `Path`).
1. У MongoDB Atlas створіть безкоштовний кластер (M0), користувача бази даних і додайте свою IP-адресу в Network Access.
1. У Data Explorer створіть базу даних `boardgames-db` з колекцією `boardgames` і додайте до неї рядки з `bookings.csv`.
1. Скопіюйте рядок підключення (Connect → Drivers) і задайте його у змінній середовища `MONGO_URI`
   (рядок з паролем **не зберігається** в репозиторії):
   ```powershell
   [Environment]::SetEnvironmentVariable("MONGO_URI", "mongodb+srv://<user>:<password>@<cluster>.mongodb.net/?appName=Cluster0", "User")
   ```
   Назва бази `boardgames-db` задається окремо властивістю `spring.data.mongodb.database`.
1. Виправте кодування консолі: `chcp 65001` і `[Console]::OutputEncoding = [System.Text.Encoding]::UTF8`.
1. Зберіть програму: `mvn clean install`.
1. Запустіть програму: `mvn exec:java -D"exec.mainClass=com.boardgames.BoardgamesApplication"` і виконайте команди 1, 2, 3, 1, 4.

## Команди програми
1. Додати бронювання ігор з CSV-файлу — читає `bookings.csv` і зберігає 12 документів (`saveAll`).
2. Подивитись бронювання ігор — виводить усі документи колекції (`findAll`).
3. Видалити бронювання ігор — видаляє всі документи колекції (`deleteAll`).
4. Вихід.

## Результати виконання програми (MongoDB Atlas)

Програму запущено зі змінною `MONGO_URI` і послідовно виконано команди 1, 2, 3, 1, 4
(перед запуском у колекції Atlas вже було 12 документів, доданих у Data Explorer; ім'я комп'ютера, користувача й адреса кластера в лозі приховані).

```
[INFO] Scanning for projects...
[INFO] 
[INFO] ---------------------< com.boardgames:boardgames >----------------------
[INFO] Building boardgames 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- exec:3.8.0:java (default-cli) @ boardgames ---

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v2.5.4)

2026-12-07 20:00:06.114  INFO 18060 --- [lication.main()] com.boardgames.BoardgamesApplication     : Starting BoardgamesApplication using Java 17.0.12 on <host> with PID 18060 (C:\Projects\boardgames\target\classes started by <user> in C:\Projects\boardgames)
2026-12-07 20:00:06.118  INFO 18060 --- [lication.main()] com.boardgames.BoardgamesApplication     : No active profile set, falling back to default profiles: default
2026-12-07 20:00:06.638  INFO 18060 --- [lication.main()] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data MongoDB repositories in DEFAULT mode.
2026-12-07 20:00:06.713  INFO 18060 --- [lication.main()] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 67 ms. Found 1 MongoDB repository interfaces.
2026-12-07 20:00:07.406  INFO 18060 --- [lication.main()] org.mongodb.driver.cluster               : Cluster created with settings {hosts=[127.0.0.1:27017], srvHost=cluster0.xxxxxxx.mongodb.net, mode=MULTIPLE, requiredClusterType=REPLICA_SET, serverSelectionTimeout='30000 ms', requiredReplicaSetName='atlas-xxxxxx-shard-0'}
2026-12-07 20:00:07.552  INFO 18060 --- [pmz.mongodb.net] org.mongodb.driver.cluster               : Adding discovered server ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017 to client view of cluster
2026-12-07 20:00:07.594  INFO 18060 --- [pmz.mongodb.net] org.mongodb.driver.cluster               : Adding discovered server ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017 to client view of cluster
2026-12-07 20:00:07.595  INFO 18060 --- [pmz.mongodb.net] org.mongodb.driver.cluster               : Adding discovered server ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017 to client view of cluster
2026-12-07 20:00:08.029  INFO 18060 --- [lication.main()] com.boardgames.BoardgamesApplication     : Started BoardgamesApplication in 2.507 seconds (JVM running for 6.355)
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 1
2026-12-07 20:00:08.380  INFO 18060 --- [lication.main()] org.mongodb.driver.cluster               : No server chosen by com.mongodb.client.internal.MongoClientDelegate$1@3869e6fe from cluster description ClusterDescription{type=REPLICA_SET, connectionMode=MULTIPLE, serverDescriptions=[ServerDescription{address=ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017, type=UNKNOWN, state=CONNECTING}, ServerDescription{address=ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017, type=UNKNOWN, state=CONNECTING}, ServerDescription{address=ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017, type=UNKNOWN, state=CONNECTING}]}. Waiting for 30000 ms before timing out
2026-12-07 20:00:08.574  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:6, serverValue:1347}] to ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:08.574  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:1, serverValue:693}] to ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:08.574  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:3, serverValue:693}] to ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:08.574  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:5, serverValue:1217}] to ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:08.574  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:4, serverValue:1216}] to ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:08.574  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:2, serverValue:1314}] to ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:08.600  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Monitor thread successfully connected to server with description ServerDescription{address=ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017, type=REPLICA_SET_SECONDARY, state=CONNECTED, ok=true, minWireVersion=0, maxWireVersion=25, maxDocumentSize=16777216, logicalSessionTimeoutMinutes=30, roundTripTimeNanos=566168200, setName='atlas-xxxxxx-shard-0', canonicalAddress=ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017, hosts=[ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017, ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017, ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017], passives=[], arbiters=[], primary='ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017', tagSet=TagSet{[Tag{name='availabilityZone', value='eun1-az3'}, Tag{name='cacheState', value='READY'}, Tag{name='diskState', value='READY'}, Tag{name='nodeType', value='ELECTABLE'}, Tag{name='provider', value='AWS'}, Tag{name='region', value='EU_NORTH_1'}, Tag{name='workloadType', value='OPERATIONAL'}]}, electionId=null, setVersion=126, topologyVersion=TopologyVersion{processId=6b16f4fc166c443f02d3bd15, counter=3}, lastWriteDate=Mon Dec 07 19:58:58 CET 2026, lastUpdateTimeNanos=192481466235600}
2026-12-07 20:00:08.602  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Monitor thread successfully connected to server with description ServerDescription{address=ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017, type=REPLICA_SET_SECONDARY, state=CONNECTED, ok=true, minWireVersion=0, maxWireVersion=25, maxDocumentSize=16777216, logicalSessionTimeoutMinutes=30, roundTripTimeNanos=566195700, setName='atlas-xxxxxx-shard-0', canonicalAddress=ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017, hosts=[ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017, ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017, ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017], passives=[], arbiters=[], primary='ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017', tagSet=TagSet{[Tag{name='availabilityZone', value='eun1-az1'}, Tag{name='cacheState', value='READY'}, Tag{name='diskState', value='READY'}, Tag{name='nodeType', value='ELECTABLE'}, Tag{name='provider', value='AWS'}, Tag{name='region', value='EU_NORTH_1'}, Tag{name='workloadType', value='OPERATIONAL'}]}, electionId=null, setVersion=126, topologyVersion=TopologyVersion{processId=6b16f49fdf8118b22e1dcb67, counter=4}, lastWriteDate=Mon Dec 07 19:58:58 CET 2026, lastUpdateTimeNanos=192481466235700}
2026-12-07 20:00:08.602  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Monitor thread successfully connected to server with description ServerDescription{address=ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017, type=REPLICA_SET_PRIMARY, state=CONNECTED, ok=true, minWireVersion=0, maxWireVersion=25, maxDocumentSize=16777216, logicalSessionTimeoutMinutes=30, roundTripTimeNanos=566197700, setName='atlas-xxxxxx-shard-0', canonicalAddress=ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017, hosts=[ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017, ac-xxxxxxx-shard-00-00.xxxxxxx.mongodb.net:27017, ac-xxxxxxx-shard-00-02.xxxxxxx.mongodb.net:27017], passives=[], arbiters=[], primary='ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017', tagSet=TagSet{[Tag{name='availabilityZone', value='eun1-az2'}, Tag{name='cacheState', value='READY'}, Tag{name='diskState', value='READY'}, Tag{name='nodeType', value='ELECTABLE'}, Tag{name='provider', value='AWS'}, Tag{name='region', value='EU_NORTH_1'}, Tag{name='workloadType', value='OPERATIONAL'}]}, electionId=7fffffff0000000000000119, setVersion=126, topologyVersion=TopologyVersion{processId=6b16f4cdb37736453b8f3e22, counter=6}, lastWriteDate=Mon Dec 07 19:58:58 CET 2026, lastUpdateTimeNanos=192481466235700}
2026-12-07 20:00:08.604  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Setting max election id to 7fffffff0000000000000119 from replica set primary ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:08.604  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Setting max set version to 126 from replica set primary ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:08.604  INFO 18060 --- [ngodb.net:27017] org.mongodb.driver.cluster               : Discovered replica set primary ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017
2026-12-07 20:00:09.451  INFO 18060 --- [lication.main()] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:7, serverValue:1065}] to ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017
12 документів з рядками бронювання ігор завантажено з CSV.
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 2
Знайдено 24 документів бронювання ігор:
GameBooking { id="6b1701f281116f487cce9a27"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b1701f281116f487cce9a28"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="6"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b1701f281116f487cce9a29"
 bookingNumber="502"
 sessionDate="03.09.2026"
 visitor="Остап Левченко"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b1701f281116f487cce9a2a"
 bookingNumber="502"
 sessionDate="03.09.2026"
 visitor="Остап Левченко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b1701f281116f487cce9a2b"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="5"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b1701f281116f487cce9a2c"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="4"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b1701f281116f487cce9a2d"
 bookingNumber="504"
 sessionDate="07.09.2026"
 visitor="Марія Руденко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="6"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b1701f281116f487cce9a2e"
 bookingNumber="504"
 sessionDate="07.09.2026"
 visitor="Марія Руденко"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b1701f281116f487cce9a2f"
 bookingNumber="505"
 sessionDate="09.09.2026"
 visitor="Остап Левченко"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b1701f281116f487cce9a30"
 bookingNumber="505"
 sessionDate="09.09.2026"
 visitor="Остап Левченко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="5"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b1701f281116f487cce9a31"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b1701f281116f487cce9a32"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="4"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b1702383308f446165c79f4"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b1702383308f446165c79f5"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="6"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b1702383308f446165c79f6"
 bookingNumber="502"
 sessionDate="03.09.2026"
 visitor="Остап Левченко"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b1702383308f446165c79f7"
 bookingNumber="502"
 sessionDate="03.09.2026"
 visitor="Остап Левченко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b1702383308f446165c79f8"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="5"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b1702383308f446165c79f9"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="4"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b1702383308f446165c79fa"
 bookingNumber="504"
 sessionDate="07.09.2026"
 visitor="Марія Руденко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="6"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b1702383308f446165c79fb"
 bookingNumber="504"
 sessionDate="07.09.2026"
 visitor="Марія Руденко"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b1702383308f446165c79fc"
 bookingNumber="505"
 sessionDate="09.09.2026"
 visitor="Остап Левченко"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b1702383308f446165c79fd"
 bookingNumber="505"
 sessionDate="09.09.2026"
 visitor="Остап Левченко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="5"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b1702383308f446165c79fe"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b1702383308f446165c79ff"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="4"
 gameMechanics="Асоціації; Командна гра"
}
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 3
Бронювання ігор видалено.
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 1
12 документів з рядками бронювання ігор завантажено з CSV.
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 4
2026-12-07 20:00:09.947  INFO 18060 --- [ionShutdownHook] org.mongodb.driver.connection            : Closed connection [connectionId{localValue:7, serverValue:1065}] to ac-xxxxxxx-shard-00-01.xxxxxxx.mongodb.net:27017 because the pool has been closed.
```

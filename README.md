# Codex Naturalis

## 🚀 Avvio rapido (showcase)

**Requisito unico: Java 21+** (Maven non serve: se manca, gli script lo scaricano da soli in `.tools/`).

- Windows: `winget install EclipseAdoptium.Temurin.21.JDK`
- macOS: `brew install --cask temurin@21`
- Linux: `sudo apt install openjdk-21-jdk`

### Con un doppio click / da terminale

```bash
# Windows (oppure doppio click su start.bat)
.\start.bat            # = demo: server + 2 client grafici, pronta per una partita a 2
.\start.bat server     # solo server (porta 8080)
.\start.bat gui 192.168.1.10   # client grafico verso un server su un altro PC
.\start.bat cli        # client da terminale
.\start.bat build      # ricompila il jar

# macOS / Linux: stessi comandi con ./start.sh
```

La prima esecuzione compila il progetto (1-3 minuti per scaricare le dipendenze); dopo parte subito.

### Da VS Code

1. `File → Open Folder…` → questa cartella. Installa l'**Extension Pack for Java** quando VS Code lo propone.
2. Aspetta che in basso a destra finisca l'import del progetto Maven (icona `{ }` / "Java: Ready").
3. Pannello **Run and Debug** (`Ctrl+Shift+D`) → scegli **"Partita demo: server + 2 client GUI"** → ▶️.
   - Ci sono anche le configurazioni singole: *Server*, *Client GUI*, *Client CLI* e *Partita mista*.
4. In alternativa `Ctrl+Shift+B` lancia la demo tramite il jar (`start.bat demo`).

### Partita in classe su più PC

Un PC avvia `start.bat server` (il log mostra l'IP locale, es. `Local IP addresses: [10.2.3.149]`);
gli altri avviano `start.bat gui 10.2.3.149`. Serve la stessa rete e la porta 8080 aperta nel firewall.

> ⚠️ Il jar precompilato in `deliveries/` contiene le librerie grafiche JavaFX **solo per macOS**:
> su Windows/Linux la GUI parte solo dal jar ricompilato in `target/` (lo fanno gli script).
> Server e CLI del jar in `deliveries/` funzionano ovunque.

---

## Getting Started

This project is a Java implementation of the board
game [Codex Naturalis](https://www.craniocreations.it/prodotto/codex-naturalis) developed by [_Cranio
Creations_](https://www.craniocreations.it/).

The prebuild jar files are available in the `deliveries` folder.

If you feel brave enough to compile the project yourself, you can do so by running the following command in the root

```shell
mvn clean package
```

to start locate the `codex-naturalis.jar` file either in the `target` or `deliveries` folder and run it with the
following
command

```shell
# to start the server
java -jar codex-naturalis.jar --server

# to start the client in CLI mode
java -jar codex-naturalis.jar --cli --server-url="192.168.0.1"

# to start the client in GUI mode
java -jar codex-naturalis.jar --server-url="192.168.0.1"
```

> **Note:** The `--server-url` flag is optional and is used to specify the server's IP address, if not provided the
> client
> will try to connect to `localhost`.

## Roadmap

Here is a list of the features that are currently implemented and the ones that are still missing.

- ✅️ **CLI** - The CLI is fully implemented.
- ✅ **GUI** - The GUI is fully implemented.
- ✅ **Game Logic** - The game logic is fully implemented and tested. (
  see [Board.java](src/main/java/it/polimi/ingsw/lb03/models/Board.java), [BoardTest.java](src/test/java/it/polimi/ingsw/lb03/models/BoardTest.java))
- ✅ **Network** - The network is fully implemented.

### Advanced Features

- ✅ **Multi Match** - The server can handle multiple matches at the same time.
- ⛔ **Persistence** - No plans to implement this feature.
- ⛔ **Connection Resilience** - No plans to implement this feature.
- ⛔ **Chat** - No plans to implement this feature.

## Team

- [Lorenzo Moretti](https://github.com/ilmorris) - `lorenzo4.moretti@mail.polimi.it`
- [Luca Zani](https://github.com/zaniluca) - `luca2.zani@mail.polimi.it`
- [Lorenzo Amedeo Albani](https://github.com/AlbaniLorenzo) -`lorenzoamedeo.albani@mail.polimi.it`
- [Biagio Malinverno](https://github.com/BiagioMalinverno10786806) -`biagio.malinverno@mail.polimi.it`

## License

[**Codex Naturalis**](https://www.craniocreations.it/prodotto/codex-naturalis) is the property of [_Cranio
Creations_](https://www.craniocreations.it/) and all of the copyrighted graphical assets used in this project were
supplied by [**Politecnico di Milano**](https://www.polimi.it/) in collaboration with their rights' holders.

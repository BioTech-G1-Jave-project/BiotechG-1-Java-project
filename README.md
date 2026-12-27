# Laboratory Management System
Shaggar Institute of Technology — Java laboratory inventory application.

## Folders
- `frontend/`: stylesheet, browser JavaScript, institutional logo, laboratory background, and offline design preview.
- `backend/`: Java business logic, authentication, persistence and `LabWeb.java` (HTTP server and dynamic HTML renderer).
- `tests/`: Java and Python integration tests. These use temporary or sample records.
- `docs/`: previous-release references and historical test results.

The live app is server-rendered; `frontend/design-preview.html` is not the live app. It simulates authentication and does not include every latest account feature. Java class filenames retain their exact names to match public class declarations.

## Start on Windows
Install JDK 17 or newer and make sure `java -version` and `javac -version` work in CMD. Extract this archive and open CMD in the folder containing this README. For a new installation, run `setup-account.bat` once to create a technician account. Then run `run.bat` and open http://127.0.0.1:8080. Keep the server running. On Linux/macOS, use `bash setup-account.sh` and `bash run.sh`.

For an existing installation, stop the old server, back up its data, and copy its `data/` directory privately to this new project root. Do not run account setup again if you already have an account. Never upload this directory to GitHub.

## Eclipse
Create a non-modular Java project using this root. Mark `backend/` as a Java source folder, and `tests/` as an optional Java source folder. Do not create module-info.java. Use the root launch scripts in an interactive terminal for account setup. The server working directory must be this project root so it can find frontend assets.

## Run tests
From the project root (JDK 17+; Python 3 for HTTP tests):

```sh
mkdir -p build
javac --release 17 -d build backend/*.java tests/*.java
java -cp build InventorySystemTests
python tests/smoke_test.py
python tests/account_security_test.py
```

On Windows use `mkdir build` if it does not exist, and `javac --release 17 -d build backend\*.java tests\*.java`.

## GitHub
Upload the contents of this folder, including `.gitignore`. Do not upload `data/`, `backups/`, `build/`, personal records or credentials. The source repository is not a deployed server. The app remains localhost-only; HTTPS, multi-device access and PWA installation are pending. The approved splash code is retained, but the reported missing-animation issue still requires browser verification.

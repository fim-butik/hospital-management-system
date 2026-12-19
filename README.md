# Hospital Management System

A Java Swing desktop application for practising object-oriented design. It models hospital staff, patients, appointments, rooms, equipment, and a pharmacy. The app starts with fictional example staff and inventory, and stores demo records locally. No server, database, or external libraries are required.

## Run locally

Install JDK 21 or newer and confirm that `javac -version` and `java -version` work in a terminal. Run these commands from the repository root in PowerShell:

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac --release 21 -encoding UTF-8 -d out $files
if ($LASTEXITCODE -eq 0) { java --module-path out -m efimbutakov.hospital/GUI.LoginGUI }
```

On macOS or Linux:

```sh
find src -name '*.java' -print > sources.txt
javac --release 21 -encoding UTF-8 -d out @sources.txt
java --module-path out -m efimbutakov.hospital/GUI.LoginGUI
```

A graphical desktop session is required. The demo has no login or password.

## Try it

1. Admit a fictional patient such as `P1`, `Demo Patient`.
2. Book an appointment for `P1` using an ISO date (`YYYY-MM-DD`).
3. Search for `P1` or the displayed appointment ID.
4. Save, relaunch, and load to verify the patient and appointment are still present. Use Backup to write a separate local snapshot.

## Project layout

- `src/GUI/`: desktop launcher and Swing screens.
- `src/Model/`: hospital entities and business rules.
- `src/util/`: local save, load, and backup.
- `src/module-info.java`: declares the dependency on `java.desktop`.

## Limitations

This is a coursework demo, not a medical records system. Use fictional records only. Data is stored as a local Java object snapshot; do not load snapshots from other people. Appointment booking uses the first seeded doctor and does not check the doctor's schedule. There is no production authentication or database.

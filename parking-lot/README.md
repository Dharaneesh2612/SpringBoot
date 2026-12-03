# Parking Garage

A small Java console application for managing a multi-floor parking garage. This is a fresh implementation built from general parking-lot design ideas, with the linked DAY07 project used only as a reference for the problem domain.

## Features

- Assigns bikes, cars, and trucks to the smallest compatible available space.
- Tracks active and completed parking tickets.
- Rejects duplicate active vehicle registrations and invalid checkout times.
- Bills at an hourly vehicle rate, with partial hours rounded up and a one-hour minimum.
- Shows per-floor availability.

## Run

From the project folder in PowerShell:

```powershell
$files = Get-ChildItem -Recurse -Path src\main\java -Filter *.java | Select-Object -ExpandProperty FullName
javac -d out $files
java -cp out parkinglot.Main
```

Commands:

```text
park <BIKE|CAR|TRUCK> <registration>
exit <ticket-id>
status
tickets
help
quit
```

## Run the behavior checks

```powershell
$files = Get-ChildItem -Recurse -Path src\main\java,src\test\java -Filter *.java | Select-Object -ExpandProperty FullName
javac -d out $files
java -cp out parkinglot.ParkingGarageTest
```

Design reference: [DAY07 Parking Lot LLD](https://github.com/aishwariya192006/training/tree/main/DAY07). No source files from that project are included here.

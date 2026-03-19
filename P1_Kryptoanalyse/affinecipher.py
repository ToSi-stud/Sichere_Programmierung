#! /usr/bin/env python3
from aclib import *
import sys

#abfangen falscher Übergabeparameter
if len(sys.argv) < 4:
    print("Usage: python affinecipher.py <betriebsmodus: e/d> <Schlüssel> <File>")
    sys.exit(1)
if len(sys.argv[2]) != 2 or not sys.argv[2].isalpha():
    print("Schlüssel muss aus 2 BUCHSTABEN bestehen")
    sys.exit(1)
#--> verschlüsseln
if sys.argv[1] == "e":
    #-->schlüssel umwandeln
    #decode wird jeweils mit dem Xten bit des Übergabeparameters durchgeführt, da 1. Buchstabe = a 2. Buchstabe =b
    #de decode eine Liste zurückgibt, muss diese durch Indexreverenzierung des 0. Elements in eine Einzelne Zahl
    #umgewandelt werden
    a = decode(sys.argv[2][0])[0]
    b = decode(sys.argv[2][1])[0]
    #öffenen der Datei und lesen der Zeilen in eine Liste
    file = open(sys.argv[3])
    lines = file.readlines()
    result = ""
    #um mehrfachprüfung des Schlüssels zu vermeiden wird die erste Zeile "manuell" verschlüsselt
    result += acEncrypt(a,b,lines[0])
    if result == "":
        sys.exit(0)
    result += "\n"
    for i in range(1,len(lines)):
        result += acEncrypt(a,b,lines[i])
        result += "\n"
    print(result)

elif sys.argv[1] == "d":
    # schlüssel umwandeln
    # Indexe siehe fall "e"
    a = decode(sys.argv[2][0])[0]
    b = decode(sys.argv[2][1])[0]
    # öffenen der Datei und lesen der Zeilen in eine Liste
    file = open(sys.argv[3])
    lines = file.readlines()
    result = ""
    # um mehrfachprüfung des Schlüssels zu vermeiden wird die erste Zeile "manuell" verschlüsselt
    result += acDecrypt(a, b, lines[0])
    if result == "":
        sys.exit(0)
    for i in range(1, len(lines)):
        result += acDecrypt(a, b, lines[i])
        result += "\n"
    print(result)

# wenn alle Parameter vorhanden sind, der betriebsmodus aber nicht korrekt ist
else:
    print("Usage: python affinecipher.py <betriebsmodus: e/d> <Schlüssel> <File> \n"
          "modus e für verschlüsselung \n"
          "modus d für entschlüsselung")

#! /usr/bin/env python3
import sys
from ablib import *
from aclib import decode

if len(sys.argv) < 2:
    print("Usage: affinebreaker.py <filename>")
    sys.exit(1)


with open(sys.argv[1], "r") as file:
    #auslesen des files
    text = file.read()
    #umwandeln des strings 'text' in eine Liste aus zu den Buchstaben korrespondierenden Zahlen
    char_list = decode(text)
    #berechnen häufigkeit der einzelnen buchstaben
    freq_table = computeFrequencyTable(char_list)
    #sortieren der buchstaben nach häufigkeit (absteigend), erste 6 elemente
    char_list = computeMostFrequendChars(freq_table, 6)
    #bilden aller möglichen buchstabenpaare, beginnend mit den buchstaben mit der höchsten häufigkeit
    #dadurch steigt die wahrscheinlichkeit bereits am Anfang ein paar mit N und E zu haben
    keyPairs = computeKeyPairs(char_list)
    analyzeCipherText(text, keyPairs)


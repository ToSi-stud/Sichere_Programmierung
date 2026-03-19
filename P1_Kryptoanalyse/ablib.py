from aclib import acDecrypt

def gcd(x, y):
    """
    berechnet den kleinsten gemeinsamen teiler von x und y
    :param x: zahl 1
    :param y: zahl 2
    :return: ggt
    """
    if y==0:
        return x
    else:
        return gcd(y, x%y)


def computeFrequencyTable(char_list):
    '''
    Zählt die Anzahl aller buchstaben in einer tupleListe und sortiert diese alphabetisch
    :param char_list: liste von buchstaben
    :return: dictionary mit allen buchstaben und ihren häufigkeiten
    '''
    p = {}
    #buchstaben zählen
    for letter in char_list:
        if letter not in p:
            p[letter] = 1
        else:
            p[letter] += 1
    #Keys des dictionary sortiert in einer Neuen liste Speichern
    sortiert = sorted(p.keys())
    result = {}
    #Die sortierten Keys in das neue Dictionary in sortierter Reihenfolge speichern und entsprechende werte anfügen
    for key in sortiert:
        result[key] = p[key]
    return result

def printFrequencyTable(freq_table):
    '''
    gibt die FrequencyTable mit den tatsächlichen Buchstaben und nicht ihren korrespondierenden Zahlen aus
    :param freq_table: dictionary mit buchstaben (als Zahlen in Z26) und ihrer häufigkeit
    :return:
    '''
    offset = ord("a")
    for key in freq_table.keys():
        keyBuchstabe = chr(key+offset) # zahl in buchstabe nach ASCII umwandeln (offset 97 da ASCII a = 97 bei ASCII)
        print("{} : {}".format(keyBuchstabe,freq_table[key]))

def computeMostFrequendChars(freq_table, n):
    '''
    Sortiert ein Dictionary mit Buchstabenhäufigkeiten absteigend nach den Values und gibt die n höchsten zurück
    :param freq_table: Dictionary mit buchstaben und ihrere Häufigkeit
    :param n: Anzahl der gewollten ausgegebenen Buchstaben
    :return: Häufigste n buchstaben als Liste
    '''
    #umdrehen der Tuple in freq_table.items() da sorted bei tupeln nach dem 1. element sortiert (sekundär nach dem 2.)
    tmp= []
    for (k,v) in freq_table.items():
        tmp.append((v,k))
    #tmp also umgedrehte tupel aus freq_table sortieren (primär nach dem ersten sekundär nach dem 2. element)
    # reversed=true da absteigend sortiert werden soll
    sortiert = sorted(tmp, reverse=True)
    #n häufigste buchstabenwerte in Liste speichern und zurückgeben
    list = []
    for i in range(n):
        list.append(sortiert[i][1])
    return list

def computeKeyPairs(char_list):
    '''
    bildet das Kreuzprodukt von allen verschiedenen chars in einer Liste und gibt dieses als TupleListe aus
    :param char_list:
    :return: Kreuzprodukt der chars
    '''
    result = []
    #bildet kreuzprodukt aus unterschiedlichen buchstaben
    for letter in char_list:
        for letter2 in char_list:
            if letter != letter2:
                result.append((letter, letter2))
    return result

def analyzeCipherText(cipher_text, char_pairs):
    #iterieren durch alle paare
    print(f"Ergebnis der Entschlüsselung {" ":<30} Schlüssel")
    offset = ord("a") #offset zur umwandlung in buchstaben
    for pair in char_pairs:
        #für jedes paar schlüssel berechnen
        a = (3*(pair[1]-pair[0])) % 26
        b = (pair[0]-4*a) % 26
        #prüfen ob a ein valider SChlüsselteil ist (muss teilerfremd zu 26 sein)
        if gcd(a, 26) == 1:
            #entschlüsseln und ausgeben
            print("{}{:<5}({},{}) entspricht ({},{})".format(acDecrypt(a,b,cipher_text[:50])," ",a,b,
                                                  chr(a+offset),chr(b+offset)))


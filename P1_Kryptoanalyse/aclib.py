def decode(text):
    '''
    Iterieren durch den Text, wenn die Stelle ein Buchstabe ist diesen in die Zahl umwandeln
    und zu Liste hinzufügen
    :param text:
    :return liste mit den zu den Buchstaben Korrespondierenden Zahlen
    '''
    result = []
    text = text.lower() # damit alles in der ASCII Tabelle innerhalb eines Alphabets behandelt werden kann
    offset= ord("a") #offset damit a = 0 und nicht das korrespondierende im Zeichensatz
    for letter in text:
        if letter.isalpha():
            result.append(ord(letter)-offset)# offest bsp in ASCII -97 da hier a=0 sein soll in ascii a aber 97 ist
    return result

def encode(char_list):
    '''
    Iterieren durch alle Zahlen der Liste, umwandeln der Zahlen in buchstaben und hinzufügen
    zum String
    :param char_list:
    :return string der in Buchstaben umgewandelten Zahlen:
    '''
    result = ""
    offset = ord("a")
    for number in char_list:
            result +=(chr(number+offset)) # +97, da in unserer Notation a=0 aber in ASCII a=97 (siehe decode)
    return result

keytabel = {1:1,
            3:9,
            5:21,
            7:15,
            9:3,
            11:19,
            15:7,
            17:23,
            19:11,
            21:5,
            23:17,
            25:25}

def acEncrypt(a,b,plain_text):
    '''
    Umwandeln der Nachricht in Zahlen. Iterieren durch die Zahlen und veränderung jeder Zahl nach der Formel
    der Chiffre.-> Ausgabe
    :param a: 1. Teil des SChlüssels
    :param b: 2. Teil des SChlüssels
    :param plaintext:
    :return: verschlüsselte (Groß) Buchstaben
    '''
    if a not in keytabel.keys():
        print("Invalid Key")
        return ""
    #Plaintext in liste von Zahlen Umwandeln
    numbers = decode(plain_text)
    #zahlen nach Affiner Chiffre "verschlüsseln"
    #for i in range, da wir auf die Indexe der Liste zugreifen müssen
    for i in range(len(numbers)):
        numbers[i] = (a*numbers[i] + b)%26
    #in wort und großbuchstaben umwandlen und zurückgeben
    return encode(numbers).upper()

def acDecrypt(a,b,cypher_text):
    '''
    ENtschlüsselt einen Text mit dem SChlüssel (a,b)
    :param a: 1. teil des Schlüssels
    :param b: 2. teil des SChlüssels
    :param cypher_text: verschlüsselte Nachricht
    :return: entschlüsselte Nachricht
    '''
    if a not in keytabel.keys():
        print("Invalid Key")
        return ""
    #Cyphertext in zahlen umwnadlen
    numbers = decode(cypher_text)
    # a in inverses umwandel
    a = keytabel[a]
    #verschlüsselung rückgängig machen (for i in range siehe oben)
    for i in range(len(numbers)):
        numbers[i] = ((numbers[i] - b)*a) %26
    return encode(numbers)






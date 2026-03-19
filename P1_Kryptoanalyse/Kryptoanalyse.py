from aclib import *

#----------------------TestCases----------------------------------------------
# da decode eine liste zur?ck gibt muss zur verwendung des schl?ssels noch ein Index angegeben werden
#----------------------TestCase: strenggeheim verschl?sseln-------------------

cyperText = acEncrypt(decode("d")[0],decode("b")[0],"strenggeheim")
#print(cyperText)

#----------------------TestCase: Entschl?sseln--------------------------------
plaintext = acDecrypt(decode("p")[0],decode("i")[0],"IFFYVQMJYFFDQ")
#print(plaintext)



import os

path = os.getcwd() #percorso del file corrente
print(path)

def calcMedia(et):
    toteta = 0
    
    for i in range(len(et)):
        toteta += int(et[i])
        
    media = toteta/len(et)

    return f"La media delle eta è: {media}"


f = open("input.txt", 'r', encoding= "utf-8")

f.close()

with open("input.txt", 'r', encoding= "utf-8") as f:
    persone = []
    eta = []
    sesso = []
    
    for i in f:
        i = i.replace(": ", ", ").replace("\n","").split(", ")
        
        persone.append(i[0])
        eta.append(i[1])
        sesso.append(i[2])
        
    print(calcMedia(eta))
    print(f"Il numero degli utenti è: {len(persone)}")
    
with open("output.txt", 'w', encoding= "utf-8") as f:
    f.write(calcMedia(eta))
    f.write(f"\nIl numero degli utenti è: {len(persone)}")
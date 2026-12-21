nomi = []
presenze = []
lezioni = 10

with open("input1.txt", 'r', encoding= "utf-8") as rf:
    for i in rf:
        i = riga.split(":")
        
        nomi.append(i[0])
        presenze.append(i[1])
        
with open("input1.txt", 'r', encoding= "utf-8") as rf:
    lezioni += 1
    i = 0
    
    for riga in f:
        scelta = int(input("1. Se vuoi aggiungere qualcosa al registro"))
        
        if scelta == 1:
            f.write(f"{nome}: {presenze}")
            i += 1
#definiamo una lista
capoluoghi = ["tn", "mi", "cr", "bz", "ca", "na", "av", "sa"]

#creo un ciclo che scorrendo la lista trasforma tutte le stringhe in uppercase
for i in range(0, len(capoluoghi)):
    capoluoghi[i] = capoluoghi[i].capitalize()
    
#mando in stampa la lista
print(capoluoghi)
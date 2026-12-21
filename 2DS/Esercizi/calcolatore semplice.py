n1 = float(input("inserisci un numero: "))
n2 = float(input("inserisci un numero: "))
operazione = int(input("Seleziona l'operazione da eseguire   1=addizione   2=sottrazione   3=moltipolicazione   4=divisione: "))
risultato = 0

def controlloOperazione(operazione):
    while operazione > 4 or operazione < 1:
        operazione = int(input("devi inserire un numero tra 1 e 4!!   1=addizione   2=sottrazione   3=moltipolicazione   4=divisione: "))
   
def Addizione(operazione, n1, n2, risultato):
    
    risultato = n1+n2
    print("il risultato è uguale a ", risultato)
def Sottrazione(operazione, n1, n2, risultato):
    risultato = n1-n2
    print("il risultato è uguale a ", risultato)
def Moltiplicazione(operazione, n1, n2, risultato):
    risultato = n1*n2
    print("il risultato è uguale a ", risultato)
def Divisione(operazione, n1, n2, risultato):
    if n1 == 0 and n2 == 0:
        print("l'operazione è indeterminata")
    else:
        while n2 == 0:
            n2 = float(input("non puoi dividere un numero per 0, cambia numero "))
    if operazione == 4:
        risultato = n1/n2
        print("il risultato è uguale a ", risultato)

controlloOperazione(operazione)
if operazione == 1:
    print(Addizione(operazione, n1, n2, risultato))
elif operazione == 2:
    print(Sottrazione(operazione, n1, n2, risultato))
elif operazione == 3:
    print(Moltiplicazione(operazione, n1, n2, risultato))
elif operazione == 4:
    print(Divisione(operazione, n1, n2, risultato))
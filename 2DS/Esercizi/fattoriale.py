print("benvenuto nella calcolatrice del fattoriale e del semifattoriale!")

Operazione = int(input("vuoi fare il fattoriale o il semi fattoriale di un numero: Fattoriale = 1, Semifattoriale = 2"))
num = int(input("inserisci il numero di cui vuoi fare il fattoriale: "))

def controlloOp(Operazione):
    while 1 < Operazione < 2:
        Operazione = int(input("puoi scegliere soltanto: Fattoriale=1 e Semifattoriale=2: "))

def fattoriale(num):
    while num < 1:
        num = int(input("il fattoriale può essere calcolato solo nei numeri positivi: "))
    Flag = 1
    while 1 < num:
        Flag = Flag * num
        num -= 1
    return "il risultato del fattoriale è " + str(Flag)

def semifattoriale(num):
    Flag = 1
    while 1 < num:
        Flag = Flag * num
        num -= 2
    return "il risultato del semifattoriale è " + str(Flag)

print(controlloOp(Operazione))

if operazione == 1:
    print(fattoriale(num))
else:
    print(semifattoriale(num))
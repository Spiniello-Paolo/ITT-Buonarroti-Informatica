print("Un vero consigliere prende decisioni per il bene del regno?")

leonardo_passato = bool(input("Dimmi se Leonardo è degno (True) oppure no (False): "))
isabella_passato = bool(input("Dimmi se Isabella è degna (True) oppure no (False): "))
federico_passato = bool(input("Dimmi se Federico è degno (True) oppure no (False): "))

if leonardo_passato and  isabella_passato and federico_passato == True:
    print("Tutti sono degni consiglieri")
    
elif leonardo_passato or isabella_passato or federico_passato == True:
    print("C'è almeno un degno consigliere")
    
else:
    print("Non c'è alcun degno consigliere")
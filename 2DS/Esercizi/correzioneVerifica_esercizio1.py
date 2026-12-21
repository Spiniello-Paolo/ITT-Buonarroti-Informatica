n_pag = int(input("Quante pagine ha il libro che intendi leggere: "))
ritmo_let = int(input("Quante pagine riesci a leggere in un minuto: "))

def tempo_let(n_pag, ritmo_let):
    ritmo_leth = ritmo_let * 60
    temp_let = n_pag / ritmo_leth
    return temp_let

tempo = tempo_let(n_pag, ritmo_let)
tempo_min = (tempo - int(tempo)) * 60

print(int(tempo), "ore e ", int(tempo_min), "minuti.")
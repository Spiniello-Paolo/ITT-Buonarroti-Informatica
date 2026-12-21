d = int(input("quanto è lunga la maratona in km: "))
v = int(input("qual è la tua velocità media in km/h: "))

def tempo_tot(km, vel):
    temp_totale = d/v
    return temp_totale

tempo = tempo_tot(d, v)
tempo_min = (tempo - int(tempo)) * 60

print("la percorrenza della maratona durerà ", int(tempo), "ore e ", tempo_min)
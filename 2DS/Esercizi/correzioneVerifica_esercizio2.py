def conv_peso(a):
    libbre = f"\n{a} chili sono {a * 2.20462} libbre"
    return libbre

def conv_temp(a):
    f = f"{a} gradi centigradi sono {a * (9/5) + 32} farenheit"
    return f

def conv_valuta(a):
    d = f"{a} euro sono {a * 1.1} dollari"
    return d

massa = int(input("Scrivi il valore della massa da convertire: "))
temp = int(input("Scrivi il valore della temperatura da convertire: "))
valuta = int(input("Scrivi il valore della valuta da convertire: "))

print(conv_peso(massa))
print(conv_temp(temp))
print(conv_valuta(valuta))
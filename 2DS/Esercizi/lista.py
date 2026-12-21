lista_spesa = ["pane", "uova", "pizza", "peperoni", "mele", "nutella"]

for i in range(0, len(lista_spesa)):
    print(f"-{lista_spesa[i]}\n posizione: {i+1}\n")
print(lista_spesa[2:5])

lista = list("parola")
print(lista)

a = "pane.uova pizza peperoni mele nutella"
b = a.split(".")
print(b)
b = a.split(" ")
print(b)
b = a.split("a")
print(b)

c = [3, 4, 5, 1, 2]
print("\nminimo della lista", min(c))
print("massimo della lista", max(c))
print("somma della lista", sum(c))
c.sort()
print("\n", c)

lista_spesa.sort() #se la lista è composta da stringhe .sort le ordina in alfabetico
print(lista_spesa)

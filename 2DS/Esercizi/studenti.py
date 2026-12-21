#scrivi un  programma che gestisca una lista di studenti

#scelta per aggiungere , rimuovere, controllare se uno studente è presente e stampare la lista degli studenti

stud = []

while True:
    scelta = input("Cosa vuoi fare: \n scrivi aggiungere se vuoi aggiungere uno studente. \nscrivi rimuovere se vuoi rimuovere uno studente. \n scrivi controllo per controllare se è presente uno studente\n se vuoi uscire dal programma premi invio: ")
    scelta = scelta.lower()

    match scelta:
        case scelta == "aggiungere":
            stud.append(input("Inserisci lo studente da aggiungere: "))
            
        case scelta == "togliere":
            stud.remove()
            
        case scelta == "controllo":
            controllo = input("Inserisci il nome dello studente da verificare")
            
            if stud.count(controllo) == True:
                print(f"lo studente {controllo} è presente")
            else:
                print(f"lo studente {controllo} è assente")
            
        case _:
            print("Non sono riuscito ad interpretare la tua scelta")
            
        
    
d = float(input("Quanta distanza vuoi convertire: "))
vel = float(input("Quanta velocità vuoi convertire: "))
Vol = float(input("Quanto volume vuoi convertire: "))

def conv_dis(a):
    miglia = f"\n{a} chilometri sono {a * 0.621371} miglia"
    return miglia

def conv_vel(a):
    migliah = f"{a} chilometri orari sono {a * 0.621371} miglia orarie"
    return migliah

def conv_vol(a):
    galloni = f"{a} litri sono {a * 0.264172} galloni"
    return galloni

print(conv_dis(d))
print(conv_vel(vel))
print(conv_vol(Vol))

from abc import ABC, abstractmethod


class Operable(ABC):

    @abstractmethod
    def iniciarOperacion(self):
        pass

    @abstractmethod
    def finalizarOperacion(self):
        pass



class UnidadEntrega(ABC):

    def __init__(self, identificador, nombre, capacidad, zona):
        self.identificador = identificador
        self.nombre = nombre
        self.capacidadCarga = capacidad
        self.zonaOperacion = zona

    def mostrarInformacion(self):
        print(f"ID: {self.identificador}")
        print(f"Nombre: {self.nombre}")
        print(f"Capacidad: {self.capacidadCarga}")
        print(f"Zona: {self.zonaOperacion}")

    @abstractmethod
    def realizarEntrega(self):
        pass



class Bicicleta(UnidadEntrega, Operable):

    def __init__(self, id, nombre, capacidad, zona, canasta, pedaleo):
        super().__init__(id, nombre, capacidad, zona)
        self.tieneCanasta = canasta
        self.tipoPedaleo = pedaleo

    def realizarEntrega(self):
        print("Entrega bicicleta")

    def iniciarOperacion(self):
        print("Bicicleta iniciando operación")

    def finalizarOperacion(self):
        print("Bicicleta finalizando operación")



class Motocicleta(UnidadEntrega, Operable):

    def __init__(self, id, nombre, capacidad, zona, cilindraje):
        super().__init__(id, nombre, capacidad, zona)
        self.cilindraje = cilindraje

    def realizarEntrega(self):
        print("Entrega moto️")

    def iniciarOperacion(self):
        print("Motocicleta iniciando operación")

    def finalizarOperacion(self):
        print("Motocicleta finalizando operación")



class Drone(UnidadEntrega, Operable):

    def __init__(self, id, nombre, capacidad, zona, altura, bateria):
        super().__init__(id, nombre, capacidad, zona)
        self.alturaMaxima = altura
        self.nivelBateria = bateria

    def realizarEntrega(self):
        print("Entrega drone ")

    def iniciarOperacion(self):
        print("Drone iniciando operación")

    def finalizarOperacion(self):
        print("Drone finalizando operación")



unidades = [
    Bicicleta("B1", "angel", 10, "Centro", True, "Manual"),
    Motocicleta("M1", "juan", 50, "Norte", 150),
    Drone("D1", "javier", 5, "Sur", 100, 80)
]

for u in unidades:
    u.mostrarInformacion()
    u.realizarEntrega()
    print("------------------")
# Construir imagenes PAKCER
packer init xx.pkr.hcl
packer build xx.pkr.hcl

# Editar la red

nano /etc/netrwork/interfaces
==>cambiar la IP y Gateway

auto lo
iface lo inet loopback

# Para editar la red si esta vacio
-- nano /etc/network/interfaces
auto eth0
iface eth0 inet static
    address 192.168.73.20
    netmask 255.255.255.0
     gateway 192.168.73.2

# para editar nomad.d si esta vacio
-- nano /etc/nomad.d/nomad.hcl



## Reinicar la red

rc-service netowrking restart
==> cambiar la IP y GATEWAY

## Configuracion Nomad
💡
nano /etc/nomad.d/nomad.hcl
==> cambiar la IP DEL SERVIDOR


## Reiniciar nomad

/etc/init.d/nomad restart
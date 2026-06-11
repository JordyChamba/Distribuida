# Construir imagenes PAKCER
packer init xx.pkr.hcl
packer build xx.pkr.hcl

# Editar la red

nano /etc/netrwork/interfaces
==>cambiar la IP y Gateway


## Reinicar la red

rc-service netowrking restart
==> cambiar la IP y GATEWAY

## Configuracion Nomad
💡
nano /etc/nomad.d/nomad.hcl
==> cambiar la IP DEL SERVIDOR


## Reiniciar nomad

/etc/init.d/nomad restart
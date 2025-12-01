# Environment Setup
### [Vilson Batista de Santana Neto](mailto:vilsonbsn@yahoo.com.br)

## Context

This document contains descriptive information about how to create the environment to run the Application.

## System Requirements

1. [WSL Ubuntu 22.04](https://learn.microsoft.com/en-us/windows/wsl/install) wsl --install -d Ubuntu-22.04
2. [IntelliJ IDEA 2025.2.5 (Community Edition)](https://download-cdn.jetbrains.com/idea/ideaIU-2025.2.5.exe) **git**, **docker.io**, **docker-buildx**
3. [Docker 29.1.1](https://download.docker.com/win/static/stable/x86_64/docker-29.1.1.zip)

## Required Docker Images

The following docker images are the minimum required to create

```bash
$ docker images
IMAGE                                     ID             DISK USAGE   CONTENT SIZE   EXTRA
mongodb/mongodb-community-server:latest   2d3a3daea978       1.88GB          502MB    U
mysql:8.0                                 f37951fc3753       1.08GB          250MB    U
postgis/postgis:14-3.3-alpine             0821470c08a2        592MB          153MB    U
quay.io/keycloak/keycloak:latest          d0d4037f1752        721MB          251MB    U
```

**NOTE:** _it is recommended to pull these images first due to their size, e.g. run "docker pull mysql:8.0"_

## Required Files

1. **README.md** _(this guideline)_
2. **docker-compose.yml** _(define and manage docker containers)_

## Required Terminals

Typically, 2 terminals are used in the integration environment

1. Windows PowerShell as admin (pwsh.exe / Powershell.exe)
2. WSL Ubuntu 22.04 (ubuntu2204.exe)

## Building Docker Images

### Preparation Steps _(Using Windows PowerShell as admin)_

Extract the files from [docker-29.1.1.zip](https://download.docker.com/win/static/stable/x86_64/docker-29.1.1.zip) 
inside "C:\Program Files\Docker\".

#### Create an Ubuntu distro

```bash
wsl --install -d Ubuntu-22.04
```

### Configuring docker _(Using WSL Ubuntu 22.04)_

#### Using WSL Ubuntu 22.04, Update the local environment

```bash
sudo apt install
sudo apt update
sudo apt upgrade -y
```

#### Install the used packages

```bash
sudo apt install -y python3-pip
sudo apt install -y snapd
sudo apt install -y alsa-utils
sudo apt install -y git
sudo apt install -y tree
sudo apt install -y vim
sudo apt install -y net-tools
sudo apt install -y ca-certificates
sudo apt install -y curl
```

#### Add Docker's official GPG key

```bash
sudo install -m 0755 -d /etc/apt/keyrings
sudo curl -fsSL https://download.docker.com/linux/ubuntu/gpg -o /etc/apt/keyrings/docker.asc
sudo chmod a+r /etc/apt/keyrings/docker.asc
```

#### Add the repository to Apt sources

```bash
sudo tee /etc/apt/sources.list.d/docker.sources <<EOF
Types: deb
URIs: https://download.docker.com/linux/ubuntu
Suites: $(. /etc/os-release && echo "${UBUNTU_CODENAME:-$VERSION_CODENAME}")
Components: stable
Signed-By: /etc/apt/keyrings/docker.asc
EOF
```

#### Update the local environment (again)

```bash
sudo apt update
sudo apt upgrade -y
```

#### Install Docker Daemon

```bash
sudo apt install docker-ce -y
sudo apt install docker-ce-cli -y
sudo apt install containerd.io -y
sudo apt install docker-buildx-plugin -y
sudo apt install docker-compose-plugin -y
sudo chmod 777 /var/run/docker.sock
```

#### Allow access to the ports used by docker-compose.yml
```bash
sudo ufw allow 3306/tcp
sudo ufw allow 8080/tcp
sudo ufw allow 9000/tcp
sudo ufw allow 9092/tcp
sudo ufw allow 27017/tcp
```

#### Edit the resolv.conf file

```bash
vim /etc/resolv.conf
```

Click the "Insert" key on keyboard to start editing the file, and then add/edit a line with the value bellow.

```
nameserver 8.8.8.8
```

Click the "Escape" key on keyboard to start editing the command to process the file edited, and then type ":wq!" and then press the "Enter" key on the keyboard.

After that, it will be needed to restart docker engine.

```bash
sudo service docker restart
```
Or
```bash
sudo systemctl restart docker
```
And then, grant permission to docker.sock
```bash
sudo chmod 777 /var/run/docker.sock
```

#### Check the IP used by the WSL ubuntu 22.04 machine

```bash
ip -4 -o addr show eth0 | awk '{print $4}' | cut -d/ -f1
```
Or
```bash
ip -4 a show eth0 | grep -oP '(?<=inet\s)\d+(\.\d+){3}'
```

copy the result value into clipboard to be used on the next steps.

### Configuring host "wsl_ubuntu_22_04" with the correct IP on ubuntu hosts file

Open the ubuntu host configuration file 
(a.k.a. C:\Windows\System32\drivers\etc\hosts )

```bash
sudo vim /etc/hosts
```

Click the "Insert" key on keyboard to start editing the file, and then add a line with the value copied from the previous step, and the machine name wsl_ubuntu_22_04 to be used on future steps.

```
172.21.76.188 wsl_ubuntu_22_04
```

Click the "Escape" key on keyboard to start editing the command to process the file edited, and then type ":wq!" and then press the "Enter" key on the keyboard.

### Configuring host "wsl_ubuntu_22_04" with the correct IP on windows hosts file

Open the windows host configuration file (a.k.a. C:\Windows\System32\drivers\etc\hosts ) and add a line with the value copied from the previous step, and the machine name wsl_ubuntu_22_04 to be used on future steps.

```
172.21.76.188 wsl_ubuntu_22_04
```

### Configuring IntelliJ with docker _(Using IntelliJ)_

#### Open Tools -> Services -> Docker -> Connection

```
Name: Docker
[x] Detect executable paths automatically
Connect to Docker daemon with: WSL Ubuntu-22.04
```

#### Update .env

Replace all the entries of 172.21.76.188 with the right IP for wsl ubuntu 22.04

#### Update ./user/src/main/resources/application.yml

Replace all the entries of 172.21.76.188 with the right IP for wsl ubuntu 22.04

#### Open docker-compose.yml

Start all services and wait until all containers are up and healthy.
```
/usr/bin/docker compose -f .\docker-compose.yml up -d
```

#### Open keycloak on a browser (e.g. Google Chrome)

1. Open the Keycloak Admin Console (e.g., http://172.21.76.188:8080/admin) with IP for wsl ubuntu 22.04


2. Log in with your admin credentials. (e.g. admin admin) 

Variables "KEYCLOAK_ADMIN" and "KEYCLOAK_ADMIN_PASSWORD" in .env file

3. Select your Realm (e.g., master) in the top-left dropdown.


4. In the left sidebar, click "Clients".


5. Click the button "Create Clients".


6. Fill the field "Client Id".


7. Click "Next".


8. Mark "Client authentication".


9. Mark "Authorization".


10. Mark only "Standard flow" and "Service account roles" on Authentication flow.


11. Click Next.


12. Fill the "Valid redirect URIs" with "/*".


13. Fill the "Web origins" with "/*".


14. Click "Save".


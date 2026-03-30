
# TP 16 : Supervision et Journalisation (Logging + Actuator + Prometheus + Grafana)
## Structure du projet
<img width="380" height="807" alt="Capture d&#39;écran 2026-03-30 013512" src="https://github.com/user-attachments/assets/0297ad7f-f89a-41d3-b803-da2e430e1b2a" />

## Vérification des endpoints
#### Health Check - http://localhost:8080/actuator/health

<img width="1887" height="275" alt="Capture d&#39;écran 2026-03-30 014157" src="https://github.com/user-attachments/assets/b5741140-b8c9-4d43-91b3-1ed02e9e3c4d" />

#### Info - http://localhost:8080/actuator/info

<img width="1070" height="208" alt="Capture d&#39;écran 2026-03-30 014215" src="https://github.com/user-attachments/assets/6ae8a80d-c2da-4dbf-bb3d-c84e34e92fea" />

#### Métriques - http://localhost:8080/actuator/metrics

<img width="1919" height="299" alt="Capture d&#39;écran 2026-03-30 014237" src="https://github.com/user-attachments/assets/28a0b174-6454-4729-ba2f-8c8401b67270" />

#### Endpoint /process - http://localhost:8080/process

<img width="758" height="225" alt="Capture d&#39;écran 2026-03-30 014334" src="https://github.com/user-attachments/assets/a66393c5-7472-4fdc-ae18-3234ea077c45" />

#### Endpoint Prometheus - http://localhost:8080/actuator/prometheus
<img width="1391" height="957" alt="Capture d&#39;écran 2026-03-30 012520" src="https://github.com/user-attachments/assets/af03e59a-9985-49d3-930e-5c6d081e16f8" />

## Journalisation (Logging)

###  Logs en temps réel dans IntelliJ
<img width="1217" height="267" alt="image" src="https://github.com/user-attachments/assets/fe21c692-121f-49ed-bedd-15bc577c81b4" />

## Configuration Prometheus
### Interface Prometheus - http://localhost:9090
<img width="941" height="573" alt="Capture d&#39;écran 2026-03-29 231452" src="https://github.com/user-attachments/assets/6fc00a1a-7235-4564-96dd-26276d5909cc" />

### Prometheus Targets - http://localhost:9090/targets
<img width="1919" height="553" alt="Capture d&#39;écran 2026-03-30 012606" src="https://github.com/user-attachments/assets/ae1d223a-030a-425a-8047-05eba61dfcf2" />

### Requête PromQL - jvm_memory_used_bytes
<img width="1914" height="759" alt="Capture d&#39;écran 2026-03-30 012634" src="https://github.com/user-attachments/assets/fa7dad3a-e651-4081-aae8-b15792001b3f" />

##  Visualisation avec Grafana
### Page de connexion Grafana - http://localhost:3000
<img width="1783" height="954" alt="Capture d&#39;écran 2026-03-29 234710" src="https://github.com/user-attachments/assets/b3b5a41c-ce6d-4cc1-be78-5022d213b0e6" />

### Dashboard avec métriques JVM en temps réel
<img width="1906" height="973" alt="Capture d&#39;écran 2026-03-30 001811" src="https://github.com/user-attachments/assets/2fb27f70-7c2f-4a64-a93d-7ab4a7a5eed0" />

##  Alertes et supervision proactive

<img width="1919" height="976" alt="Capture d&#39;écran 2026-03-30 004833" src="https://github.com/user-attachments/assets/1e133c6e-06ec-4055-88dc-85fb4eecdaa1" />

<img width="1894" height="965" alt="Capture d&#39;écran 2026-03-30 004713" src="https://github.com/user-attachments/assets/d07c9f1c-c246-44ce-9dac-37115dbae2c8" />


## Conteneurisation Docker
### Lancement
<img width="1806" height="766" alt="Capture d&#39;écran 2026-03-30 010223" src="https://github.com/user-attachments/assets/69f932d3-d784-468f-adac-62127dea2051" />


### Résultat Docker Compose
<img width="1453" height="216" alt="Capture d&#39;écran 2026-03-30 013106" src="https://github.com/user-attachments/assets/22ca815e-afa7-4da5-b52e-f53713c50217" />

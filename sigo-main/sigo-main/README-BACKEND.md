projeto backend 'sigo' ajustado para combinar com frontend P.I-CBMPE
endpoints principais:
GET  /api/ocorrencias
GET  /api/ocorrencias/{id}
POST /api/ocorrencias
PUT  /api/ocorrencias/{id}
DELETE /api/ocorrencias/{id}

build: mvn clean package
run:  java -jar target/sigo-0.0.1-SNAPSHOT.jar

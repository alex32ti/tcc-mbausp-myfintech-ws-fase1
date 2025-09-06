
# Executar o sonar

Basta executar o comando:

````
 .\mvnw.cmd clean compile test sonar:sonar
 ````

 No pom.xml estão todas as configurações:

 	<properties>
		<java.version>17</java.version>
		<sonar.organization>alex32ti</sonar.organization>
		<sonar.host.url>https://sonarcloud.io</sonar.host.url>
		<sonar.projectKey>alex32ti_tcc-mbausp-myfintech-ws</sonar.projectKey>
		<sonar.organization>alex32ti</sonar.organization>
		<sonar.login>09ce0ebca77c11e15a0ed4c2e211617b24e65bcf</sonar.login>
	</properties>
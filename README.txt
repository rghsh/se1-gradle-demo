Anleitung, um die Build-Pipeline auf dem eigenen Notebook nachzuvollziehen.
===========================================================================

0. Herunterladen
----------------------------------

Laden Sie die Datei GradleAufgabe.zip herunter.


1. Vorbereitende Installationen
----------------------------------

Nach dem Entpacken der ZIP-Datei sieht Ihr Arbeitsverzeichnis so aus:
	.
	├── .github
	│   └── workflows
	│       ├── ci.yml
	│       └── release.yml
	├── .gitignore
	├── anwendung
	│   ├── build.gradle
	│   └── src
	│       ├── main
	│       │   └── java
	│       │       └── de
	│       │           └── hsh
	│       │               └── se1
	│       │                   └── app
	│       │                       └── TextService.java
	│       └── test
	│           └── java
	│               └── de
	│                   └── hsh
	│                       └── se1
	│                           └── app
	│                               └── TextServiceTest.java
	├── dbzugriff
	│   ├── build.gradle
	│   └── src
	│       ├── main
	│       │   └── java
	│       │       └── de
	│       │           └── hsh
	│       │               └── se1
	│       │                   └── db
	│       │                       └── TextRepository.java
	│       └── test
	│           └── java
	│               └── de
	│                   └── hsh
	│                       └── se1
	│                           └── db
	│                               └── TextRepositoryTest.java
	├── gui
	│   ├── build.gradle
	│   └── src
	│       ├── main
	│       │   └── java
	│       │       └── de
	│       │           └── hsh
	│       │               └── se1
	│       │                   └── gui
	│       │                       └── EditorApp.java
	│       └── test
	│           └── java
	│               └── de
	│                   └── hsh
	│                       └── se1
	│                           └── gui
	│                               └── EditorAppTest.java
	├── distribution
	│   ├── build.gradle
	│   └── other
	│       └── text.txt
	├── README.txt
	├── README-CI-CD.txt
	├── build.gradle
	└── settings.gradle

Das kleine Softwareprojekt gliedert sich in drei Subprojekte anwendung, dbzugriff und gui. In jedem der drei Subprojekte gibt es einen Quelltextbaum für die eigentliche Komponente (src/main/java) und einen zugehörigen Baum für die Tests der Komponente (src/test/java). Unter distribution gibt es ein weiteres Teilprojekt, das sich mit dem Erstellen einer verteilfähigen ZIP-Datei des Gesamtprojekts beschäftigt. build.gradle und settings.gradle enthalten die Gradle-Anweisungen für den Neubau des Projekts.

Sie benötigen ein lokal installiertes JavaSE JDK (Version 17 oder neuer), welches im Ausführungspfad liegt.

Zunächst müssen Sie einmalig gradle in dem Arbeitsverzeichnis installieren. Wir verwenden den "Gradle wrapper". 

Laden Sie eine aktuelle Gradle-Distribution von dieser Webseite herunter: https://gradle.org/releases/ . Wir nehmen an, dass Sie die Distribution gradle-9.9.3-bin.zip heruntergeladen haben. Oder verwenden Sie ein Kommando der folgenden Form:
    curl -L -O https://services.gradle.org/distributions/gradle-9.9.3-bin.zip

Führen Sie auf der Console im Haupt-Arbeitsverzeichnis folgendes aus:
  unzip gradle-9.9.3-bin.zip
  ./gradle-9.9.3/bin/gradle --no-daemon wrapper

Danach können Sie das Verzeichnis gradle-9.9.3 und auch die Distribution gradle-9.9.3-bin.zip wieder entfernen. 
  rm -rf ./gradle-9.9.3*

Es liegen nun weitere Dateien in Ihrem Arbeitsverzeichnis:

├── .gradle
│   ├── ...
├── gradle
│   ├── ...
├── gradlew
├── gradlew.bat
├── .github ...
├── .gitignore
├── anwendung ...
├── dbzugriff ...
├── gui ...
├── distribution ...
├── README.txt
├── README-CI-CD.txt
├── build.gradle
└── settings.gradle

Hiervon benötigen Sie je nach System entweder das Shell-Skript gradlew oder das Batch-File gradlew.bat.

2. Build mit Gradle
----------------------------------

./gradlew --no-daemon clean build

Dieses Kommando führt die sog. "Tasks" clean und build aus. 
- Die Task clean wird für alle Subprojekte ausgeführt.
- Die Task build wird für alle Subprojekte ausgeführt.

Es erscheint:
	$ ./gradlew --no-daemon clean build
	Daemon will be stopped at the end of the build
	> Task :anwendung:clean
	> Task :dbzugriff:clean
	> Task :distribution:clean
	> Task :gui:clean
	> Task :dbzugriff:compileJava
	> Task :anwendung:compileJava
	> Task :anwendung:processResources NO-SOURCE
	> Task :anwendung:classes
	> Task :anwendung:jar
	> Task :anwendung:assemble
	> Task :anwendung:compileTestJava
	> Task :anwendung:processTestResources NO-SOURCE
	> Task :anwendung:testClasses
	> Task :dbzugriff:processResources NO-SOURCE
	> Task :dbzugriff:classes
	> Task :dbzugriff:jar
	> Task :anwendung:test
	> Task :anwendung:check
	> Task :anwendung:build
	> Task :dbzugriff:assemble
	> Task :dbzugriff:compileTestJava
	> Task :dbzugriff:processTestResources NO-SOURCE
	> Task :dbzugriff:testClasses
	> Task :dbzugriff:test
	> Task :dbzugriff:check
	> Task :dbzugriff:build
	> Task :gui:compileJava
	> Task :gui:processResources NO-SOURCE
	> Task :gui:classes
	> Task :gui:jar
	> Task :distribution:distTar
	> Task :gui:compileTestJava
	> Task :gui:processTestResources NO-SOURCE
	> Task :gui:testClasses
	> Task :gui:test

	> Task :distribution:testAggregateTestReport
	Report: D:\ws\github_rghsh_se1-gradle-demo\distribution\build\reports\tests\test\aggregated-results\index.html

	> Task :gui:startScripts
	> Task :gui:distTar
	> Task :gui:distZip
	> Task :gui:assemble
	> Task :gui:check
	> Task :gui:build

	> Task :distribution:distZip
	ZIP erzeugt: distribution\build\distributions\editor-1.0.0.zip

	> Task :distribution:assemble
	> Task :distribution:check UP-TO-DATE
	> Task :distribution:build

	BUILD SUCCESSFUL in 12s
	22 actionable tasks: 22 executed

Das heißt, alle drei Teilprojekte wurden compiliert und es wurden jeweils jar-Dateien erzeugt. Aus den jar-Dateien und weiteren Artefakten wurde anschließend eine ZIP-Datei erzeugt, die nun auslieferungsfähig in distribution\build\distributions\editor-1.0.0.zip liegt. Außerdem wurden alle Tests ausgeführt. Der Sammel-Testreport liegt in distribution\build\reports\tests\test\aggregated-results\index.html.

Schauen Sie sich nun die verschiedenen Teilprojekte und deren *.gradle-Dateien genau an. Gradle basiert auf mächtigen Plugins, die bereits viele Voreinstellungen vornehmen, so dass in den meisten Fällen nur eine sehr kurze build.gradle Datei benötigt wird. Bspw. für das Teilprojekt dbzugriff:

	plugins {
		id 'java-library'
	}
	dependencies {
		implementation 'commons-logging:commons-logging:1.3.4'
	}

Diese kurze Build-Datei stellt Tasks zum Compilieren (":dbzugriff:compileJava") und zum Erzeugen einer jar-Datei (":dbzugriff:jar") zur Verfügung. Die entprechenden Tasks werden auch tatsächlich ausgeführt, wie man an der Ausgabe während des Builds erkennen kann:
	> Task :dbzugriff:clean UP-TO-DATE
	...
	> Task :dbzugriff:compileJava
	...
	> Task :dbzugriff:processResources NO-SOURCE
	> Task :dbzugriff:classes
	> Task :dbzugriff:jar
Weiterhin stellt diese Build-Datei Tasks für die Compilierung und Ausführung von Tests zur Verfügung:
	> Task :dbzugriff:compileTestJava
	> Task :dbzugriff:processTestResources NO-SOURCE
	> Task :dbzugriff:testClasses
	> Task :dbzugriff:test
	[...]
	> Task :dbzugriff:check


Die Abhängigkeit von der Apache Commons Logging Bibliothek wird beim Build automatisch vom Maven Central Repository als Jar-Datei heruntergeladen, so dass die folgenden imports in TextRepository.java übersetzbar sind:
	import org.apache.commons.logging.Log;
	import org.apache.commons.logging.LogFactory;

Die Komponente anwendung deklariert in build.gradle:

	plugins {
		id 'java-library'
	}
	dependencies {
		implementation project(':dbzugriff')
	}

Wie in der Schichtenarchitektur üblich, gibt es also lediglich eine Abhängigkeit zur direkt unterhalb liegenden Datenzugriffsschicht.

Schließlich deklariert die Komponente gui:

	plugins {
		id 'application'
	}
	dependencies {
		implementation project(':anwendung')
	}
	application {
		mainClass = 'de.demo.gui.EditorApp'
	}

Das Plugin 'application' bietet über die Einstellungen für normale Java-Libaries hinaus auch die Möglichkeit, den Einstiegspunkt zur Laufzeit festzulegen. Auch hier sehen wir die Abhängigkeit ausschließlich von der unmittelbar darunter liegenden Anwendungsschicht.

Gradle arbeitet den Build in drei Phasen ab:

A. Initialization. Hier wird die settings.gradle Datei gelesen, so dass anschließend bekannt ist, welche Teilprojekte dazugehören.

B. Configuration. 

Hier werden:
- Plugins angewendet
- Tasks erzeugt
- Dependencies registriert

Wichtig: Gradle führt die Tasks noch nicht aus. Gradle wertet in dieser Phase die dependencies-Deklarationen aus und baut daraus intern einen Modell-Graphen. Dieser Graph sorgt dafür, dass nachher in der Execution-Phase das Teilprojekt dbzugriff vor anwendung und dieses wiederum vor gui compiliert wird. 

Die eigentliche Auflösung der Abhängigkeiten passiert möglichst spät. Die Angabe von 
	from({
		project(':gui').configurations.runtimeClasspath
	})
in der Datei build.gradle des Teilprojekts distribution ist ein sog. "Closure" (erkennbar an den {}) und liefert zunächst nur eine Beschreibung der Art: "Zum Zippen werden Dateien als Input herangezogen, die durch diese Closure beschrieben werden. Erst später, unmittelbar vor der Ausführung des ZIP-Kommandos, wird die Closure ausgeführt und dabei die Liste der Dateien ermittelt, die als Input herangezogen werden.". Erst wenn die Dateien tatsächlich benötigt werden, wird die Konfiguration aufgelöst. Dann ermittelt Gradle: gui.jar, anwendung.jar, dbzugriff.jar, commons-logging.jar. Das nennt man lazy resolution.

Als Abhängigkeiten werden auch explizite "dependsOn" Angaben wie in der Task distZip in build.gradle im distributions-Teilprojekt ausgewertet. Dabei bedeutet dependsOn(':dbzugriff:build'), dass die Task "distZip" von der Task namens "build" im Teilprojekt "dbzugriff" abhängt. Im Modellgraphen wird also :dbzugriff:build vor der Task :distributions:distZip ausgeführt. Die Task "build" wiederum ist abhängig von den Tasks "jar" und "test", so dass zuerst die Anwendungskomponenten gebaut und getestet werden, bevor die auslieferungsfähige ZIP-Datei erstellt wird.

So oder so ähnlich funktionieren viele Buildwerkzeuge (make, ant, maven, ...), indem sie Abhängigkeiten, die in einem Build-File deklariert wurden, berücksichtigen und die Reihenfolge beim Bau entsprechend planen.

C. Execution. Erst jetzt wird der Task-Graph in der vom Modell-Graphen definierten Reihenfolge ausgeführt. Insb. werden erst jetzt doFirst- und doLast-Blöcke ausgeführt.


Die build.gradle Datei im Hauptverzeichnis (das sog. "rootProject") kann Einstellungen vornehmen, die für alle Subprojekte mit bestimmten Bedingungen gelten sollen. Das folgende legt für die drei Subprojekte dbzugriff, anwendung und gui die Java-Version und die Quelltextcodierung fest. Außerdem wird für alle drei Subprojekte die Verwendung der JUnit-Plattform zur Ausführung von Tests konfiguriert:
	subprojects {
		plugins.withType(JavaPlugin) {
			java {
				toolchain {
					languageVersion = JavaLanguageVersion.of(17)
				}
			}
			tasks.withType(JavaCompile).configureEach {
				options.encoding = 'UTF-8'
			}
			dependencies {
				testImplementation 'org.junit.jupiter:junit-jupiter:5.13.4'
				testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
			}
			test {
				useJUnitPlatform()
			}
		}
	}

Und dies hier:
	allprojects {
		group = 'de.hsh.se1'
		version = '1.0.0'

		repositories {
			mavenCentral()
		}
	}
legt für alle vier Teilprojekte die sog. Maven-Koordinaten für Gruppe und Version fest und dass externe Abhängigkeiten (wie Apache Commons Logging) auf Maven Central gefunden werden können.



3. Auspacken und ausführen
----------------------------------

Der vorherige Build hat eine Datei distribution\build\distributions\editor-1.0.0.zip erzeugt.

Auspacken:
    mkdir tmp
    unzip -d tmp distribution/build/distributions/editor-1.0.0.zip

Ausführen:
    java -cp "tmp/editor-1.0.0/lib/*" \
		 de.hsh.se1.gui.EditorApp \
		 --file=tmp/editor-1.0.0/data/text.txt

Aufräumen:
    rm -rf ./tmp


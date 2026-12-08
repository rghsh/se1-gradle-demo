CI und CD Workflows
===========================================================================

In diesem kleinen Beispielprojekt liegen im Verzeichnis .github/workflows zwei Definitionen von sog. "Workflows":

.github/
└── workflows
    ├── ci.yml
    └── release.yml

Der Workflow ci.yml definiert eine einfache Continuous Integration Pipeline, die automatisch nach jedem Einchecken einer neuen Version auf github ausgeführt wird. Der Testreport wird als Artefakt veröffentlicht, so dass alle Teammitglieder sehen können, wie der Status des Projekts nach der versuchten Integration ist.

Der Workflow release.yml wird nur bei git pushes auf dem Master-Branch mit Tag ausgeführt. Er definiert einen zusätzlichen Step, der die auslieferungsfähige ZIP-Datei als "Release" veröffentlicht. 


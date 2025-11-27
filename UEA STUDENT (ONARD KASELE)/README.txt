C'est une application nommée UEA Student services. 

Qui enregistrer les étudiants et les cours et permet d'affecter des cours à des étudiants. 

L'application utilise REACT.JS en frontend et Spring boot en Backend. 

Le API REST sont crée au niveau du backend pour alimenter le frontend. 

Avec une Base de donnée MySQL (WAMPSERVER).

Voici une petite documentation.
Etape 1: Lancer le server backend spring

Etape 2. Lancer l'application React. sur http://localhost:3000.

Voici les fonctions get et post qui sont utiliser au niveau de l'application: 

L'application est en cours d'exécution sur http://localhost:8080.

Nous devons d'abord peupler la base de données.

Méthode : POST
URL : http://localhost:8080/api/students
Body (raw, JSON):
{
    "nom": "Lovelace",
    "postNom": "Ada",
    "matricule": "INFO-001",
    "faculte": "Informatique",
    "email": "ada.lovelace@example.com"
}

Méthode : POST
URL : http://localhost:8080/api/courses
Body (raw, JSON):
{
    "nom": "Histoire"
    "code":"0012"
    "crédits": 20
    "enseignant": "Prof. Knuth"
}

Méthode : POST
URL : http://localhost:3000/api/students/1/enroll/1 (Cela inscrit l'étudiant avec l'id 1 (Ada) au cours avec l'id 1)
Body : Aucun



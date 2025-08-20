@echo off
echo Initialisation du projet Git local...
git init

echo.
echo Ajout de tous les fichiers au suivi Git...
git add .

echo.
set /p msg="Initialisation du projet"
git commit -m "%msg%"

echo.
echo Renommage de la branche principale en 'main'...
git branch -M main

echo.
echo Configuration du dépôt distant GitHub...
git remote add origin https://github.com/worldappli/API_RESV_BILLET_SPRING_BOOT.git

echo.
echo Envoi du projet vers GitHub...
git push -u origin main

echo.
echo Projet correctement publié sur GitHub !
pause

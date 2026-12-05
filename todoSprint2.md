repertoire qrcode
cdn (dans virtualhost de apache indiquer le repertoire,ex si j'appelle cela voici le chemin ex:[localhost:](http://localhost:77/patient/[id]))

autonome (main) :
- recup Patients (utiliser le getAllPatient[api] dans controller par httpclient)
- Pour chaque patient generer qrcode par rapport a l'url
- enregistrer : 
- [usr/local/cdn]/patients/id/qrcode/id-qrcode.jpeg  (parametre de l'url tout en variable)
- l'information de chaque qrcode par patient sera : http://localhost:77/patient/[id]
- mettre le jpeg dans cdn
  
- afficher dans le fiche patient son qrcode grace a l'url qui sera traite en php qui appelera le findById
- 
<!-- --------------------------------------------------------------------------------------------------------------------------- -->

sudo mkdir -p /usr/local/cdn/patients
sudo chown -R $USER:$USER /usr/local/cdn
ls -ld /usr/local/cdn

sudo nano /opt/lampp/etc/extra/httpd-vhosts.conf
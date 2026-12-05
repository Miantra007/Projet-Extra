- sauvgarder dans la base
- generer qrcode
- producer (message) : dans un queue, 1 instance de messager broker a plusieurs queue
- consummer (message) ; choisi un queue pour recuperer un message (chaine de caractere)

- apres avoir inserer un patient dans la base envoyer un message dans un queue (producer) : mettre l'id du patient dans le message
- et le consummer (stadelone : main) : recupere le message afin de generer le qrcode de ce patient
- Notre controller sera le producer , apres sauvegarde recuperer l'id et l'envoyer dans un message (queue)
- * creer un autre programme stadelone qui consumme le message
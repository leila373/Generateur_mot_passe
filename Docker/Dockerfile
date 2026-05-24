
FROM node:20-alpine

# Répertoire de travail dans le conteneur
WORKDIR /app

# Copie du fichier de dépendances
COPY package.json ./

# Installation des dépendances npm (zxcvbn + express)
RUN npm install

# Copie du serveur Node.js qui expose l'API
COPY server.js ./

# Le conteneur écoute sur le port 3000
EXPOSE 3000

# Lancement du serveur au démarrage du conteneur
CMD ["node", "server.js"]
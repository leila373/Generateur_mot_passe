
const express = require('express');
const zxcvbn = require('zxcvbn');
const app = express();

app.use(express.json());

// Endpoint POST /check — reçoit {"password": "..."} et retourne le score
app.post('/check', (req, res) => {
    const { password } = req.body;
    if (!password) {
        return res.status(400).json({ error: 'Champ password manquant' });
    }
    const result = zxcvbn(password);
    // score : 0 (très faible) → 4 (très fort)
    res.json({
        score: result.score,
        crack_time: result.crack_times_display.offline_slow_hashing_1e4_per_second,
        feedback: result.feedback.suggestions
    });
});

app.listen(3000, () => console.log('Serveur zxcvbn prêt sur le port 3000'));
package com.example.devprofile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devprofile.ui.theme.DevProfileTheme

// Écran principal : c'est lui qui applique le padding EXTERNE pour placer la fiche
@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        ProfileCard(
            name = "Alexis Godard",
            role = "Développeur Android junior",
            description = "Étudiant en développement mobile à Lyon, je découvre Jetpack Compose " +
                "et je cherche une alternance pour progresser sur Android.",
            skills = listOf("Kotlin", "Jetpack Compose", "Git", "SQL"),
            availability = "Disponible pour une alternance dès septembre 2026",
            onContactClick = { /* le clic sera branché plus tard (mail, etc.) */ },
            modifier = Modifier.padding(16.dp) // padding EXTERNE : le parent place la fiche
        )
    }
}

// La fiche : reçoit toutes ses données en paramètres → réutilisable
@Composable
fun ProfileCard(
    name: String,
    role: String,
    description: String,
    skills: List<String>,
    availability: String,
    onContactClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.medium,
    ) {
        Column(modifier = Modifier.padding(16.dp)) { // padding INTERNE : espace le contenu
            ProfileHeader(name = name, role = role)
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 12.dp)
            )
            SkillList(skills = skills, modifier = Modifier.padding(top = 12.dp))
            AvailabilityInfo(
                text = availability,
                onClick = onContactClick,
                modifier = Modifier.padding(top = 12.dp)
            )
            ContactButton(
                text = "Contacter",
                onClick = onContactClick,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

// En-tête : nom + rôle
@Composable
fun ProfileHeader(name: String, role: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = name, style = MaterialTheme.typography.headlineMedium)
        Text(
            text = role,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

// Liste de compétences : réutilise SkillItem au lieu de copier-coller des Text
@Composable
fun SkillList(skills: List<String>, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = "Compétences", style = MaterialTheme.typography.titleMedium)
        skills.forEach { skill ->
            SkillItem(skill = skill, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

// Une compétence : le plus petit composant réutilisable de la fiche
@Composable
fun SkillItem(skill: String, modifier: Modifier = Modifier) {
    Text(text = "• $skill", style = MaterialTheme.typography.bodyMedium, modifier = modifier)
}

// Zone cliquable personnalisée : porte les informations d'accessibilité
@Composable
fun AvailabilityInfo(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        modifier = modifier
            .fillMaxWidth()               // 1. occupe toute la largeur
            .clickable(onClick = onClick) // 2. rend la zone cliquable
            .semantics {                  // 3. accessibilité : le lecteur d'écran
                role = Role.Button        //    annonce un bouton avec une action claire
                contentDescription = "Contacter le développeur : $text"
            }
            .padding(8.dp)                // 4. padding après clickable : la zone de clic
                                          //    englobe le padding (cible plus grande)
    )
}

// Le bouton : signale l'événement via le callback, sans logique applicative
@Composable
fun ContactButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Text(text = text)
    }
}

// ---- Deux previews avec deux jeux de données différents ----

@Preview(showBackground = true, name = "Profil Android junior")
@Composable
fun ProfileJuniorPreview() {
    DevProfileTheme {
        ProfileCard(
            name = "Alexis Godard",
            role = "Développeur Android junior",
            description = "Étudiant en développement mobile à Lyon, à la recherche d'une alternance.",
            skills = listOf("Kotlin", "Jetpack Compose", "Git"),
            availability = "Disponible dès septembre 2026",
            onContactClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Profil full-stack indisponible")
@Composable
fun ProfileFullStackPreview() {
    DevProfileTheme {
        ProfileCard(
            name = "Camille Dupont",
            role = "Développeuse full-stack",
            description = "Huit ans d'expérience entre le back-end et les applications mobiles.",
            skills = listOf("Kotlin", "TypeScript", "React", "PostgreSQL", "Docker"),
            availability = "Actuellement en poste - non disponible",
            onContactClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

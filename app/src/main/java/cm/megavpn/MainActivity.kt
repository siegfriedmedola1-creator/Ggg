package cm.megavpn

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var expertPanel: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        render()
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 32, 28, 24)
            setBackgroundColor(0xFF101820.toInt())
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
        }
        content.addView(TextView(this).apply {
            text = "MEGA VPN"
            textSize = 30f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        })
        content.addView(TextView(this).apply {
            text = "CAMEROON • VERSION 0.1.0"
            textSize = 12f
            setTextColor(0xFFB0BEC5.toInt())
            setPadding(0, 8, 0, 28)
        })
        status = TextView(this).apply {
            text = "Aucun serveur autorisé configuré"
            textSize = 16f
            setTextColor(0xFFFFD180.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 22)
        }
        content.addView(status)

        val connect = Button(this).apply {
            text = "CONNECTER"
            textSize = 18f
            setOnClickListener {
                status.text = "Connexion indisponible : serveur VPN et accès sponsorisé non configurés."
                Toast.makeText(
                    this@MainActivity,
                    "Aucun accès gratuit n'est activé. Configuration serveur et financement requis.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
        content.addView(connect, LinearLayout.LayoutParams(-1, 64))

        content.addView(TextView(this).apply {
            text = "Mode automatique : sélection du meilleur profil autorisé (à implémenter après validation du serveur et du sponsoring)."
            textSize = 13f
            setTextColor(0xFFCFD8DC.toInt())
            setPadding(0, 18, 0, 24)
        })

        val expert = Button(this).apply {
            text = "MODE EXPERT  ▾"
            setOnClickListener {
                expertPanel.visibility = if (expertPanel.visibility == View.VISIBLE) View.GONE else View.VISIBLE
            }
        }
        content.addView(expert, LinearLayout.LayoutParams(-1, -2))

        expertPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
            setPadding(0, 16, 0, 0)
        }
        addField(expertPanel, "Type de tunnel", "WireGuard (prioritaire)")
        addField(expertPanel, "Adresse du serveur", "")
        addField(expertPanel, "Port", "51820")
        addField(expertPanel, "SNI (si pris en charge)", "")
        addField(expertPanel, "Host HTTP (si pris en charge)", "")
        addField(expertPanel, "Payload (si pris en charge)", "")
        expertPanel.addView(TextView(this).apply {
            text = "Ces champs sont une maquette d'interface. Aucun profil n'est appliqué et aucune connexion n'est établie à ce stade."
            textSize = 12f
            setTextColor(0xFFFFCC80.toInt())
            setPadding(0, 12, 0, 12)
        })
        content.addView(expertPanel)

        content.addView(TextView(this).apply {
            text = "La gratuité des données nécessite un accord opérateur ou un sponsor qui finance le trafic. L'application ne contourne pas la facturation mobile."
            textSize = 12f
            setTextColor(0xFFB0BEC5.toInt())
            setPadding(0, 28, 0, 12)
        })
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }

    private fun addField(parent: LinearLayout, label: String, hint: String) {
        parent.addView(TextView(this).apply {
            text = label
            textSize = 13f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 8, 0, 4)
        })
        parent.addView(EditText(this).apply {
            this.hint = if (hint.isBlank()) label else hint
            textSize = 14f
            setSingleLine(true)
        }, LinearLayout.LayoutParams(-1, -2))
    }
}

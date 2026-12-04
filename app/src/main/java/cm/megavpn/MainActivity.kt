package cm.megavpn

import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.wireguard.android.backend.GoBackend
import com.wireguard.android.backend.Tunnel
import com.wireguard.config.Config
import java.util.concurrent.Executors

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var profileLabel: TextView
    private lateinit var connectButton: Button
    private val worker = Executors.newSingleThreadExecutor()
    private var backend: GoBackend? = null
    private var tunnelConfig: Config?
        get() = VpnRuntime.config
        set(value) { VpnRuntime.config = value }
    private var isUp = false
    private val tunnel: Tunnel get() = VpnRuntime.tunnel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        backend = try {
            VpnRuntime.backend(applicationContext)
        } catch (e: Exception) {
            showError("Initialisation WireGuard impossible : ${e.message}")
            null
        }
        render()
    }

    override fun onResume() {
        super.onResume()
        VpnRuntime.stateListener = { state ->
            isUp = state == Tunnel.State.UP
            renderConnectionState()
        }
        val activeBackend = backend ?: return
        worker.execute {
            try {
                val state = activeBackend.getState(tunnel)
                runOnUiThread {
                    isUp = state == Tunnel.State.UP
                    if (tunnelConfig != null) renderConnectionState()
                    else status.text = "Importez un profil WireGuard pour commencer"
                }
            } catch (e: Exception) {
                runOnUiThread {
                    showError("Lecture de l'état VPN impossible : ${e.message ?: e.javaClass.simpleName}")
                }
            }
        }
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
            text = "CAMEROON • WIREGUARD"
            textSize = 12f
            setTextColor(0xFFB0BEC5.toInt())
            setPadding(0, 8, 0, 24)
        })
        status = TextView(this).apply {
            text = "Importe un profil WireGuard pour commencer"
            textSize = 16f
            setTextColor(0xFFFFD180.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 16)
        }
        content.addView(status)
        profileLabel = TextView(this).apply {
            text = "Aucun profil chargé"
            textSize = 13f
            setTextColor(0xFFCFD8DC.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 18)
        }
        content.addView(profileLabel)

        val importButton = Button(this).apply {
            text = "IMPORTER UN PROFIL (.conf)"
            setOnClickListener {
                val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "text/*"
                }
                startActivityForResult(intent, REQUEST_IMPORT)
            }
        }
        content.addView(importButton, LinearLayout.LayoutParams(-1, 54))

        connectButton = Button(this).apply {
            text = "CONNECTER"
            isEnabled = false
            setOnClickListener { requestOrToggleTunnel() }
        }
        val buttonParams = LinearLayout.LayoutParams(-1, 64)
        buttonParams.topMargin = 12
        content.addView(connectButton, buttonParams)

        content.addView(TextView(this).apply {
            text = "Le profil est lu localement et conservé uniquement en mémoire pendant cette session. N'envoyez jamais votre fichier .conf ni votre clé privée dans GitHub ou dans un message."
            textSize = 12f
            setTextColor(0xFFB0BEC5.toInt())
            setPadding(0, 24, 0, 12)
        })
        content.addView(TextView(this).apply {
            text = "Important : WireGuard fournit un tunnel chiffré, pas des données mobiles gratuites. La gratuité exige un financement ou un accord écrit de l'opérateur."
            textSize = 12f
            setTextColor(0xFFFFCC80.toInt())
            setPadding(0, 12, 0, 12)
        })
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }

    @Deprecated("Deprecated in Android API; retained for compatibility with minSdk 24")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_IMPORT && resultCode == RESULT_OK) {
            val uri = data?.data ?: return
            try {
                val parsed = contentResolver.openInputStream(uri)?.use { Config.parse(it) }
                    ?: throw IllegalArgumentException("Fichier illisible")
                tunnelConfig = parsed
                profileLabel.text = "Profil WireGuard importé et analysé"
                status.text = "Profil prêt. Autorisation Android requise à la première connexion."
                connectButton.isEnabled = backend != null
                Toast.makeText(this, "Profil chargé en mémoire", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                tunnelConfig = null
                connectButton.isEnabled = false
                profileLabel.text = "Profil invalide ou illisible"
                showError("Import impossible : ${e.message ?: "configuration invalide"}")
            }
        } else if (requestCode == REQUEST_VPN_PERMISSION) {
            if (resultCode == RESULT_OK) startTunnel() else showError("Autorisation VPN refusée")
        }
    }

    private fun requestOrToggleTunnel() {
        if (isUp) {
            runBackend(Tunnel.State.DOWN, null)
            return
        }
        val config = tunnelConfig ?: return showError("Importez d'abord un profil .conf")
        val permissionIntent = VpnService.prepare(this)
        if (permissionIntent != null) {
            startActivityForResult(permissionIntent, REQUEST_VPN_PERMISSION)
        } else {
            startTunnel(config)
        }
    }

    private fun startTunnel(config: Config? = tunnelConfig) {
        if (config == null) return showError("Aucun profil WireGuard chargé")
        runBackend(Tunnel.State.UP, config)
    }

    private fun runBackend(state: Tunnel.State, config: Config?) {
        connectButton.isEnabled = false
        status.text = if (state == Tunnel.State.UP) "Connexion en cours…" else "Déconnexion en cours…"
        worker.execute {
            try {
                val result = backend?.setState(tunnel, state, config)
                    ?: throw IllegalStateException("Backend WireGuard indisponible")
                runOnUiThread {
                    isUp = result == Tunnel.State.UP
                    renderConnectionState()
                }
            } catch (e: Exception) {
                runOnUiThread {
                    connectButton.isEnabled = tunnelConfig != null
                    showError("Échec WireGuard : ${e.message ?: e.javaClass.simpleName}")
                }
            }
        }
    }

    private fun renderConnectionState() {
        status.text = if (isUp) "Tunnel WireGuard actif" else "Tunnel déconnecté"
        status.setTextColor(if (isUp) 0xFF80CBC4.toInt() else 0xFFFFD180.toInt())
        connectButton.text = if (isUp) "DÉCONNECTER" else "CONNECTER"
        connectButton.isEnabled = tunnelConfig != null
    }

    private fun showError(message: String) {
        status.text = message
        status.setTextColor(0xFFFF8A80.toInt())
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    override fun onDestroy() {
        VpnRuntime.stateListener = null
        worker.shutdown()
        super.onDestroy()
    }

    companion object {
        private const val REQUEST_IMPORT = 4101
        private const val REQUEST_VPN_PERMISSION = 4102
    }
}

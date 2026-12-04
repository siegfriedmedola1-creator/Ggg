package cm.megavpn

import android.content.Context
import com.wireguard.android.backend.GoBackend
import com.wireguard.android.backend.Tunnel
import com.wireguard.config.Config

/**
 * Process-wide WireGuard objects. GoBackend tracks the active Tunnel by object
 * identity, so the Tunnel must not be recreated with each Activity instance.
 */
object VpnRuntime {
    @Volatile
    var config: Config? = null

    @Volatile
    var stateListener: ((Tunnel.State) -> Unit)? = null

    @Volatile
    private var backendInstance: GoBackend? = null

    val tunnel: Tunnel = object : Tunnel {
        override fun getName(): String = "mega-vpn"

        override fun onStateChange(newState: Tunnel.State) {
            stateListener?.invoke(newState)
        }
    }

    fun backend(context: Context): GoBackend {
        backendInstance?.let { return it }
        return synchronized(this) {
            backendInstance ?: GoBackend(context.applicationContext).also {
                backendInstance = it
            }
        }
    }
}

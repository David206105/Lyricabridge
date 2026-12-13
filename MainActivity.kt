package com.lyrica.bridge

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val status = TextView(this).apply {
            text = "Lyrica Bridge 0.1\\n\\nEsta versão prepara as permissões. Letras e janela flutuante ainda serão adicionadas."
            textSize = 18f
        }
        val notifications = Button(this).apply {
            text = "Autorizar identificação da música"
            setOnClickListener { startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
        }
        val overlay = Button(this).apply {
            text = "Autorizar sobreposição"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            }
        }
        val check = Button(this).apply {
            text = "Verificar permissões"
            setOnClickListener {
                val component = ComponentName(this@MainActivity, MediaNotificationListener::class.java)
                val enabled = Settings.Secure.getString(contentResolver, "enabled_notification_listeners")
                    ?.contains(component.flattenToString()) == true
                status.text = "Lyrica Bridge 0.1\\n\\nNotificações: ${if (enabled) "autorizadas" else "pendentes"}\\n" +
                    "Sobreposição: ${if (Settings.canDrawOverlays(this@MainActivity)) "autorizada" else "pendente"}\\n\\n" +
                    "Próxima etapa: janela de letras sincronizadas."
            }
        }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            addView(status); addView(notifications); addView(overlay); addView(check)
        })
    }
}

package app.dimen.patches.shinoneku.shared

import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_SHINONEKU = Compatibility(
        name = "シノネク", // Launcher label (@string/app_name_launcher).
        packageName = "jp.hpgames.Nexus",
        targets = listOf(
            // Version the native offsets were taken from (versionCode 572790).
            AppTarget(version = "1.1.0"),
        ),
    )
}

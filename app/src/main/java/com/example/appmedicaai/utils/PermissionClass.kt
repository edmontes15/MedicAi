package com.example.appmedicaai.utils

interface PermissionTextProvider {
    fun getDescription(isPermanentlyDeclined: Boolean): String
}


class LocationPermissionTextProvider: PermissionTextProvider {
    override fun getDescription(isPermanentlyDeclined: Boolean): String {
        return if(isPermanentlyDeclined) {
            "Parece que rechazaste permanentemente el permiso de ubicacion." +
                    " Puedes ir a la configuración de la aplicación para otorgarlo."
        } else {
            "Esta aplicacion require permisos de ubicacion para poder acceder a la aplicacion"
        }
    }
}

class NotifiactionPermissionTextProvider: PermissionTextProvider {
    override fun getDescription(isPermanentlyDeclined: Boolean): String {
        return if(isPermanentlyDeclined) {
            "Parece que rechazaste permanentemente el permiso de notificacion." +
                    " Puedes ir a la configuración de la aplicación para otorgarlo."
        } else {
            "Esta aplicacion require permisos de notificacion para obtener los pedidos"
        }
    }
}

class CameraPermissionTextProvider: PermissionTextProvider {
    override fun getDescription(isPermanentlyDeclined: Boolean): String {
        return if(isPermanentlyDeclined) {
            "Parece que rechazaste permanentemente el permiso de la cámara. " +
                    " Puedes ir a la configuración de la aplicación para otorgarlo."
        } else {
            "Esta aplicacion require permisos de la camara para poder tomar eviencias "
        }
    }
}
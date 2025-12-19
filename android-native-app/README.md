# 📱 App Android Nativa - Sistema de Gestión de Pulseras NFC

## 🎯 Descripción

Aplicación Android nativa desarrollada con **Kotlin** y **Android Studio** para gestionar pulseras NFC con saldo en ferias y eventos. 

Esta versión nativa ofrece:
- ✅ **Soporte NFC completo y nativo** (lectura de tags NFC reales)
- ✅ **Mejor rendimiento** que la versión Expo
- ✅ **Interfaz Material Design 3**
- ✅ **Arquitectura moderna** con ViewBinding, Coroutines y Retrofit
- ✅ **Seguridad mejorada** con EncryptedSharedPreferences

## 🚀 Características Principales

### 👥 Roles de Usuario

#### 👑 Administrador
- Dashboard con estadísticas en tiempo real
- Ver total de pulseras y saldos
- Ver transacciones del día

#### 🖥️ Taquilla
- Crear nuevas pulseras con saldo inicial
- Recargar saldo en pulseras existentes
- Búsqueda de pulseras por ID

#### 📱 Camarero
- **Escaneo NFC real** de pulseras
- Búsqueda manual por ID
- Cobros con montos rápidos (€2, €5, €10, €20)
- Visualización de saldo en tiempo real

## 🔧 Tecnologías Utilizadas

- **Lenguaje:** Kotlin
- **UI:** Material Design 3, ViewBinding
- **Networking:** Retrofit, OkHttp
- **Async:** Coroutines
- **Storage:** EncryptedSharedPreferences
- **NFC:** Android NFC API nativa
- **Min SDK:** 21 (Android 5.0)
- **Target SDK:** 34 (Android 14)

## 📋 Requisitos Previos

1. **Android Studio** (Hedgehog o superior)
2. **JDK 8** o superior
3. **Servidor backend** ejecutándose (FastAPI + MongoDB)
4. **Dispositivo Android con NFC** (para funcionalidad NFC)

## 🛠️ Instalación y Configuración

### 1️⃣ Clonar y Abrir el Proyecto

```bash
cd android-native-app
```

Abre el proyecto en Android Studio: `File > Open > android-native-app`

### 2️⃣ Configurar la URL del Backend

Edita el archivo `app/build.gradle` y cambia la IP del servidor:

```gradle
buildConfigField "String", "API_URL", "\"http://TU_IP:8001\""
```

**Para obtener tu IP:**
- Linux/Mac: `ip addr show` o `ifconfig`
- Windows: `ipconfig`

### 3️⃣ Sincronizar Gradle

En Android Studio: `File > Sync Project with Gradle Files`

### 4️⃣ Ejecutar en Dispositivo

1. Conecta un dispositivo Android por USB (con depuración USB activada)
2. O usa un emulador Android
3. Click en el botón **Run** ▶️ en Android Studio

## 📦 Generar APK

### Opción 1: APK de Debug

```bash
./gradlew assembleDebug
```

El APK se generará en: `app/build/outputs/apk/debug/app-debug.apk`

### Opción 2: APK de Release (firmado)

```bash
./gradlew assembleRelease
```

El APK se generará en: `app/build/outputs/apk/release/app-release.apk`

### Opción 3: Desde Android Studio

1. `Build > Build Bundle(s) / APK(s) > Build APK(s)`
2. Espera a que termine la compilación
3. Click en "locate" para ver el APK generado

## 📱 Instalar APK en Dispositivo

### Método 1: ADB (Recomendado)

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Método 2: Manual

1. Copia el APK al dispositivo
2. Abre el archivo APK en el dispositivo
3. Permite la instalación de fuentes desconocidas si es necesario

## 🔑 Usuarios de Prueba

```
Administrador:
  Email: admin@test.com
  Contraseña: admin123

Taquilla:
  Email: taquilla@test.com
  Contraseña: taquilla123

Camarero:
  Email: camarero@test.com
  Contraseña: camarero123
```

## 📡 Funcionalidad NFC

### Requisitos para NFC

1. **Dispositivo Android con chip NFC** (mayoría de smartphones modernos)
2. **NFC activado** en la configuración del dispositivo
3. **Pulseras NFC** con chip NTAG o similar

### Cómo Usar NFC

1. Abre la app como **Camarero**
2. Verás un indicador de estado NFC
3. Click en "Escanear NFC" o simplemente acerca la pulsera
4. El ID se detectará automáticamente
5. La app buscará la pulsera y mostrará el saldo

### Tipos de Tags NFC Soportados

- ✅ NfcA (ISO 14443-3A)
- ✅ NfcB (ISO 14443-3B)
- ✅ NfcF (JIS 6319-4)
- ✅ NfcV (ISO 15693)
- ✅ NDEF
- ✅ MifareClassic
- ✅ MifareUltralight

## 🏗️ Estructura del Proyecto

```
android-native-app/
├── app/
│   ├── src/main/
│   │   ├── java/com/nfcpulseras/app/
│   │   │   ├── NFCApp.kt                    # Application class
│   │   │   ├── data/
│   │   │   │   ├── ApiClient.kt             # Retrofit configuración
│   │   │   │   ├── PreferencesManager.kt    # Storage seguro
│   │   │   │   └── models/
│   │   │   │       └── Models.kt            # Data classes
│   │   │   ├── ui/
│   │   │   │   ├── LoginActivity.kt         # Login
│   │   │   │   ├── RegisterActivity.kt      # Registro
│   │   │   │   ├── AdminActivity.kt         # Admin dashboard
│   │   │   │   ├── TaquillaActivity.kt      # Taquilla
│   │   │   │   ├── CamareroActivity.kt      # Camarero (NFC)
│   │   │   │   ├── NewBraceletFragment.kt   # Crear pulsera
│   │   │   │   └── RechargeFragment.kt      # Recargar
│   │   │   └── utils/
│   │   │       └── NFCHelper.kt             # Helper NFC
│   │   ├── res/
│   │   │   ├── layout/                      # XML layouts
│   │   │   ├── values/
│   │   │   │   ├── strings.xml
│   │   │   │   ├── colors.xml
│   │   │   │   └── themes.xml
│   │   │   └── xml/
│   │   │       └── nfc_tech_filter.xml      # Filtros NFC
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## 🔐 Seguridad

- **EncryptedSharedPreferences:** Tokens JWT encriptados
- **HTTPS Ready:** Configurado para HTTPS (cambiar URL)
- **Permisos NFC:** Solo cuando sea necesario
- **Validación de entrada:** En todos los formularios

## 🐛 Solución de Problemas

### Error de Conexión al Backend

**Problema:** "Error de conexión" al iniciar sesión

**Solución:**
1. Verifica que el backend esté ejecutándose
2. Verifica que la IP en `build.gradle` sea correcta
3. Asegúrate de que el dispositivo y el servidor estén en la misma red WiFi
4. Prueba hacer ping a la IP desde tu dispositivo

### NFC No Funciona

**Problema:** NFC no detecta las pulseras

**Solución:**
1. Verifica que NFC esté activado: `Configuración > Conexiones > NFC`
2. Asegúrate de acercar bien la pulsera al dispositivo
3. Algunos dispositivos tienen el chip NFC en la parte trasera superior
4. Verifica que la pulsera sea compatible (NTAG, Mifare, etc.)

### Gradle Sync Failed

**Problema:** Error al sincronizar Gradle

**Solución:**
1. `File > Invalidate Caches / Restart`
2. Asegúrate de tener conexión a internet
3. Actualiza Android Studio a la última versión

### APK No Instala

**Problema:** "App no instalada" al instalar el APK

**Solución:**
1. Desinstala versiones anteriores de la app
2. Habilita "Orígenes desconocidos" en la configuración
3. Verifica que el APK no esté corrupto (descarga de nuevo)

## 🚀 Mejoras Futuras

- [ ] Modo offline con sincronización
- [ ] Escritura en tags NFC
- [ ] Reportes y exportación de datos
- [ ] Notificaciones push
- [ ] Dark mode
- [ ] Multi-idioma

## 📞 Soporte

Para problemas o preguntas:
1. Revisa la sección de "Solución de Problemas"
2. Verifica que el backend esté funcionando correctamente
3. Comprueba los logs de Android Studio

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

---

**Desarrollado con ❤️ usando Kotlin y Android Studio**


#!/bin/bash

# Script para generar el APK de la aplicación Android

echo "🚀 Generando APK de Pulseras NFC..."
echo ""

# Verificar si estamos en el directorio correcto
if [ ! -f "build.gradle" ]; then
    echo "❌ Error: Este script debe ejecutarse desde el directorio android-native-app"
    exit 1
fi

# Solicitar la IP del servidor si no se proporciona
if [ -z "$1" ]; then
    echo "📡 ¿Cuál es la IP de tu servidor backend? (ejemplo: 192.168.1.100)"
    read -p "IP: " SERVER_IP
else
    SERVER_IP=$1
fi

echo ""
echo "📝 Configurando URL del backend: http://$SERVER_IP:8001"

# Actualizar la URL en build.gradle
sed -i "s|buildConfigField \"String\", \"API_URL\", \".*\"|buildConfigField \"String\", \"API_URL\", \"\\\"http://$SERVER_IP:8001\\\"\"|g" app/build.gradle

echo "✅ URL configurada"
echo ""

# Dar permisos de ejecución al gradle wrapper
chmod +x ./gradlew

echo "🔨 Compilando APK de debug..."
echo ""

# Compilar el APK
./gradlew assembleDebug

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ ¡APK generado exitosamente!"
    echo ""
    echo "📦 Ubicación del APK:"
    echo "   app/build/outputs/apk/debug/app-debug.apk"
    echo ""
    echo "📱 Para instalar en tu dispositivo:"
    echo "   adb install app/build/outputs/apk/debug/app-debug.apk"
    echo ""
    echo "🎉 ¡Listo! Ahora puedes instalar la app en tu dispositivo Android"
else
    echo ""
    echo "❌ Error al generar el APK"
    echo "   Revisa los errores anteriores"
    exit 1
fi


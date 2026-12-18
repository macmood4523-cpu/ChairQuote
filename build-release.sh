set -eu
export PATH="$PWD/android-16:$PATH"
jar="$PWD/android-36/android.jar"
main=app/src/main
mkdir -p obj/classes obj/module/dex
sed 's|<manifest |<manifest package="studio.chairquote.android" android:versionCode="2" android:versionName="1.1" |; /<application/i\ <uses-sdk android:minSdkVersion="28" android:targetSdkVersion="36" />' "$main/AndroidManifest.xml" > obj/AndroidManifest.xml
aapt2 compile --dir "$main/res" -o obj/res.zip
aapt2 link --proto-format -I "$jar" --manifest obj/AndroidManifest.xml -A "$main/assets" -o obj/module.apk obj/res.zip
unzip -qo obj/module.apk -d obj/module
mkdir -p obj/module/manifest
mv obj/module/AndroidManifest.xml obj/module/manifest/
java -m jdk.compiler/com.sun.tools.javac.Main -source 8 -target 8 -bootclasspath "$jar:android-16/core-lambda-stubs.jar" -d obj/classes "$main"/java/*/*/*/*.java
java -cp android-16/lib/d8.jar com.android.tools.r8.D8 --release --lib "$jar" --min-api 28 --output obj/module/dex obj/classes/studio/chairquote/android/*.class
(cd obj/module && zip -qr ../base.zip .)
java -jar bundle.jar build-bundle --modules=obj/base.zip --output=unsigned.aab --overwrite
java -jar bundle.jar validate --bundle=unsigned.aab
